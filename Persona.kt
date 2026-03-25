abstract class Persona(
    val id: String,
    var nom: String
) {
    abstract fun mostrarInfo(): String
}