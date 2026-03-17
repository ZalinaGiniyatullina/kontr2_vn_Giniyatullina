import kotlinx.coroutines.*
import java.util.*

suspend fun main() {
    val dogs = arrayOfNulls<Dog>(3)
    // Вводим данных
    for (i in dogs.indices) {
        println("------ Ввод данных для собаки №${i + 1} ------")
        print("Введите кличку: ")
        val name: String = readLine()!!.toString()
        print("Введите породу: ")
        val breed: String = readLine()!!.toString()
        print("Введите рост (в см): ")
        val height: Double = readLine()!!.toDouble()
        print("Введите окрас шерсти: ")
        val color: String = readLine()!!.toString()
        print("Введите вес (в кг): ")
        val weight: Double = readLine()!!.toDouble()
        print("Введите характер (в мужском роде): ")
        val character: String = readLine()!!.toString()
        dogs[i] = Dog(name, breed, height, color, weight, character)
        println("Собака №${i + 1} добавлена!")
    }
    println()
    println("ИНФОРМАЦИЯ О ВСЕХ СОБАКАХ:")
    println()
    // Выводим информацию
    for ((index, dog) in dogs.withIndex()) {
        println("\n--- Собака №${index + 1} ---")
        dog?.printInfo()
    }
    println()
    // Работа с первой функцией
    println("\nТестируем функцию с задержкой:")
    dogs[0]?.runWithDelay(2000)
    println("\nВведите количество запусков для сопрограмм:")
    print("n = ")
    val n: Int = readLine()!!.toInt()
    // Работа со второй функцией
    println("\nТестируем функцию в сопрограммах:")

    // Запускаем для всех собак параллельно
    coroutineScope {
        for (dog in dogs) {
            if (dog != null) {
                launch {
                    dog.runInCoroutine(n)
                }
            }
        }
    }
    println()
    println("ПРОГРАММА ЗАВЕРШЕНА!")
}