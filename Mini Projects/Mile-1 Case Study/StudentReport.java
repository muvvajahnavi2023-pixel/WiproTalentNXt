package milel;

public class StudentReport {

	/**
	 * Assumption: Only valid objects are passed to this method.
	 * So, just concentrate on the logic part.
	 */
	public String findGrades(Student studentObject) {

		int[] marks = studentObject.getMarks();

		String grade;

		boolean hasFailingMark = false;
		for (int mark : marks) {
			if (mark < 35) {
				hasFailingMark = true;
				break;
			}
		}

		if (hasFailingMark) {
			grade = "F";
		} else {
			int sum = 0;
			for (int mark : marks) {
				sum += mark;
			}

			if (sum < 150) {
				grade = "C";
			} else if (sum < 200) {
				grade = "B";
			} else if (sum < 250) {
				grade = "A";
			} else {
				grade = "A+";
			}
		}

		return grade;
	}

	public String validate(Student s)
			throws NullNameException, NullMarksArrayException, NullStudentObjectException {

		if (s == null) {
			throw new NullStudentObjectException();
		} else {
			if (s.getName() == null) {
				throw new NullNameException();
			} else if (s.getMarks() == null) {
				throw new NullMarksArrayException();
			} else {
				return "VALID";
			}
		}
	}

	// simple driver to demo the three classes working together
	public static void main(String[] args) {

		Student[] students = new Student[] {
				new Student("", new int[] { 40, 50, 60, 70, 80 }, "Alice"),
				new Student("", new int[] { 20, 50, 60, 70, 80 }, "Bob"),
				new Student("", new int[] { 45, 40, 30, 25, 20 }, "Carol"),
				new Student("", null, "Dave"),
				new Student("", new int[] { 40, 50, 60 }, null),
				null
		};

		StudentReport report = new StudentReport();

		for (Student student : students) {
			try {
				String status = report.validate(student);
				if ("VALID".equals(status)) {
					String grade = report.findGrades(student);
					System.out.println("Student: " + student.getName() + " -> Grade: " + grade);
				}
			} catch (NullStudentObjectException | NullNameException | NullMarksArrayException e) {
				System.out.println("Error: " + e);
			}
		}
	}

}
