import model.*

//classe equip
class Equip(
    val idEquip: String,
    var nomEquip: String,
    var pressupost: Double
) {
    //afegir i eliminar pilots
    val pilots: MutableList<Pilot> = mutableListOf()
    fun afegirPilot(pilot: Pilot) {
        pilots.add(pilot)
    }
    fun eliminarPilot(pilot: Pilot) {
        pilots.remove(pilot)
    }
    fun mostrarPilots(): List<Pilot> {
        return pilots
    }
}