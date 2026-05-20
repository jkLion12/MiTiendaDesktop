package org.mitienda.project.ui.estado

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import org.mitienda.project.datos.DatosDemostracionTienda
import org.mitienda.project.modelo.AccionRapida
import org.mitienda.project.modelo.AlertaInventario
import org.mitienda.project.modelo.CredencialesLogin
import org.mitienda.project.modelo.EstadoVisualTienda
import org.mitienda.project.modelo.FormularioProducto
import org.mitienda.project.modelo.FormularioProveedor
import org.mitienda.project.modelo.FormularioUsuario
import org.mitienda.project.modelo.FormularioVenta
import org.mitienda.project.modelo.IndicadorResumen
import org.mitienda.project.modelo.Producto
import org.mitienda.project.modelo.Proveedor
import org.mitienda.project.modelo.SeccionTienda
import org.mitienda.project.modelo.UsuarioSistema
import org.mitienda.project.modelo.VentaReciente

class EstadoAplicacionTienda(
    datosIniciales: EstadoVisualTienda,
    seccionInicial: SeccionTienda = SeccionTienda.PANEL,
) {
    private val nombreNegocio = datosIniciales.nombreNegocio
    private val propietario = datosIniciales.propietario
    private val accionesRapidasBase = datosIniciales.accionesRapidas

    var credencialesLogin by mutableStateOf(CredencialesLogin())
        private set

    var sesionIniciada by mutableStateOf(false)
        private set

    var seccionActual by mutableStateOf(seccionInicial)
        private set

    var productos by mutableStateOf(datosIniciales.productos)
        private set

    var ventasRecientes by mutableStateOf(datosIniciales.ventasRecientes)
        private set

    var proveedores by mutableStateOf(datosIniciales.proveedores)
        private set

    var usuarios by mutableStateOf(datosIniciales.usuarios)
        private set

    var formularioProducto by mutableStateOf(
        FormularioProducto(
            codigo = "PR-${(datosIniciales.productos.size + 101).toString().padStart(3, '0')}",
        ),
    )
        private set

    var formularioVenta by mutableStateOf(
        FormularioVenta(
            numeroBoleta = "B001-${2450 + datosIniciales.ventasRecientes.size + 1}",
            metodoPago = "Efectivo",
            estado = "Pagado",
        ),
    )
        private set

    var formularioProveedor by mutableStateOf(
        FormularioProveedor(
            estado = "Activo",
        ),
    )
        private set

    var formularioUsuario by mutableStateOf(
        FormularioUsuario(
            rol = "Cajera",
            estado = "Activo",
        ),
    )
        private set

    var ultimoMensaje by mutableStateOf("Todo listo para registrar nuevos movimientos.")
        private set

    val datosActuales: EstadoVisualTienda
        get() = EstadoVisualTienda(
            nombreNegocio = nombreNegocio,
            propietario = propietario,
            resumenes = construirResumenes(),
            productos = productos,
            ventasRecientes = ventasRecientes,
            proveedores = proveedores,
            usuarios = usuarios,
            alertasInventario = construirAlertasInventario(),
            accionesRapidas = construirAccionesRapidas(),
        )

    fun cambiarSeccion(nuevaSeccion: SeccionTienda) {
        seccionActual = nuevaSeccion
    }

    fun actualizarUsuario(usuario: String) {
        credencialesLogin = credencialesLogin.copy(usuario = usuario)
    }

    fun actualizarClave(clave: String) {
        credencialesLogin = credencialesLogin.copy(clave = clave)
    }

    fun iniciarSesion() {
        sesionIniciada = true
    }

    fun actualizarFormularioProducto(transformacion: (FormularioProducto) -> FormularioProducto) {
        formularioProducto = transformacion(formularioProducto)
    }

    fun actualizarFormularioVenta(transformacion: (FormularioVenta) -> FormularioVenta) {
        formularioVenta = transformacion(formularioVenta)
    }

    fun actualizarFormularioProveedor(transformacion: (FormularioProveedor) -> FormularioProveedor) {
        formularioProveedor = transformacion(formularioProveedor)
    }

    fun actualizarFormularioUsuario(transformacion: (FormularioUsuario) -> FormularioUsuario) {
        formularioUsuario = transformacion(formularioUsuario)
    }

    fun registrarProducto() {
        if (formularioProducto.nombre.isBlank() || formularioProducto.categoria.isBlank() || formularioProducto.precio.isBlank()) {
            ultimoMensaje = "Completa nombre, categoria y precio del producto."
            return
        }

        val stockNumerico = formularioProducto.stock.toIntOrNull() ?: 0
        val estadoStock = when {
            stockNumerico <= 10 -> "Stock bajo"
            stockNumerico <= 25 -> "Stock medio"
            else -> "Disponible"
        }

        val productoNuevo = Producto(
            codigo = formularioProducto.codigo.ifBlank { generarCodigoProducto() },
            nombre = formularioProducto.nombre,
            categoria = formularioProducto.categoria,
            precio = formularioProducto.precio,
            stock = stockNumerico,
            estado = estadoStock,
        )

        productos = listOf(productoNuevo) + productos
        formularioProducto = FormularioProducto(codigo = generarCodigoProducto())
        ultimoMensaje = "Producto registrado: ${productoNuevo.nombre}"
        seccionActual = SeccionTienda.PRODUCTOS
    }

    fun registrarVenta() {
        if (formularioVenta.cliente.isBlank() || formularioVenta.monto.isBlank()) {
            ultimoMensaje = "Completa cliente y monto de la venta."
            return
        }

        val ventaNueva = VentaReciente(
            numeroBoleta = formularioVenta.numeroBoleta.ifBlank { generarNumeroBoleta() },
            cliente = formularioVenta.cliente,
            monto = formularioVenta.monto,
            estado = formularioVenta.estado.ifBlank { "Pagado" },
            metodoPago = formularioVenta.metodoPago.ifBlank { "Efectivo" },
        )

        ventasRecientes = listOf(ventaNueva) + ventasRecientes
        formularioVenta = FormularioVenta(
            numeroBoleta = generarNumeroBoleta(),
            metodoPago = "Efectivo",
            estado = "Pagado",
        )
        ultimoMensaje = "Venta registrada para ${ventaNueva.cliente}"
        seccionActual = SeccionTienda.VENTAS
    }

    fun registrarProveedor() {
        if (formularioProveedor.nombre.isBlank() || formularioProveedor.contacto.isBlank() || formularioProveedor.rubro.isBlank()) {
            ultimoMensaje = "Completa nombre, contacto y rubro del proveedor."
            return
        }

        val proveedorNuevo = Proveedor(
            nombre = formularioProveedor.nombre,
            contacto = formularioProveedor.contacto,
            rubro = formularioProveedor.rubro,
            estado = formularioProveedor.estado.ifBlank { "Activo" },
            telefono = formularioProveedor.telefono,
        )

        proveedores = listOf(proveedorNuevo) + proveedores
        formularioProveedor = FormularioProveedor(estado = "Activo")
        ultimoMensaje = "Proveedor agregado: ${proveedorNuevo.nombre}"
        seccionActual = SeccionTienda.PROVEEDORES
    }

    fun registrarUsuario() {
        if (formularioUsuario.nombre.isBlank() || formularioUsuario.usuario.isBlank()) {
            ultimoMensaje = "Completa nombre y usuario del personal."
            return
        }

        val usuarioNuevo = UsuarioSistema(
            nombre = formularioUsuario.nombre,
            usuario = formularioUsuario.usuario,
            rol = formularioUsuario.rol.ifBlank { "Cajera" },
            estado = formularioUsuario.estado.ifBlank { "Activo" },
        )

        usuarios = listOf(usuarioNuevo) + usuarios
        formularioUsuario = FormularioUsuario(rol = "Cajera", estado = "Activo")
        ultimoMensaje = "Usuario creado: ${usuarioNuevo.usuario}"
        seccionActual = SeccionTienda.USUARIOS
    }

    private fun construirResumenes(): List<IndicadorResumen> {
        val totalVentas = ventasRecientes.size
        val totalProductos = productos.size
        val totalProveedores = proveedores.size
        val totalUsuarios = usuarios.size
        val totalStockBajo = productos.count { it.stock <= 10 }
        val montoUltimasVentas = ventasRecientes.take(6).sumOf { convertirMonedaANumero(it.monto) }

        return listOf(
            IndicadorResumen("Ventas del dia", "S/ ${formatearDecimal(montoUltimasVentas)}", "$totalVentas comprobantes simulados", "+actividad"),
            IndicadorResumen("Productos activos", totalProductos.toString(), "${productos.map { it.categoria }.distinct().size} categorias visibles", "+catalogo"),
            IndicadorResumen("Stock bajo", totalStockBajo.toString().padStart(2, '0'), "Productos por reponer pronto", "vigilar"),
            IndicadorResumen("Usuarios y proveedores", "${totalUsuarios + totalProveedores}", "$totalUsuarios usuarios y $totalProveedores proveedores", "equipo listo"),
        )
    }

    private fun construirAlertasInventario(): List<AlertaInventario> {
        return productos
            .filter { it.stock <= 12 }
            .sortedBy { it.stock }
            .take(5)
            .map {
                AlertaInventario(
                    producto = it.nombre,
                    unidadesDisponibles = it.stock,
                    sugerencia = if (it.stock <= 5) "Programar compra urgente" else "Revisar reposicion esta semana",
                )
            }
            .ifEmpty {
                listOf(
                    AlertaInventario(
                        producto = "Inventario estable",
                        unidadesDisponibles = 24,
                        sugerencia = "No hay alertas criticas por ahora",
                    ),
                )
            }
    }

    private fun construirAccionesRapidas(): List<AccionRapida> {
        val accionesDinamicas = listOf(
            AccionRapida("Nueva venta", "Registrar cobros, cliente y metodo de pago"),
            AccionRapida("Nuevo proveedor", "Guardar contacto, rubro y telefono comercial"),
            AccionRapida("Nuevo usuario", "Asignar acceso y rol al personal"),
        )
        return accionesDinamicas + accionesRapidasBase.take(1)
    }

    private fun generarCodigoProducto(): String {
        return "PR-${(productos.size + 101).toString().padStart(3, '0')}"
    }

    private fun generarNumeroBoleta(): String {
        return "B001-${2450 + ventasRecientes.size + 1}"
    }

    private fun convertirMonedaANumero(monto: String): Double {
        return monto
            .replace("S/", "")
            .replace(",", "")
            .trim()
            .toDoubleOrNull()
            ?: 0.0
    }

    private fun formatearDecimal(numero: Double): String {
        return "%.2f".format(numero)
    }
}

@Composable
fun recordarEstadoAplicacionTienda(): EstadoAplicacionTienda {
    return remember {
        EstadoAplicacionTienda(
            datosIniciales = DatosDemostracionTienda.crearEstadoInicial(),
        )
    }
}
