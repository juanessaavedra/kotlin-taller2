package EjercicioA

class Pedido {
    private val items = mutableListOf<MenuItem>()

    // Agregar producto al pedido
    fun agregarItem(item: MenuItem) {
        items.add(item)
        println("${item.nombre} agregado al pedido")
    }

    // Eliminar producto por ID
    fun eliminarItem(id: Int) {
        val item = items.find { it.id == id }
        if (item != null) {
            items.remove(item)
            println("${item.nombre} eliminado")
        } else {
            println("Producto no encontrado")
        }
    }

    // Obtener lista de productos
    fun obtenerItems(): List<MenuItem> = items

    // Calcular suma de precios
    fun calcularSubtotal(): Double = items.sumOf { it.precio }

    // Aplicar descuento automático (10% si > $100.000)
    fun calcularTotal(): Double {
        val subtotal = calcularSubtotal()
        return if (subtotal > 100000) {
            subtotal * 0.9  // Aplica 10% de descuento
        } else {
            subtotal
        }
    }

    // Verificar si hay descuento
    fun tieneDescuento(): Boolean = calcularSubtotal() > 100000

    // Mostrar detalles del pedido
    fun mostrarResumen() {
        println("RESUMEN DEL PEDIDO")
        items.forEach { item ->
            println("  - ${item.nombre}: $${item.precio}")
        }

        val subtotal = calcularSubtotal()
        println("\nSubtotal: ${subtotal}")

        if (tieneDescuento()) {
            val descuento = subtotal * 0.1
            println("Descuento 10%: -$${descuento}")
        }

        val total = calcularTotal()
        println("TOTAL: $${total}")
    }

    // Contar productos
    fun totalItems(): Int = items.size
}