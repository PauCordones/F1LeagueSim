import androidx.compose.runtime.*
import model.*

class MainViewModel {

    // estat
    var pilots = mutableStateListOf<Pilot>()
        private set

    var nomPilot by mutableStateOf("")
    var idPilot by mutableStateOf("")
    var numeroPilot by mutableStateOf("")

    var missatge by mutableStateOf("")

    init {
        // carregar dades del repository
        pilots.addAll(pilotRepository.findAll())
    }

    fun crearPilot() {
        try {
            val numero = numeroPilot.toInt()
            val pilot = Pilot(
                idPilot,
                nomPilot,
                Pais.ESPANYA, // simplificat
                numero
            )

            pilots.add(pilot)
            pilotRepository.save(pilot)

            missatge = "Pilot creat correctament"

            // netejar inputs
            idPilot = ""
            nomPilot = ""
            numeroPilot = ""

        } catch (e: Exception) {
            missatge = "Error: ${e.message}"
        }
    }
}