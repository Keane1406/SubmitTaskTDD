package ontrack.test;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

import ontrack.main.SubmitTask;

public class SubmitTaskTest {
	
	@Test
	public void validSubmissionShouldReturnSuccess() {
		SubmitTask submitTask = new SubmitTask();
		
		String result = submitTask.submitTask(
				"219113447",
				"SIT333-9.1P",
				"TDD Report",
				"This is my task submission."
				);
		
		assertEquals("Submission accepted", result);
	}
	
	@Test
	public void emptyTitleShouldReturnError() {
		SubmitTask submitTask = new SubmitTask();
		
		String result = submitTask.submitTask(
				"219113447",
				"SIT333-9.1P",
				"",
				"This is my task submission."
				);
				
		assertEquals("Title cannot be empty", result);
	}
	
	@Test
	public void emptyDescriptionShouldReturnError() {
		SubmitTask submitTask = new SubmitTask();
		
		String result = submitTask.submitTask(
				"219113447",
				"SIT333-9.1P",
				"TDD Report",
				""
				);
				
		assertEquals("Description cannot be empty", result);
	}
	
	@Test
	public void emptyStudentIdShouldReturnError() {
		SubmitTask submitTask = new SubmitTask();
		
		String result = submitTask.submitTask(
				"",
				"SIT333-9.1P",
				"TDD Report",
				"This is my task submission."
				);
		
		assertEquals("Student ID cannot be empty", result);
	}
	
	@Test
	public void emptytaskIdShouldReturnError() {
		SubmitTask submitTask = new SubmitTask();
		
		String result = submitTask.submitTask(
				"219113447",
				"",
				"TDD Report",
				"This is my task submission."
				);
		
		assertEquals("Task ID cannot be empty", result);
	}

}
