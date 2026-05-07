package EjercicioB

class Medico(
    val id: Int,
    val nombre: String,
    val especialidad: String
) {
    val horariosDisponibles = mutableSetOf<Int>()

    init {
        for (hora in 8..17) {
            horariosDisponibles.add(hora)
        }
    }

    fun ocuparHora(hora: Int): Boolean {
        return horariosDisponibles.remove(hora)
    }

    fun liberarHora(hora: Int) {
        horariosDisponibles.add(hora)
    }
}