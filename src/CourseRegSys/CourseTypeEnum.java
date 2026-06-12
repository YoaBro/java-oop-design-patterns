package CourseRegSys;

//Enum for different course types
enum CourseTypeEnum implements CourseType {
	SEMINAR("Seminar"),
	ELECTIVE("Elective"),
	COMPULSORY("Compulsory");

	private final String name;

	CourseTypeEnum(String name) {
		this.name = name;
	}

	@Override
	public String getName() {
		return name;
	}
}
