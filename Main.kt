import kotlin.system.exitProcess
import model.*
fun main() {

    val pilots = pilotRepository.findAll().toMutableList()
    val equips = equipRepository.findAll().toMutableList()
    val curses = cursaRepository.findAll().toMutableList()

    println("Dades carregades.")


    while (true) {
        println("\n========= F1 MANAGER SIMULATOR (per Pau Cordones) =========")
        println("1. Crear pilot")
        println("2. Crear equip")
        println("3. Afegir pilot a equip")
        println("4. Veure equips")
        println("5. Veure pilots")
        println("6. Eliminar pilot d'un equip")
        println("7. Registrar una cursa")
        println("8. Veure dades d'una cursa")
        println("0. Sortir")
        print("Escull una opció: ")

        when (readln().trim()) {

            "1" -> {   // CREAR PILOT
                print("ID del pilot: ")
                val id = readln()

                print("Nom del pilot: ")
                val nom = readln()

                print("País: ")
                val pais = try {
                    Pais.valueOf(readln().uppercase())
                } catch (e: Exception) {
                    println("País no vàlid.")
                    continue
                }

                print("Número: ")
                val numero = try {
                    val num = readln().toInt()
                    if (num <= 0) throw IllegalArgumentException("El número del pilot ha de ser més gran que 0.")
                    num
                } catch (e: Exception) {
                    println("Número no vàlid: ${e.message}")
                    continue
                }

                val pilot = Pilot(id, nom, pais, numero)
                pilots.add(pilot)
                pilotRepository.save(pilot)

                println("El pilot ${pilot.nom} s'ha registrat correctament.")
            }

            "2" -> {   // CREAR EQUIP
                print("ID de l'equip: ")
                val id = readln()

                print("Nom de l'equip: ")
                val nom = readln()

                print("Pressupost: ")
                val pressupost = readln().toDouble()

                val equip = Equip(id, nom, pressupost)
                equips.add(equip)
                equipRepository.save(equip)

                println("Equip creat.")
            }

            "3" -> {   // AFEGIR PILOT A EQUIP
                print("ID del pilot: ")
                val idPilot = readln()

                print("ID de l'equip: ")
                val idEquip = readln()

                val pilot = pilots.find { it.id == idPilot }
                val equip = equips.find { it.idEquip == idEquip }

                if (pilot == null) {
                    println("Pilot no trobat.")
                } else if (equip == null) {
                    println("Equip no trobat.")
                } else {
                    equip.afegirPilot(pilot)
                    equipRepository.updateAll(equips)
                    println("El pilot ${pilot.nom} ha entrat al següent equip: ${equip.nomEquip}")
                }
            }

            "4" -> {   // VEURE EQUIPS
                if (equips.isEmpty()) {
                    println("No hi ha equips registrats.")
                } else {
                    equips.forEach { equip ->
                        println("\n${equip.nomEquip} (${equip.idEquip}) - Pressupost: ${equip.pressupost}")
                        if (equip.pilots.isEmpty()) {
                            println("  Sense pilots.")
                        } else {
                            equip.pilots.forEach {
                                println("  - ${it.mostrarInfo()}")
                            }
                        }
                    }
                }
            }

            "5" -> {   // VEURE PILOTS
                if (pilots.isEmpty()) {
                    println("No hi ha pilots registrats.")
                } else {
                    pilots.forEach {
                        println(it.mostrarInfo())
                    }
                }
            }

            "6" -> {   // ELIMINAR PILOT D'UN EQUIP
                print("ID del pilot: ")
                val idPilot = readln()

                print("ID de l'equip: ")
                val idEquip = readln()

                val pilot = pilots.find { it.id == idPilot }
                val equip = equips.find { it.idEquip == idEquip }

                if (pilot == null) {
                    println("Pilot no trobat.")
                } else if (equip == null) {
                    println("Equip no trobat.")
                } else if (!equip.pilots.contains(pilot)) {
                    println("Aquest pilot no està en aquest equip.")
                } else {
                    equip.eliminarPilot(pilot)
                    equipRepository.updateAll(equips)
                    println("El pilot ${pilot.nom} ha abandonat l'equip ${equip.nomEquip}.")
                }
            }

            "7" -> {   // REGISTRAR CURSA
                print("ID de la cursa: ")
                val id = readln()

                print("Nom de la cursa: ")
                val nom = readln()

                print("Data: ")
                val data = readln()

                val cursa = Cursa(id, nom, data)

                println("Introdueix resultats (escriu 'fi' per acabar):")
                while (true) {
                    print("ID pilot: ")
                    val idPilot = readln()
                    if (idPilot.lowercase() == "fi") break

                    val pilot = pilots.find { it.id == idPilot }

                    if (pilot == null) {
                        println("Pilot no trobat.")
                        continue
                    }

                    print("Posició: ")
                    val posicio = readln().toInt()

                    print("Punts: ")
                    val punts = readln().toInt()

                    pilot.punts += punts
                    pilotRepository.updateAll(pilots)

                    cursa.afegirResultat(Resultat(pilot, posicio, punts))
                }

                curses.add(cursa)
                cursaRepository.save(cursa)
                println("Cursa registrada correctament.")
            }

            "8" -> {   // VEURE CURSES
                if (curses.isEmpty()) {
                    println("No hi ha curses registrades.")
                } else {
                    curses.forEach { cursa ->
                        println("\n${cursa.nomCursa} (${cursa.data})")
                        if (cursa.resultats.isEmpty()) {
                            println("  Sense resultats.")
                        } else {
                            cursa.resultats.forEach {
                                println("  ${it.posicio}. ${it.pilot.nom} - ${it.punts} punts")
                            }
                        }
                    }
                }
            }

            "0" -> {
                println("Sortint...")
                exitProcess(0)
            }

            else -> println("Opció no vàlida.")
        }
    }
}