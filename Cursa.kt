//classe cursa
class Cursa(
    val idCursa: String,
    var nomCursa: String,
    var data: String
) {
    //afegir i mostrar resultats de curses
    val resultats: MutableList<Resultat> = mutableListOf()
    fun afegirResultat(resultat: Resultat) {
        resultats.add(resultat)
    }
    fun mostrarResultats(): List<Resultat> {
        return resultats
    }
}