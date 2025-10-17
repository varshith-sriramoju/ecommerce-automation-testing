package com.ecomm.utils;

// Simple CSV fallback reader provided; for Excel use Apache POI implementation.

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class ExcelReader {
    public static List<String[]> readCsv(String path) {
        List<String[]> rows = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] cols = line.split(",");
                rows.add(cols);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return rows;
    }
}
