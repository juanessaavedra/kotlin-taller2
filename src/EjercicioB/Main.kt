package EjercicioB

val medicos = listOf(
    Medico(1, "Dr. Juan Pérez", "Cardiología"),
    Medico(2, "Dra. María García", "Pediatría"),
    Medico(3, "Dr. Carlos López", "Dermatología"),
    Medico(4, "Dra. Ana Martínez", "Ginecología"),
    Medico(5, "Dr. Roberto Díaz", "Oftalmología")
)

fun main() {
    val citas = mutableListOf<Cita>()

    var continuar = true
    while (continuar) {
        println("\n1. Agendar cita  2. Cancelar cita  3. Ver resumen  4. Salir")
        print("Opción: ")
        when (readln()) {
            "1" -> run {
                print("Nombre: "); val nombre = readln()
                print("Documento: "); val documento = readln()
                print("EPS: "); val eps = readln()
                val paciente = Paciente(nombre, documento, eps)

                // Seleccionar especialidad
                val especialidades = medicos.map { it.especialidad }.distinct()
                especialidades.forEachIndexed { i, e -> println("${i+1}. $e") }
                print("Especialidad: ")
                val numEsp = readln().toIntOrNull()
                if (numEsp == null || numEsp < 1 || numEsp > especialidades.size) {
                    println("Opción inválida"); return@run
                }
                val especialidad = especialidades[numEsp - 1]

                // Seleccionar médico
                val medicosFiltrados = medicos.filter { it.especialidad == especialidad }
                medicosFiltrados.forEach { println("${it.id}. ${it.nombre}") }
                print("ID del médico: ")
                val idMedico = readln().toIntOrNull()
                val medico = medicosFiltrados.find { it.id == idMedico }
                if (medico == null) { println("Médico no encontrado"); return@run }

                // Seleccionar hora
                val horas = medico.horariosDisponibles.sorted()
                if (horas.isEmpty()) { println("Sin horarios disponibles"); return@run }
                horas.forEach { println("$it:00") }
                print("Hora: ")
                val hora = readln().toIntOrNull()
                if (hora == null || !horas.contains(hora)) { println("Hora inválida"); return@run }

                // Agendar
                if (medico.ocuparHora(hora)) {
                    citas.add(Cita(paciente, medico, hora))
                    println("Cita agendada: ${medico.nombre} a las $hora:00")
                }
            }
            "2" -> {
                print("Documento del paciente: ")
                val doc = readln()
                val cita = citas.find { it.paciente.documento == doc }
                if (cita != null) {
                    cita.medico.liberarHora(cita.hora)
                    citas.remove(cita)
                    println("Cita cancelada")
                } else println("No se encontró la cita")
            }
            "3" -> {
                citas.forEach { c ->
                    println("${c.paciente.nombre} | ${c.medico.nombre} | ${c.medico.especialidad} | ${c.hora}:00")
                }
            }
            "4" -> continuar = false
        }
    }
}