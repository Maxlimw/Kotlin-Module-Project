class MenuItem(
    val title: String,
    val action: () -> Unit
)

class Menu(
    private val headerProvider: () -> String,
    private val itemsProvider: () -> List<MenuItem>,
    private val exitTitle: String
) {
    fun show() {
        while (true) {
            println()
            println(headerProvider())

            val items = itemsProvider()

            items.forEachIndexed { index, item ->
                println("$index. ${item.title}")
            }
            println("${items.size}. $exitTitle")

            val input = Console.readLine()
            val selectedIndex = input.toIntOrNull()

            when {
                selectedIndex == null -> println("Нужно ввести цифру.")
                selectedIndex !in 0..items.size -> println("Такого пункта меню нет.")
                selectedIndex == items.size -> return
                else -> items[selectedIndex].action()
            }
        }
    }
}