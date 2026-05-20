package org.mitienda.project.modelo

data class IndicadorResumen(
    val titulo: String,
    val valor: String,
    val detalle: String,
    val tendencia: String,
)

data class Producto(
    val codigo: String,
    val nombre: String,
    val categoria: String,
    val precio: String,
    val stock: Int,
    val estado: String,
)

data class VentaReciente(
    val numeroBoleta: String,
    val cliente: String,
    val monto: String,
    val estado: String,
    val metodoPago: String = "Efectivo",
)

data class Proveedor(
    val nombre: String,
    val contacto: String,
    val rubro: String,
    val estado: String,
    val telefono: String = "",
)

data class UsuarioSistema(
    val nombre: String,
    val usuario: String,
    val rol: String,
    val estado: String,
)

data class AlertaInventario(
    val producto: String,
    val unidadesDisponibles: Int,
    val sugerencia: String,
)

data class AccionRapida(
    val titulo: String,
    val descripcion: String,
)

enum class SeccionTienda(val titulo: String, val descripcion: String) {
    PANEL("Panel general", "Vista completa del negocio y alertas mas importantes"),
    PRODUCTOS("Productos", "Catalogo, categorias y fichas de producto"),
    INVENTARIO("Inventario", "Stock actual, reposicion y movimientos"),
    VENTAS("Ventas", "Seguimiento de ventas, clientes y comprobantes"),
    PROVEEDORES("Proveedores", "Registro de proveedores y abastecimiento"),
    USUARIOS("Usuarios", "Accesos, roles y cuentas del sistema"),
    REPORTES("Reportes", "Resumenes listos para futuros analisis"),
}

data class EstadoVisualTienda(
    val nombreNegocio: String,
    val propietario: String,
    val resumenes: List<IndicadorResumen>,
    val productos: List<Producto>,
    val ventasRecientes: List<VentaReciente>,
    val proveedores: List<Proveedor>,
    val usuarios: List<UsuarioSistema>,
    val alertasInventario: List<AlertaInventario>,
    val accionesRapidas: List<AccionRapida>,
)

data class CredencialesLogin(
    val usuario: String = "",
    val clave: String = "",
)

data class FormularioProducto(
    val codigo: String = "",
    val nombre: String = "",
    val categoria: String = "",
    val precio: String = "",
    val stock: String = "",
)

data class FormularioVenta(
    val numeroBoleta: String = "",
    val cliente: String = "",
    val monto: String = "",
    val metodoPago: String = "",
    val estado: String = "",
)

data class FormularioProveedor(
    val nombre: String = "",
    val contacto: String = "",
    val telefono: String = "",
    val rubro: String = "",
    val estado: String = "",
)

data class FormularioUsuario(
    val nombre: String = "",
    val usuario: String = "",
    val rol: String = "",
    val estado: String = "",
)
