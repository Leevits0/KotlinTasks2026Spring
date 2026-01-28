package studyRegister

class Major(val name: String) {

    private val students: MutableList<Student> = mutableListOf()

    fun addStudent(student: Student) {
        students.add(student)
    }

    fun stats(): Triple<Double, Double, Double> {
        val avgs = students.map { it.weightedAverage() }
        val min = avgs.minOrNull() ?: 0.0
        val max = avgs.maxOrNull() ?: 0.0
        val avg = if (avgs.isNotEmpty()) avgs.average() else 0.0

        return Triple(min, max, avg)
    }

    fun stats(courseName: String): Triple<Double, Double, Double> {
        val relevantStudents = students.filter { it.hasCourse(courseName) }
        val overallAvgs = relevantStudents.map { it.weightedAverage() }
        val min = overallAvgs.minOrNull() ?: 0.0
        val max = overallAvgs.maxOrNull() ?: 0.0
        val courseGrades = relevantStudents.mapNotNull { it.gradeForCourse(courseName) }
        val avg = if (courseGrades.isNotEmpty()) courseGrades.average() else 0.0

        return Triple(min, max, avg)
    }

}
