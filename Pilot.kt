//classe pilot
class Pilot(
    idPilot: String,
    nomPilot: String,
    pais: String,
    var numero: Int,
    var punts: Int = 0,
) : MembreEquip(idPilot, nomPilot, pais) {
    //mostrar informació del pilot
    override fun mostrarInfo(): String {
        return "$nom (#$numero) - $punts punts".toString()
    }
}