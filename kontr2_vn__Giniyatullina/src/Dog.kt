import kotlinx.coroutines.*

class Dog(
    override var name: String,
    override var breed: String,
    override var hight: Double,
    override var color: String,
    override var weight: Double,
    override var character: String
) : AbstractDog() {
    //абстрактная функция
    override fun makeSound(): String {
        return when (character.lowercase()) {
            "добрый", "дружелюбный" -> "ГАВ!"
            "злой", "агрессивный" -> "Р-Р-Р!!!"
            else -> "Гав"
        }
    }
    //с задержкой
    fun runWithDelay(delayMs: Long) {
        println("Запускаю функцию с задержкой в $delayMs мс")
        Thread.sleep(delayMs)  // задержка (блокирует основной поток)
        println("Функция с задержкой завершена для собаки $name")
        println("$name говорит: ${makeSound()}")
    }
    //в сопрограмме n раз
    suspend fun runInCoroutine(n: Int) {
        println("Запускаю $n сопрограмм для собаки $name")
        coroutineScope {
            repeat(n) { index ->
                launch {
                    delay(500L)  // задержка в сопрограмме (не блокирует поток)
                    println("Сопрограмма ${index + 1} для $name: ${makeSound()}")
                }
            }
        }
        println("Все сопрограммы для $name завершены")
   }
}
