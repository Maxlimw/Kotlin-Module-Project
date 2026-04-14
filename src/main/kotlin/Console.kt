import java.util.Scanner

object Console {
    private val scanner = Scanner(System.`in`)

    fun readLine(): String {
        return scanner.nextLine()
    }

    fun readNotBlankOrBack(prompt: String, emptyMessage: String): String? {
        while (true) {
            println(prompt)
            println("0. Назад")

            val input = readLine().trim()

            when {
                input == "0" -> return null
                input.isEmpty() -> println(emptyMessage)
                else -> return input
            }
        }
    }
}