import model.*

val pilotRepository = JsonRepository<Pilot>(
    "pilots.json",
    serialize = { "${it.id};${it.nom};${it.pais};${it.numero};${it.punts}" },
    deserialize = {
        val parts = it.split(";")
        Pilot(
            parts[0],
            parts[1],
            Pais.valueOf(parts[2]),
            parts[3].toInt(),
            parts[4].toInt()
        )
    }
)

val equipRepository = JsonRepository<Equip>(
    "equips.json",
    serialize = { "${it.idEquip};${it.nomEquip};${it.pressupost}" },
    deserialize = {
        val parts = it.split(";")
        Equip(
            parts[0],
            parts[1],
            parts[2].toDouble()
        )
    }
)

val cursaRepository = JsonRepository<Cursa>(
    "curses.json",
    serialize = { "${it.idCursa};${it.nomCursa};${it.data}" },
    deserialize = {
        val parts = it.split(";")
        Cursa(
            parts[0],
            parts[1],
            parts[2]
        )
    }
)