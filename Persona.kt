package model

abstract class Persona {
    val id: String
    var nom: String

    constructor(id: String, nom: String) {
        this.id = id
        this.nom = nom
    }

    abstract fun mostrarInfo(): String
}