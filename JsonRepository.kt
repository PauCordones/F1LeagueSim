import java.io.File

class JsonRepository<T>(
    private val fileName: String,
    private val serialize: (T) -> String,
    private val deserialize: (String) -> T
) : Repository<T> {

    private val file = File(fileName)

    override fun save(item: T) {
        try {
            file.appendText(serialize(item) + "\n")
        } catch (e: Exception) {
            println("Error guardant: ${e.message}")
        }
    }

    override fun findAll(): List<T> {
        return try {
            if (!file.exists()) return emptyList()
            file.readLines().map { deserialize(it) }
        } catch (e: Exception) {
            println("Error llegint: ${e.message}")
            emptyList()
        }
    }

    override fun delete(id: String) {
        try {
            if (!file.exists()) return
            val updated = file.readLines().filter { !it.contains(id) }
            file.writeText(updated.joinToString("\n"))
        } catch (e: Exception) {
            println("Error eliminant: ${e.message}")
        }
    }
    fun updateAll(items: List<T>) {
        try {
            file.writeText(items.joinToString("\n") { serialize(it) })
        } catch (e: Exception) {
            println("Error actualitzant dades: ${e.message}")
        }
    }
}