import model.Persona

abstract class MembreEquip constructor(
    idPilot: String,
    nomPilot: String,
    var pais: String,
) : Persona(id = idPilot, nom = nomPilot)