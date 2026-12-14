package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskFileLoader {

    public LoadResult load(Path path) throws DataLoadingException {
        List<String> lines;
        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new DataLoadingException("Не удалось прочитать файл: " + path, e);
        }

        List<ProjectTask> tasks = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        if (lines.isEmpty()) {
            return new LoadResult(tasks, errors);
        }

        String header = lines.getFirst().trim();
        if (!header.equals("id;title;category;estimatedHours;status")) {
            errors.add(new ValidationError(1, "Неверный заголовок файла"));
            return new LoadResult(tasks, errors);
        }

        for (int i = 1; i < lines.size(); i++) {
            int lineNum = i + 1;
            String line = lines.get(i);
            if (line.isBlank()) continue;

            String[] parts = line.split(";", -1);
            if (parts.length != 5) {
                errors.add(new ValidationError(lineNum, "Неверное количество полей"));
                continue;
            }

            try {
                String id = parts[0].trim();
                String title = parts[1].trim();
                String category = parts[2].trim();
                int hours = Integer.parseInt(parts[3].trim());
                String status = parts[4].trim();

                if (id.isBlank() || title.isBlank()) {
                    throw new IllegalArgumentException("Пустые обязательные поля");
                }
                if (hours < 0) {
                    throw new IllegalArgumentException("Отрицательная трудоемкость");
                }
                if (!status.equals("NEW") && !status.equals("IN_PROGRESS") && !status.equals("DONE") && !status.equals("READY")) {
                    throw new IllegalArgumentException("Неизвестный статус: " + status);
                }

                ProjectTask task = new ProjectTask(id, title, hours);
                task.changeStatus(status);
                tasks.add(task);
            } catch (NumberFormatException e) {
                errors.add(new ValidationError(lineNum, "Неверное число в поле estimatedHours"));
            } catch (IllegalArgumentException e) {
                errors.add(new ValidationError(lineNum, e.getMessage()));
            }
        }

        return new LoadResult(tasks, errors);
    }
}