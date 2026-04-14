class NotesApp {
    private val archives = mutableListOf<Archive>()

    fun start() {
        showArchivesMenu()
        println("Программа завершена.")
    }

    private fun showArchivesMenu() {
        Menu(
            headerProvider = { "Список архивов:" },
            itemsProvider = {
                val items = mutableListOf<MenuItem>()

                items.add(
                    MenuItem("Создать архив") {
                        createArchive()
                    }
                )

                archives.forEach { archive ->
                    items.add(
                        MenuItem(archive.name) {
                            showNotesMenu(archive)
                        }
                    )
                }

                items
            },
            exitTitle = "Выход"
        ).show()
    }

    private fun createArchive() {
        val archiveName = Console.readNotBlankOrBack(
            prompt = "Введите имя архива:",
            emptyMessage = "Имя архива не может быть пустым."
        ) ?: return

        archives.add(Archive(archiveName))
        println("Архив \"$archiveName\" создан.")
    }

    private fun showNotesMenu(archive: Archive) {
        Menu(
            headerProvider = {
                "Архив: ${archive.name}\nСписок заметок:"
            },
            itemsProvider = {
                val items = mutableListOf<MenuItem>()

                items.add(
                    MenuItem("Создать заметку") {
                        createNote(archive)
                    }
                )

                archive.notes.forEach { note ->
                    items.add(
                        MenuItem(note.title) {
                            showNoteScreen(note)
                        }
                    )
                }

                items
            },
            exitTitle = "Назад"
        ).show()
    }

    private fun createNote(archive: Archive) {
        val noteTitle = Console.readNotBlankOrBack(
            prompt = "Введите название заметки:",
            emptyMessage = "Название заметки не может быть пустым."
        ) ?: return

        val noteContent = Console.readNotBlankOrBack(
            prompt = "Введите текст заметки:",
            emptyMessage = "Текст заметки не может быть пустым."
        ) ?: return

        archive.notes.add(Note(noteTitle, noteContent))
        println("Заметка \"$noteTitle\" создана.")
    }

    private fun showNoteScreen(note: Note) {
        Menu(
            headerProvider = {
                "Заметка: ${note.title}\n\n${note.content}"
            },
            itemsProvider = { emptyList() },
            exitTitle = "Назад"
        ).show()
    }
}