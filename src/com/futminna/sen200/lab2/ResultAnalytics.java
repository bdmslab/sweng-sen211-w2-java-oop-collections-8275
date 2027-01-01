package com.futminna.sen200.lab2;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class ResultAnalytics {

    public static void saveReport(Path filePath, List<String> lines) {
        try (BufferedWriter writer = Files.newBufferedWriter(filePath)) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Could not save report to " + filePath + ": " + e);
        }
    }

    public static void loadReport(Path filePath) {
        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line;
            int number = 1;
            while ((line = reader.readLine()) != null) {
                System.out.println(number++ + ": " + line);
            }
        } catch (IOException e) {
            System.err.println("Could not read report from " + filePath + ": " + e);
        }
    }

    public static void main(String[] args) {
        List<StudentResult> results = new ArrayList<>(List.of(
                new StudentResult("STU001", "Aisha Musa", "Software", 4.72),
                new StudentResult("STU002", "Emeka Obi", "Software", 4.10),
                new StudentResult("STU003", "Tunde Ade", "Data Science", 4.55),
                new StudentResult("STU004", "Fatima Sani", "Data Science", 4.72),
                new StudentResult("STU005", "John Yakubu", "Cybersecurity", 3.85),
                new StudentResult("STU006", "Grace Eze", "Cybersecurity", 4.50),
                new StudentResult("STU007", "Ibrahim Lawal", "Software", 4.49),
                new StudentResult("STU008", "Ngozi Uche", "Data Science", 3.60)));

        results.sort(Comparator.comparingDouble(StudentResult::cgpa).reversed()
                .thenComparing(StudentResult::name));

        System.out.println("All students (ranked):");
        results.forEach(s -> System.out.printf("  %s (%.2f)%n", s.name(), s.cgpa()));

        // The list is already sorted, so the stream keeps the tie-break order
        List<String> deansList = results.stream()
                .filter(s -> s.cgpa() >= 4.50)
                .map(s -> String.format("%s - %s (CGPA: %.2f)", s.matricNo(), s.name(), s.cgpa()))
                .toList();

        Map<String, Double> averages = results.stream()
                .collect(Collectors.groupingBy(StudentResult::option,
                        Collectors.averagingDouble(StudentResult::cgpa)));

        System.out.println("Average CGPA per option:");
        new TreeMap<>(averages).forEach((option, avg) -> System.out.printf("  %s: %.2f%n", option, avg));

        Path report = Path.of("deans_list.txt");
        saveReport(report, deansList);
        System.out.println("Dean's List report:");
        loadReport(report);
    }
}
