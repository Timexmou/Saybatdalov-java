package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class TaskFileLoader {

    private static final String[] EXPECTED_HEADER = {
            "id", "title", "category", "estimatedHours", "status"
    };
    private static final int EXPECTED_FIELDS = EXPECTED_HEADER.length;

    public LoadResult load(Path path) {
        List<String> lines;
        try {
            lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new DataLoadingException("Cannot read " + path, e);
        }

        if (lines.isEmpty()) {
            throw new DataLoadingException("Empty file: " + path, null);
        }

        List<ValidationError> errors = new ArrayList<>();
        validateHeader(lines.get(0), errors);

        List<Task> tasks = new ArrayList<>();
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);
            int lineNumber = i + 1;
            if (line.isBlank()) {
                continue;
            }
            Task task = parseLine(line, lineNumber, errors);
            if (task != null) {
                tasks.add(task);
            }
        }
        return new LoadResult(tasks, errors);
    }

    private void validateHeader(String header, List<ValidationError> errors) {
        String[] parts = header.split(";", -1);
        if (parts.length != EXPECTED_FIELDS) {
            errors.add(new ValidationError(1, "header",
                    "expected " + EXPECTED_FIELDS + " columns, got " + parts.length));
            return;
        }
        for (int i = 0; i < EXPECTED_FIELDS; i++) {
            if (!EXPECTED_HEADER[i].equals(parts[i])) {
                errors.add(new ValidationError(1, parts[i],
                        "expected column '" + EXPECTED_HEADER[i] + "' at position " + (i + 1)));
            }
        }
    }

    private Task parseLine(String line, int lineNumber, List<ValidationError> errors) {
        String[] parts = line.split(";", -1);
        if (parts.length != EXPECTED_FIELDS) {
            errors.add(new ValidationError(lineNumber, "row",
                    "expected " + EXPECTED_FIELDS + " columns, got " + parts.length));
            return null;
        }

        String id = parts[0].trim();
        String title = parts[1].trim();
        String category = parts[2].trim();
        String hoursRaw = parts[3].trim();
        String statusRaw = parts[4].trim();

        boolean ok = true;

        if (id.isEmpty()) {
            errors.add(new ValidationError(lineNumber, "id", "must not be empty"));
            ok = false;
        }
        if (title.isEmpty()) {
            errors.add(new ValidationError(lineNumber, "title", "must not be empty"));
            ok = false;
        }
        if (category.isEmpty()) {
            errors.add(new ValidationError(lineNumber, "category", "must not be empty"));
            ok = false;
        }

        int hours = 0;
        if (hoursRaw.isEmpty()) {
            errors.add(new ValidationError(lineNumber, "estimatedHours", "must not be empty"));
            ok = false;
        } else {
            try {
                hours = Integer.parseInt(hoursRaw);
                if (hours < 0) {
                    errors.add(new ValidationError(lineNumber, "estimatedHours",
                            "must be non-negative, got " + hours));
                    ok = false;
                }
            } catch (NumberFormatException e) {
                errors.add(new ValidationError(lineNumber, "estimatedHours",
                        "not an integer: '" + hoursRaw + "'"));
                ok = false;
            }
        }

        TaskStatus status = null;
        if (statusRaw.isEmpty()) {
            errors.add(new ValidationError(lineNumber, "status", "must not be empty"));
            ok = false;
        } else {
            try {
                status = TaskStatus.valueOf(statusRaw);
            } catch (IllegalArgumentException e) {
                errors.add(new ValidationError(lineNumber, "status",
                        "unknown status: '" + statusRaw + "'"));
                ok = false;
            }
        }

        if (!ok) {
            return null;
        }
        return new Task(id, title, category, hours, status);
    }
}