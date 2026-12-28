package com.baeldung.lsol.service.impl;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.baeldung.lsol.domain.model.Task;
import com.baeldung.lsol.domain.model.TaskStatus;

class TaskExporterPercentSignTest {

    @Test
    void givenTaskNameWithPercentSign_whenExporting_thenNameIsKept() {
        Task task = new Task();
        task.setId(1L);
        task.setName("Reach 80% coverage");
        task.setStatus(TaskStatus.TO_DO);

        String csv = new CsvTaskExporter().export(List.of(task));
        String json = new JsonTaskExporter().export(List.of(task));

        assertTrue(csv.contains("1,Reach 80% coverage,TO_DO"));
        assertTrue(json.contains("\"name\": \"Reach 80% coverage\""));
    }
}
