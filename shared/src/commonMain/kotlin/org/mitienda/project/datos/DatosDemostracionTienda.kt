package org.mitienda.project.datos

import org.mitienda.project.modelo.AccionRapida
import org.mitienda.project.modelo.AlertaInventario
import org.mitienda.project.modelo.EstadoVisualTienda
import org.mitienda.project.modelo.IndicadorResumen
import org.mitienda.project.modelo.Producto
import org.mitienda.project.modelo.Proveedor
import org.mitienda.project.modelo.UsuarioSistema
import org.mitienda.project.modelo.VentaReciente

object DatosDemostracionTienda {
    fun crearEstadoInicial(): EstadoVisualTienda {
        return EstadoVisualTienda(
            nombreNegocio = "Mi Tienda Central",
            propietario = "Administrador principal",
            resumenes = listOf(
                IndicadorResumen("Ventas del dia", "S/ 4,860", "18 comprobantes registrados", "+12%"),
                IndicadorResumen("Productos activos", "248", "32 categorias visibles", "+8 nuevos"),
                IndicadorResumen("Stock bajo", "07", "Productos por reponer pronto", "-3 vs ayer"),
                IndicadorResumen("Proveedores", "16", "12 con entrega semanal", "2 nuevos"),
            ),
            productos = listOf(
                Producto("PR-001", "Arroz extra 5kg", "Abarrotes", "S/ 26.50", 42, "Disponible"),
                Producto("PR-014", "Aceite vegetal 1L", "Abarrotes", "S/ 11.90", 18, "Stock medio"),
                Producto("PR-032", "Galletas surtidas", "Snacks", "S/ 4.50", 9, "Stock bajo"),
                Producto("PR-067", "Leche evaporada", "Lacteos", "S/ 5.20", 56, "Disponible"),
                Producto("PR-105", "Detergente bolsa", "Limpieza", "S/ 8.80", 13, "Stock medio"),
            ),
            ventasRecientes = listOf(
                VentaReciente("B001-2451", "Cliente mostrador", "S/ 78.40", "Pagado", "Efectivo"),
                VentaReciente("B001-2452", "Restaurante Sol", "S/ 326.00", "Preparando pedido", "Transferencia"),
                VentaReciente("B001-2453", "Ana Torres", "S/ 42.80", "Pagado", "Yape"),
                VentaReciente("B001-2454", "Juan Perez", "S/ 119.90", "Pendiente entrega", "Tarjeta"),
            ),
            proveedores = listOf(
                Proveedor("Distribuidora Norte", "Mariela Castro", "Abarrotes", "Activo", "987654321"),
                Proveedor("Limpio Hogar SAC", "Victor Salinas", "Limpieza", "Activo", "976543210"),
                Proveedor("Lacteos Andinos", "Paola Rios", "Lacteos", "Entrega manana", "965432109"),
                Proveedor("Snacks del Sur", "Rene Flores", "Snacks", "Revisar precios", "954321098"),
            ),
            usuarios = listOf(
                UsuarioSistema("Carlos Mendoza", "admin", "Administrador", "Activo"),
                UsuarioSistema("Lucia Rojas", "caja01", "Cajera", "Activo"),
                UsuarioSistema("Miguel Arias", "almacen01", "Almacenero", "Turno tarde"),
            ),
            alertasInventario = listOf(
                AlertaInventario("Galletas surtidas", 9, "Reponer antes del viernes"),
                AlertaInventario("Azucar rubia 1kg", 6, "Consultar proveedor habitual"),
                AlertaInventario("Jabon liquido", 4, "Programar compra urgente"),
            ),
            accionesRapidas = listOf(
                AccionRapida("Registrar venta", "Abrir formulario de caja y generar comprobante"),
                AccionRapida("Nuevo producto", "Crear ficha con precio, categoria y stock inicial"),
                AccionRapida("Nuevo usuario", "Crear acceso con rol para el personal del negocio"),
            ),
        )
    }
}
