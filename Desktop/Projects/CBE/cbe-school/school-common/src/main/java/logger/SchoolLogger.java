//package logger;
//
//import com.fasterxml.jackson.annotation.JsonFormat;
//import lombok.AllArgsConstructor;
//import lombok.Builder;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//
//import java.text.MessageFormat;
//import java.time.LocalDateTime;
//
//import static com.fasterxml.jackson.annotation.JsonFormat.Shape.STRING;
//
//@Data
//@Builder
//@AllArgsConstructor
//@NoArgsConstructor
//public class SchoolLogger {
//    private String message;
//    private String action;
//    private String channel;
//    private String sessionId;
//    private String transactionId;
//    private String targetSystem;
//    private Long startTime;
//    private Long transactionCost;
//    private LogLevel logLevel;
//    private String fileName;
//    private String methodName;
//    private Integer statusCode;
//    @JsonFormat(shape = STRING, pattern = "yyyy-MM-dd HH:mm:ss")
//    private LocalDateTime logTime;
//
//    @SuppressWarnings("unused")
//    public String formatLog(SchoolLogger schoolLogger, int lineNo) {
//        transactionCost = (System.currentTimeMillis() - schoolLogger.getStartTime());
//        return buildString(transactionCost, lineNo);
//    }
//
//    private String buildString(Long transCost, int lineNo) {
//        // FileName = | MethodName = | LineNo = | Target = | Action = | TransactionId = | SessionId = | Channel = | AgentId = | AgentName = | OperationLevel = | OperatorName = | Msisdn = | Subscriber = | TransactionCost = | StatusCode = | ResponseMsg =
//        return MessageFormat.format(
//                "FileName = {0} | MethodName = {1} | LineNo = {2} | Target = {3} | Action = {4} " +
//                        "| TransactionId = {5} | SessionId = {6} | Channel = {7} | TransactionCost = {8}ms " +
//                        "| StatusCode = {9} | ResponseMsg = {10}", fileName, methodName, lineNo, targetSystem,
//                action, transactionId != null ? transactionId : "NOT_SET", sessionId != null ? sessionId : "NOT_SET",
//                channel != null ? channel : "NOT_SET", transCost, statusCode, message
//        );
//    }
//}
package logger;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.text.MessageFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

import static com.fasterxml.jackson.annotation.JsonFormat.Shape.STRING;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SchoolLogger {

    // ANSI Color Codes
    private static final String RESET = "\u001B[0m";
    private static final String RED = "\u001B[31m";
    private static final String GREEN = "\u001B[32m";
    private static final String YELLOW = "\u001B[33m";
    private static final String BLUE = "\u001B[34m";
    private static final String PURPLE = "\u001B[35m";
    private static final String CYAN = "\u001B[36m";
    private static final String WHITE = "\u001B[37m";

    // Bold Colors
    private static final String RED_BOLD = "\u001B[1;31m";
    private static final String GREEN_BOLD = "\u001B[1;32m";
    private static final String YELLOW_BOLD = "\u001B[1;33m";
    private static final String CYAN_BOLD = "\u001B[1;36m";

    private String message;
    private String action;
    private String channel;
    private String sessionId;
    private String transactionId;
    private Long startTime;
    private Long transactionCost;
    private LogLevel logLevel;
    private String fileName;
    private String serviceName;
    private String methodName;
    private Integer statusCode;

    @JsonFormat(shape = STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime logTime;

    // ==================== Core Formatting Methods ====================

    @SuppressWarnings("unused")
    public String formatLog(SchoolLogger schoolLogger, int lineNo) {
        transactionCost = (System.currentTimeMillis() - schoolLogger.getStartTime());
        return buildString(transactionCost, lineNo);
    }

    private String buildString(Long transCost, int lineNo) {
        return MessageFormat.format(
                "ServiceName = {0} | FileName = {1} | MethodName = {2} | LineNo = {3} | Action = {4} " +
                        "| TransactionId = {5} | SessionId = {6} | Channel = {7} | TransactionCost = {8}ms " +
                        "| StatusCode = {9} | ResponseMsg = {10}",
                serviceName,fileName, methodName, lineNo,
                action, getOrDefault(transactionId, "NOT_SET"),
                getOrDefault(sessionId, "NOT_SET"),
                getOrDefault(channel, "NOT_SET"), transCost, statusCode, message
        );
    }

    // ==================== Single-Line Colored Format ====================

    /**
     * Single-line colored log format - Best for production
     */
    public String formatSingleLineColored(SchoolLogger schoolLogger, int lineNo) {
        transactionCost = (System.currentTimeMillis() - schoolLogger.getStartTime());
        return buildSingleLineColoredString(transactionCost, lineNo);
    }

    private String buildSingleLineColoredString(Long transCost, int lineNo) {
        String levelColor = getLogLevelColor();
        String statusColor = getStatusColor();
        String messageColor = getMessageColor();

        // Using MessageFormat for structured key=value style
        return MessageFormat.format(
                "{0} {1} | ServiceName = {2} | FileName = {3} | MethodName = {4} | LineNo = {5} | Action = {6} " +
                        "| TransactionId = {7} | SessionId = {8} | Channel = {9} | TransactionCost = {10}ms " +
                        "| StatusCode = {11} | ResponseMsg = {12}",
                getTimestamp(),
                levelColor + (logLevel != null ? logLevel : "INFO") + RESET,
                getOrDefault(serviceName, "UNKNOWN_SERVICE"),
                getOrDefault(fileName, "UNKNOWN"),
                getOrDefault(methodName, "UNKNOWN"),
                lineNo,
                getOrDefault(action, "UNKNOWN"),
                getOrDefault(transactionId, "NOT_SET"),
                getOrDefault(sessionId, "NOT_SET"),
                getOrDefault(channel, "NOT_SET"),
                transCost,
                statusColor + (statusCode != null ? statusCode : "NULL") + RESET,
                messageColor + (message != null ? message : "") + RESET
        );
    }
    // ==================== Colored Formatting Methods (Multi-line) ====================

    public String formatColoredLog(SchoolLogger schoolLogger, int lineNo) {
        transactionCost = (System.currentTimeMillis() - schoolLogger.getStartTime());
        return buildColoredString(transactionCost, lineNo);
    }

    private String buildColoredString(Long transCost, int lineNo) {
        String statusColor = getStatusColor();
        String levelColor = getLogLevelColor();

        return  levelColor + "[" + (logLevel != null ? logLevel : "INFO") + "]" + RESET + " " +
                CYAN + "ServiceName = " + RESET + " " + getOrDefault(serviceName, "UNKNOWN_SERVICE") + " | " +
                CYAN + "Location = " + RESET + " " + getOrDefault(fileName, "UNKNOWN") + " | " +
                CYAN + "MethodName = " + RESET + " " + getOrDefault(methodName, "UNKNOWN") + " | " +
                CYAN + "LineNo = " + RESET + " " + lineNo +" | "+
                CYAN + "Action = " + RESET + " " + PURPLE + getOrDefault(action, "UNKNOWN") + RESET + " | " +
                CYAN + "TransactionId = " + RESET + " " + YELLOW + getOrDefault(transactionId, "NOT_SET") + RESET + " | " +
                CYAN + "Channel = " + RESET + " " + YELLOW + getOrDefault(channel, "NOT_SET") + RESET + " | " +
                CYAN + "TransactionCost = " + RESET + " " + transCost + "ms " +" | "+
                CYAN + "StatusCode = " + RESET + " " + statusColor + (statusCode != null ? statusCode : "NULL") + RESET + " | " +
                CYAN + "ResponseMsg = " + RESET + " " + getColoredMessage();
        }

    // ==================== Helper Methods ====================

    private String getTimestamp() {
        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS"));
    }

    private String getStatusColor() {
        if (statusCode != null) {
            if (statusCode >= 200 && statusCode < 300) return GREEN;
            if (statusCode >= 400) return RED;
        }
        return WHITE;
    }

    private String getMessageColor() {
        if (message == null) return WHITE;
        String lowerMsg = message.toLowerCase();
        if (lowerMsg.contains("success") || lowerMsg.contains("created") || lowerMsg.contains("retrieved")) {
            return GREEN;
        } else if (lowerMsg.contains("fail") || lowerMsg.contains("error") || lowerMsg.contains("duplicate")) {
            return RED;
        } else if (lowerMsg.contains("warning") || lowerMsg.contains("not found")) {
            return YELLOW;
        }
        return WHITE;
    }

    private String getColoredMessage() {
        if (message == null) return "";

        String lowerMsg = message.toLowerCase();
        if (lowerMsg.contains("success") || lowerMsg.contains("created") || lowerMsg.contains("retrieved")) {
            return GREEN + message + RESET;
        } else if (lowerMsg.contains("fail") || lowerMsg.contains("error") || lowerMsg.contains("duplicate")) {
            return RED + message + RESET;
        } else if (lowerMsg.contains("warning") || lowerMsg.contains("not found")) {
            return YELLOW + message + RESET;
        }
        return WHITE + message + RESET;
    }

    private String getLogLevelColor() {
        if (logLevel == LogLevel.INFO) return GREEN_BOLD;
        if (logLevel == LogLevel.ERROR) return RED_BOLD;
        if (logLevel == LogLevel.WARN) return YELLOW_BOLD;
        return CYAN_BOLD;
    }

    private String getOrDefault(String value, String defaultValue) {
        return value != null ? value : defaultValue;
    }
}