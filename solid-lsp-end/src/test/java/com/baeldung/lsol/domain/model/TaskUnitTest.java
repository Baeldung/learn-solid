package com.baeldung.lsol.domain.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

class TaskUnitTest {

    @Test
    void givenTwoNewTasks_whenAddedToTheSameCampaign_thenBothAreKept() {
        Campaign campaign = new Campaign("C1", "Campaign 1", "Campaign 1 Description");

        new Task("Task 1", "Task 1 Description", LocalDate.now(), campaign, TaskStatus.TO_DO, null);
        new Task("Task 2", "Task 2 Description", LocalDate.now(), campaign, TaskStatus.TO_DO, null);

        assertEquals(2, campaign.getTasks()
            .size());
    }
}
