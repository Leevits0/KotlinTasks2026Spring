package studyRegister
open class Human(var name: String, var age: Int) {

    fun getOlder() {
        age += 1
    }
}