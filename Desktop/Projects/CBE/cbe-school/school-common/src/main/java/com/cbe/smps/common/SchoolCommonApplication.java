package com.cbe.smps.common;


import com.fasterxml.uuid.Generators;
import com.cbe.smps.common.dtos.ResponseDTO;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import static java.lang.Thread.currentThread;
import static java.util.Collections.singletonList;

@SpringBootApplication
//@ComponentScan(basePackages = {"com.cbe.smps.common", "com.cbe.smps.common.test"})
public class SchoolCommonApplication {

	public static final String DEFAULT_PAGE = "1";
	public static final String MAX_PAGE = "20";
	public static final String ROLES_KEY = "roles";
	public static final String USER_INFO_KEY = "user_info";

	public static void main(String[] args) {
		SpringApplication.run(SchoolCommonApplication.class, args);
	}

	/**
	 * Generate a unique identifier using UUID (Universally Unique Identifier).
	 *
	 * @return A unique identifier as a string
	 */
	public static String generateID() {
		return Generators.timeBasedEpochGenerator().generate().toString();
	}

	/**
	 * Generate a transaction ID string using random UUID and specified length.
	 *
	 * @param length The length of the transactionID string to generate
	 * @return A transaction ID string of the specified length
	 */
	public static String generateTransactionID(int length) {
		String data = String.valueOf(Generators.timeBasedEpochGenerator().generate());
		String finalData = data.replace("-", "").toUpperCase();
		return finalData.substring(0, length);
	}

	/**
	 * Generate the JSON response body based on the given ResponseDTO object.
	 *
	 * @param responseDTO The ResponseDTO object containing error information
	 * @return A JSON-formatted error response body as a String
	 */
	public static String errorBody(ResponseDTO responseDTO) {
		return "{\"code\":" + responseDTO.getCode() + ","
				+ "\"message\":\"" + responseDTO.getMessage() + "\","
				+ "\"timestamp\":\"" + responseDTO.getTimestamp() + "\"}";
	}

	/**
	 * Generate a formatted date-time string in the pattern "yyyy-MM-dd HH:mm:ss" from a LocalDateTime object.
	 *
	 * @param localDateTime The LocalDateTime object to generate the formatted string from
	 * @return A formatted date-time string in the pattern "yyyy-MM-dd HH:mm:ss"
	 */
	public static String generateLocalDateTime(LocalDateTime localDateTime) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
		return formatter.format(localDateTime);
	}

	/**
	 * Convert a java.util.Date object to a LocalDateTime object in the system's default time zone.
	 *
	 * @param date The java.util.Date object to convert
	 * @return A LocalDateTime object representing the provided java.util.Date in the system's default time zone
	 */
	public static LocalDateTime toLocalDateTime(Date date) {
		Instant instant = date.toInstant();
		return instant.atZone(ZoneId.systemDefault()).toLocalDateTime();
	}

	/**
	 * Convert a date-time string in the format "yyyy-MM-dd HH:mm:ss" to a LocalDateTime object.
	 *
	 * @param dateTime The date-time string to convert
	 * @return A LocalDateTime object representing the provided date-time string, or null if parsing fails
	 */
	public static LocalDateTime toLocalDateTime(String dateTime) {
		LocalDateTime localDateTime;
		try {
			Date date = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(dateTime);
			localDateTime = new java.sql.Timestamp(date.getTime()).toLocalDateTime();
		} catch (Exception ex) {
			localDateTime = null;
		}
		return localDateTime;
	}

	/**
	 * Convert a date string to a LocalDateTime object based on the specified tag.
	 *
	 * @param date The date string to convert
	 * @param tag  The tag indicating the type of date (e.g., "startDate" or "endDate")
	 * @return A LocalDateTime object based on the date string and tag
	 */
	@SuppressWarnings("unused")
	public static LocalDateTime toLocalDateTime(String date, String tag) {
		LocalDateTime time, timeToCheck = toLocalDateTime(date);
		if (tag.equals("startDate")) {
			time = timeToCheck != null ? timeToCheck : LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
		} else {
			time = timeToCheck != null ? timeToCheck : LocalDateTime.of(LocalDate.now(), LocalTime.MAX);
		}
		return time;
	}
	/**
	 * Concatenates a list of strings into a single string using the specified separator.
	 *
	 * @param separator The separator to use for concatenation
	 * @param strings   The list of strings to concatenate
	 * @return A string obtained by concatenating the input strings with the specified separator
	 */
	@SuppressWarnings("unused")
	public static String listToString(String separator, List<String> strings) {
		StringBuilder sb = new StringBuilder();

		for (int i = 0; i < strings.size(); i++) {
			sb.append(strings.get(i));
			if (i < strings.size() - 1) {
				sb.append(separator);
			}
		}

		return sb.toString();
	}

	/**
	 * Converts a string into a list of strings by splitting it using the specified separator.
	 *
	 * @param value     The input string to convert into a list
	 * @param separator The separator to use for splitting the input string
	 * @return A list of strings obtained by splitting the input string with the specified separator
	 */
	public static List<String> stringToList(String value, String separator) {
		return !value.isEmpty() ? (
				value.contains(separator) ? List.of(value.split(separator)) : singletonList(value)
		) : List.of();
	}

	public static LocalDateTime fromEpoch(Long value) {
		Date date = new Date(value);
		DateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		format.setTimeZone(TimeZone.getDefault());
		return toLocalDateTime(format.format(date));
	}

	@SuppressWarnings("unused")
	public static String getFileName() {
		return currentThread().getStackTrace()[2].getFileName();
	}

	@SuppressWarnings("unused")
	public static String getMethodName() {
		return currentThread().getStackTrace()[2].getMethodName();
	}

	@SuppressWarnings("unused")
	public static int getLineNo() {
		return currentThread().getStackTrace()[2].getLineNumber();
	}
}
