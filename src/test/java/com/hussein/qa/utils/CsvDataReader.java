package com.hussein.qa.utils;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class CsvDataReader {

    public static String[] getTestData(String caseId) {

        InputStream input = CsvDataReader.class
                .getClassLoader()
                .getResourceAsStream("testdata/login-data.csv");

        if (input == null) {
            throw new IllegalStateException("Test data file not found");
        }

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(input, StandardCharsets.UTF_8))) {

            reader.readLine();

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    throw new IllegalStateException("Invalid CSV row: " + line);
                }

                if (data[0].equals(caseId)) {
                    return new String[]{data[1], data[2], data[3]};
                }

            }

        } catch (IOException e) {
            throw new IllegalStateException("Failed to read test data", e);
        }

        throw new IllegalArgumentException("Test case not found: " + caseId);
    }
}