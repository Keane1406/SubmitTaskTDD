package ontrack.main;

public class SubmitTask {
	public String submitTask(String studentId, String taskId, String title, String description) {
		if (title == null || title.isEmpty()) {
			return "Title cannot be empty";
		}
		
		if (description == null || description.isEmpty()) {
			return "Description cannot be empty";
		}
		
		if (studentId == null || studentId.isEmpty()) {
			return "Student ID cannot be empty";
		}
		
		if (taskId == null || taskId.isEmpty()) {
			return "Task ID cannot be empty";
		}
		
		return "Submission accepted";
	}
}
