package studyRegister

class Student(name: String, age: Int) : Human(name, age) {

    private val courses: MutableList<CourseRecord> = mutableListOf()

    fun addCourse(course: CourseRecord) {
        courses.add(course)
    }
    fun hasCourse(courseName: String): Boolean {
        return courses.any { it.name == courseName }
    }
    fun gradeForCourse(courseName: String): Double? =
        courses.firstOrNull { it.name == courseName }?.grade

   fun weightedAverage(): Double {
       if (courses.isEmpty()) return 0.0

       var totalWeighted = 0.0
       var totalCredits = 0

       for (course in courses) {
           totalWeighted += course.grade * course.credits
           totalCredits += course.credits
       }

       return if (totalCredits > 0) totalWeighted / totalCredits else 0.0
   }

    fun weightedAverage(year: Int): Double {
        val filtered = courses.filter { it.yearCompleted == year }
        if (filtered.isEmpty()) return 0.0

        var totalWeighted = 0.0
        var totalCredits = 0

        for (course in filtered) {
            totalWeighted += course.grade * course.credits
            totalCredits += course.credits
        }

        return if (totalCredits > 0) totalWeighted / totalCredits else 0.0
    }

    fun weightedAverage(courseName: String): Double {
        val filtered = courses.filter { it.name == courseName }
        if (filtered.isEmpty()) return 0.0

        var totalWeighted = 0.0
        var totalCredits = 0

        for (course in filtered) {
            totalWeighted += course.grade * course.credits
            totalCredits += course.credits
        }

        return if (totalCredits > 0) totalWeighted / totalCredits else 0.0
    }



    fun minMaxGrades(): Pair<Double, Double> {
        if (courses.isEmpty()) return Pair(0.0, 0.0)

        val min = courses.minOf { it.grade }
        val max = courses.maxOf { it.grade }

        return Pair(min, max)
    }

}
