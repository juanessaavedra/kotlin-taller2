package EjercicioA


val menu = listOf(
    MenuItem(1, "Hamburguesa Clásica", "Carne y lechuga", 25000.0),
    MenuItem(2, "Hamburguesa Premium", "Con queso y bacon", 35000.0),
    MenuItem(3, "Pizza Margarita", "Queso y albahaca", 40000.0),
    MenuItem(4, "Pizza Pepperoni", "Queso y pepperoni", 45000.0),
    MenuItem(5, "Pollo Frito", "Pechuga empanizada", 30000.0),
    MenuItem(6, "Ensalada Cesar", "Lechuga y croutones", 22000.0),
    MenuItem(7, "Tacos x3", "Carne molida", 28000.0),
    MenuItem(8, "Sándwich Italiano", "Carnes frías", 32000.0),
    MenuItem(9, "Nuggets x12", "Pollo empanizado", 26000.0),
    MenuItem(10, "Nachos con Queso", "Nachos crujientes", 24000.0)
)

fun main() {
    val pedidos = mutableListOf<Pair<Cliente, Pedido>>()

    var continuar = true
    while (continuar) {
        println("\n1. Nuevo pedido  2. Ver reporte  3. Salir")
        println("Opción: ")
        when (readln()) {
            "1" -> {
                // Registrar cliente
                print("Nombre: "); val nombre = readln()
                print("Cédula: "); val cedula = readln()
                print("Teléfono: "); val telefono = readln()
                val cliente = Cliente(nombre, cedula, telefono)
                val pedido = Pedido()

                var haciendo = true
                while (haciendo) {
                    println("\n1. Ver menú  2. Agregar  3. Eliminar  4. Ver pedido  5. Finalizar")
                    print("Opción: ")
                    when (readln()) {
                        "1" -> menu.forEach { println("${it.id}. ${it.nombre} - $${it.precio}") }
                        "2" -> {
                            print("ID del producto: ")
                            val id = readln().toIntOrNull()
                            val item = menu.find { it.id == id }
                            if (item != null) pedido.agregarItem(item)
                            else println("ID inválido")
                        }
                        "3" -> {
                            print("ID a eliminar: ")
                            val id = readln().toIntOrNull()
                            if (id != null) pedido.eliminarItem(id)
                        }
                        "4" -> pedido.mostrarResumen()
                        "5" -> {
                            if (pedido.totalItems() > 0) {
                                pedidos.add(Pair(cliente, pedido))
                                haciendo = false
                            } else println("El pedido está vacío")
                        }
                    }
                }
            }
            "2" -> {
                pedidos.forEach { (c, p) ->
                    println("${c.nombre} | Items: ${p.totalItems()} | Total: $${p.calcularTotal()}")
                }
            }
            "3" -> continuar = false
        }
    }
}