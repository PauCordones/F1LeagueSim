import model.Persona
import model.Pais


abstract class MembreEquip constructor(
    idPilot: String,
    nomPilot: String,
    var pais: Pais,
) : Persona(id = idPilot, nom = nomPilot)