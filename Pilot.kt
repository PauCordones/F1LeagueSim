import model.Pais
//classe pilot
class Pilot(
    idPilot: String,
    nomPilot: String,
    pais: Pais,
    var numero: Int,
    var punts: Int = 0,
) : MembreEquip(idPilot, nomPilot, pais) {

    init {
        require(numero > 0) { "El número del pilot ha de ser positiu." }
        assert(numero > 0) { "El número del pilot no pot ser 0." }
    }

    //mostrar informació del pilot
    override fun mostrarInfo(): String {
        return "$nom (#$numero) - $punts punts"
    }
}