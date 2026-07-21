package milel;

class NullMarksArrayException extends Exception {
	private static final long serialVersionUID = 1L;

	@Override
	public String toString() {
		return "mark array is null";
	}
}

class NullNameException extends Exception {
	private static final long serialVersionUID = 1L;

	@Override
	public String toString() {
		return "name is null";
	}
}

class NullStudentObjectException extends Exception {
	private static final long serialVersionUID = 1L;

	@Override
	public String toString() {
		return "object is null";
	}
}
