abstract class AbstractDog: DogInterface {
    abstract var name: String
    abstract var breed: String
    abstract var hight: Double
    abstract var color: String
    abstract var weight: Double
    abstract var character: String

    override fun getInfo(): String {
        return """
            |Кличка: $name
            |Порода: $breed
            |Рост: $hight
            |Окрас: $color
            |Вес: $weight
            |Характер: $character
        """.trimMargin()
    }

    override fun printInfo() {
        println(getInfo())
    }

    abstract fun makeSound(): String
}