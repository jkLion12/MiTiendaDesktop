package org.mitienda.project.ui.pantallas

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Login
import androidx.compose.material.icons.automirrored.rounded.TrendingUp
import androidx.compose.material.icons.rounded.AddBusiness
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Assessment
import androidx.compose.material.icons.rounded.Badge
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.CreditCard
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.Inventory2
import androidx.compose.material.icons.rounded.LocalMall
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.Payments
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PointOfSale
import androidx.compose.material.icons.rounded.Sell
import androidx.compose.material.icons.rounded.Storefront
import androidx.compose.material.icons.rounded.Widgets
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import org.mitienda.project.modelo.CredencialesLogin
import org.mitienda.project.modelo.EstadoVisualTienda
import org.mitienda.project.modelo.FormularioProducto
import org.mitienda.project.modelo.FormularioProveedor
import org.mitienda.project.modelo.FormularioUsuario
import org.mitienda.project.modelo.FormularioVenta
import org.mitienda.project.modelo.Producto
import org.mitienda.project.modelo.Proveedor
import org.mitienda.project.modelo.SeccionTienda
import org.mitienda.project.modelo.UsuarioSistema
import org.mitienda.project.modelo.VentaReciente
import org.mitienda.project.ui.componentes.EtiquetaEstado
import org.mitienda.project.ui.componentes.FilaDetalle
import org.mitienda.project.ui.componentes.TarjetaBase
import org.mitienda.project.ui.componentes.TituloSeccion
import org.mitienda.project.ui.componentes.colorEstadoSegunTexto
import org.mitienda.project.ui.estado.EstadoAplicacionTienda
import org.mitienda.project.ui.tema.ColoresTienda

@Composable
fun PantallaLogin(
    datos: EstadoVisualTienda,
    credenciales: CredencialesLogin,
    alCambiarUsuario: (String) -> Unit,
    alCambiarClave: (String) -> Unit,
    alIniciarSesion: () -> Unit,
) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        ColoresTienda.FondoGradienteSuperior,
                        ColoresTienda.FondoGradienteInferior,
                        MaterialTheme.colorScheme.surface,
                    ),
                ),
            )
            .imePadding(),
    ) {
        val esCompacto = maxWidth < 980.dp
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            item {
                if (esCompacto) {
                    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                        HeroLogin(datos)
                        TarjetaLogin(credenciales, alCambiarUsuario, alCambiarClave, alIniciarSesion)
                    }
                } else {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(24.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Box(modifier = Modifier.weight(1f)) { HeroLogin(datos) }
                        Box(modifier = Modifier.weight(0.86f)) {
                            TarjetaLogin(credenciales, alCambiarUsuario, alCambiarClave, alIniciarSesion)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroLogin(datos: EstadoVisualTienda) {
    Surface(
        shape = RoundedCornerShape(36.dp),
        color = ColoresTienda.FondoCabecera,
    ) {
        Column(
            modifier = Modifier.padding(30.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CajaIconoHero(Icons.Rounded.Storefront)
                Column {
                    Text("Acceso profesional", color = Color.White.copy(alpha = 0.72f), style = MaterialTheme.typography.labelLarge)
                    Text(datos.nombreNegocio, color = Color.White, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.ExtraBold)
                }
            }
            Text(
                text = "Una experiencia moderna para controlar stock, ventas, proveedores, usuarios y operaciones del negocio desde una sola consola.",
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.84f),
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                ChipHero("Inventario vivo", Icons.Rounded.Inventory2)
                ChipHero("Ventas agiles", Icons.Rounded.PointOfSale)
                ChipHero("Usuarios y roles", Icons.Rounded.AdminPanelSettings)
            }
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                ItemHero("Control de inventario y reposicion clara", Icons.Rounded.Inventory2)
                ItemHero("Registro elegante de ventas y caja", Icons.Rounded.Payments)
                ItemHero("Gestion profesional de productos, proveedores y usuarios", Icons.Rounded.Groups)
            }
        }
    }
}

@Composable
private fun TarjetaLogin(
    credenciales: CredencialesLogin,
    alCambiarUsuario: (String) -> Unit,
    alCambiarClave: (String) -> Unit,
    alIniciarSesion: () -> Unit,
) {
    TarjetaBase {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            CajaIconoFormulario(Icons.AutoMirrored.Rounded.Login)
            Column {
                Text("Iniciar sesion", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold)
                Text("Flujo visual listo para usuarios reales mas adelante.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        OutlinedTextField(
            value = credenciales.usuario,
            onValueChange = alCambiarUsuario,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(Icons.Rounded.Person, contentDescription = null) },
            label = { Text("Usuario") },
            placeholder = { Text("admin") },
            shape = RoundedCornerShape(20.dp),
            singleLine = true,
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = credenciales.clave,
            onValueChange = alCambiarClave,
            modifier = Modifier.fillMaxWidth(),
            leadingIcon = { Icon(Icons.Rounded.Lock, contentDescription = null) },
            label = { Text("Clave") },
            placeholder = { Text("123456") },
            shape = RoundedCornerShape(20.dp),
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
        )
        Spacer(modifier = Modifier.height(14.dp))
        TarjetaInfo("Por ahora puedes entrar con cualquier dato. Luego lo conectamos a una tabla real de usuarios.", Icons.Rounded.AdminPanelSettings)
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = alIniciarSesion,
            modifier = Modifier.fillMaxWidth().height(56.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = ColoresTienda.AcentoSecundario, contentColor = Color.White),
        ) {
            Icon(Icons.AutoMirrored.Rounded.Login, contentDescription = null, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.width(10.dp))
            Text("Entrar al sistema", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
        Spacer(modifier = Modifier.height(10.dp))
        TextButton(
            onClick = {
                alCambiarUsuario("admin")
                alCambiarClave("123456")
            },
            modifier = Modifier.align(Alignment.End),
        ) {
            Text("Autocompletar demo")
        }
    }
}

@Composable
fun PantallaTienda(estado: EstadoAplicacionTienda) {
    val datos = estado.datosActuales
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(MaterialTheme.colorScheme.background, ColoresTienda.FondoGradienteInferior),
                ),
            ),
    ) {
        val esCompacto = maxWidth < 1180.dp
        if (esCompacto) {
            PantallaTiendaCompacta(estado, datos)
        } else {
            Row(
                modifier = Modifier.fillMaxSize().padding(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                BarraLateral(
                    datos = datos,
                    seccionActual = estado.seccionActual,
                    alCambiarSeccion = estado::cambiarSeccion,
                    modifier = Modifier.width(312.dp),
                )
                ContenidoPrincipal(
                    estado = estado,
                    datos = datos,
                    compacto = false,
                    modifier = Modifier.weight(1f),
                )
            }
        }
    }
}

@Composable
private fun PantallaTiendaCompacta(
    estado: EstadoAplicacionTienda,
    datos: EstadoVisualTienda,
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        CabeceraCompacta(datos)
        NavegacionCompacta(
            seccionActual = estado.seccionActual,
            alCambiarSeccion = estado::cambiarSeccion,
        )
        BannerEstado(estado.ultimoMensaje)
        ContenidoPrincipal(
            estado = estado,
            datos = datos,
            compacto = true,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
        )
    }
}

@Composable
private fun BarraLateral(
    datos: EstadoVisualTienda,
    seccionActual: SeccionTienda,
    alCambiarSeccion: (SeccionTienda) -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxHeight(),
        shape = RoundedCornerShape(32.dp),
        color = ColoresTienda.FondoBarraLateral,
    ) {
        Column(modifier = Modifier.fillMaxSize().padding(18.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                CajaIconoHero(Icons.Rounded.Storefront)
                Column {
                    Text(datos.nombreNegocio, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = Color.White)
                    Text("Sistema premium de escritorio", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.74f))
                }
            }
            Spacer(modifier = Modifier.height(18.dp))
            Surface(shape = RoundedCornerShape(24.dp), color = Color.White.copy(alpha = 0.10f), modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.AutoMirrored.Rounded.TrendingUp, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
                        Text("Operacion del dia", color = Color.White, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    }
                    Text("Ya puedes simular productos, ventas, proveedores y usuarios desde la interfaz.", color = Color.White.copy(alpha = 0.80f), style = MaterialTheme.typography.bodyMedium)
                    EtiquetaEstado("Modo simulacion activo", ColoresTienda.AcentoSecundario)
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Modulos", style = MaterialTheme.typography.labelLarge, color = Color.White.copy(alpha = 0.76f), fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(10.dp))
            Column(
                modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                SeccionTienda.entries.forEach { seccion ->
                    ItemMenuLateral(
                        seccion = seccion,
                        seleccionada = seccion == seccionActual,
                        alSeleccionar = { alCambiarSeccion(seccion) },
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            Surface(shape = RoundedCornerShape(24.dp), color = Color.White.copy(alpha = 0.08f), modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    CajaIconoHero(Icons.Rounded.Person, tamano = 40.dp, iconoTamano = 18.dp)
                    Column {
                        Text(datos.propietario, style = MaterialTheme.typography.titleSmall, color = Color.White, fontWeight = FontWeight.SemiBold)
                        Text("Administrador", style = MaterialTheme.typography.bodySmall, color = Color.White.copy(alpha = 0.68f))
                    }
                }
            }
        }
    }
}

@Composable
private fun ContenidoPrincipal(
    estado: EstadoAplicacionTienda,
    datos: EstadoVisualTienda,
    compacto: Boolean,
    modifier: Modifier = Modifier,
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        contentPadding = PaddingValues(bottom = 12.dp),
    ) {
        if (!compacto) {
            item { CabeceraPrincipal(estado.seccionActual) }
            item { BannerEstado(estado.ultimoMensaje) }
        }
        item {
            when (estado.seccionActual) {
                SeccionTienda.PANEL -> VistaPanel(estado, datos, compacto)
                SeccionTienda.PRODUCTOS -> VistaProductos(estado, datos, compacto)
                SeccionTienda.INVENTARIO -> VistaInventario(datos, compacto)
                SeccionTienda.VENTAS -> VistaVentas(estado, datos, compacto)
                SeccionTienda.PROVEEDORES -> VistaProveedores(estado, datos, compacto)
                SeccionTienda.USUARIOS -> VistaUsuarios(estado, datos, compacto)
                SeccionTienda.REPORTES -> VistaReportes(datos, compacto)
            }
        }
    }
}

@Composable
private fun VistaPanel(
    estado: EstadoAplicacionTienda,
    datos: EstadoVisualTienda,
    compacto: Boolean,
) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        LazyRow(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
            items(datos.resumenes) { resumen ->
                TarjetaIndicador(
                    titulo = resumen.titulo,
                    valor = resumen.valor,
                    detalle = resumen.detalle,
                    tendencia = resumen.tendencia,
                    icono = iconoResumen(resumen.titulo),
                )
            }
        }

        if (compacto) {
            TarjetaAccionesRapidas(estado, datos)
            TarjetaAlertas(datos)
            TarjetaVentasRecientes(datos)
            TarjetaProveedoresClave(datos)
        } else {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Box(modifier = Modifier.weight(1.2f)) { TarjetaAccionesRapidas(estado, datos) }
                Box(modifier = Modifier.weight(0.9f)) { TarjetaAlertas(datos) }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Box(modifier = Modifier.weight(1f)) { TarjetaVentasRecientes(datos) }
                Box(modifier = Modifier.weight(1f)) { TarjetaProveedoresClave(datos) }
            }
        }
    }
}

@Composable
private fun TarjetaAccionesRapidas(estado: EstadoAplicacionTienda, datos: EstadoVisualTienda) {
    TarjetaBase {
        TituloSeccion("Acciones rapidas", "Atajos para llegar mas rapido a los registros del sistema.")
        Spacer(modifier = Modifier.height(18.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(14.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            datos.accionesRapidas.forEach { accion ->
                Surface(
                    modifier = Modifier.widthIn(min = 220.dp, max = 260.dp).clickable {
                        when {
                            accion.titulo.contains("venta", true) -> estado.cambiarSeccion(SeccionTienda.VENTAS)
                            accion.titulo.contains("producto", true) -> estado.cambiarSeccion(SeccionTienda.PRODUCTOS)
                            accion.titulo.contains("proveedor", true) -> estado.cambiarSeccion(SeccionTienda.PROVEEDORES)
                            accion.titulo.contains("usuario", true) -> estado.cambiarSeccion(SeccionTienda.USUARIOS)
                        }
                    },
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        CajaIconoFormulario(iconoAccion(accion.titulo))
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(accion.titulo, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(accion.descripcion, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
private fun VistaProductos(
    estado: EstadoAplicacionTienda,
    datos: EstadoVisualTienda,
    compacto: Boolean,
) {
    VistaConFormulario(
        compacto = compacto,
        formulario = {
            FormularioProductoCard(
                formulario = estado.formularioProducto,
                alActualizar = estado::actualizarFormularioProducto,
                alRegistrar = estado::registrarProducto,
            )
        },
        listado = {
            ListaProductosCard(productos = datos.productos)
        },
    )
}

@Composable
private fun VistaVentas(
    estado: EstadoAplicacionTienda,
    datos: EstadoVisualTienda,
    compacto: Boolean,
) {
    VistaConFormulario(
        compacto = compacto,
        formulario = {
            FormularioVentaCard(
                formulario = estado.formularioVenta,
                alActualizar = estado::actualizarFormularioVenta,
                alRegistrar = estado::registrarVenta,
            )
        },
        listado = {
            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                ListaVentasCard(ventas = datos.ventasRecientes)
                TarjetaCajaActual()
            }
        },
    )
}

@Composable
private fun VistaProveedores(
    estado: EstadoAplicacionTienda,
    datos: EstadoVisualTienda,
    compacto: Boolean,
) {
    VistaConFormulario(
        compacto = compacto,
        formulario = {
            FormularioProveedorCard(
                formulario = estado.formularioProveedor,
                alActualizar = estado::actualizarFormularioProveedor,
                alRegistrar = estado::registrarProveedor,
            )
        },
        listado = {
            ListaProveedoresCard(proveedores = datos.proveedores)
        },
    )
}

@Composable
private fun VistaUsuarios(
    estado: EstadoAplicacionTienda,
    datos: EstadoVisualTienda,
    compacto: Boolean,
) {
    VistaConFormulario(
        compacto = compacto,
        formulario = {
            FormularioUsuarioCard(
                formulario = estado.formularioUsuario,
                alActualizar = estado::actualizarFormularioUsuario,
                alRegistrar = estado::registrarUsuario,
            )
        },
        listado = {
            ListaUsuariosCard(usuarios = datos.usuarios)
        },
    )
}

@Composable
private fun VistaInventario(datos: EstadoVisualTienda, compacto: Boolean) {
    if (compacto) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            TarjetaInventarioStock(datos.productos)
            TarjetaAlertas(datos)
        }
    } else {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(modifier = Modifier.weight(1f)) { TarjetaInventarioStock(datos.productos) }
            Box(modifier = Modifier.weight(1f)) { TarjetaAlertas(datos) }
        }
    }
}

@Composable
private fun VistaReportes(datos: EstadoVisualTienda, compacto: Boolean) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        TarjetaBase {
            TituloSeccion("Reportes preparados para crecer", "Base lista para indicadores reales, cortes de caja y analitica comercial.")
            Spacer(modifier = Modifier.height(18.dp))
            Text(
                text = "En la siguiente etapa aqui podremos mostrar reportes por fecha, top de productos, compras a proveedores, utilidad por categoria, usuarios mas activos y movimientos de inventario.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        if (compacto) {
            TarjetaIndicadoresDisponibles(datos)
            TarjetaIdeasSistema()
        } else {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Box(modifier = Modifier.weight(1f)) { TarjetaIndicadoresDisponibles(datos) }
                Box(modifier = Modifier.weight(1f)) { TarjetaIdeasSistema() }
            }
        }
    }
}

@Composable
private fun FormularioProductoCard(
    formulario: FormularioProducto,
    alActualizar: ((FormularioProducto) -> FormularioProducto) -> Unit,
    alRegistrar: () -> Unit,
) {
    TarjetaBase {
        TituloSeccion("Nuevo producto", "Registra un producto con campos claros y ordenados.")
        Spacer(modifier = Modifier.height(18.dp))
        CampoTexto("Codigo", formulario.codigo, { alActualizar { actual -> actual.copy(codigo = it) } }, placeholder = "PR-120")
        Spacer(modifier = Modifier.height(12.dp))
        CampoTexto("Nombre", formulario.nombre, { alActualizar { actual -> actual.copy(nombre = it) } }, placeholder = "Arroz premium 1kg")
        Spacer(modifier = Modifier.height(12.dp))
        CampoTexto("Categoria", formulario.categoria, { alActualizar { actual -> actual.copy(categoria = it) } }, placeholder = "Abarrotes")
        Spacer(modifier = Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            Box(modifier = Modifier.weight(1f)) {
                CampoTexto("Precio", formulario.precio, { alActualizar { actual -> actual.copy(precio = it) } }, placeholder = "S/ 12.50")
            }
            Box(modifier = Modifier.weight(1f)) {
                CampoTexto("Stock inicial", formulario.stock, { alActualizar { actual -> actual.copy(stock = it) } }, placeholder = "25")
            }
        }
        Spacer(modifier = Modifier.height(18.dp))
        BotonRegistrar("Guardar producto", Icons.Rounded.LocalMall, alRegistrar)
    }
}

@Composable
private fun FormularioVentaCard(
    formulario: FormularioVenta,
    alActualizar: ((FormularioVenta) -> FormularioVenta) -> Unit,
    alRegistrar: () -> Unit,
) {
    TarjetaBase {
        TituloSeccion("Nueva venta", "Simula un comprobante con cliente, monto, pago y estado.")
        Spacer(modifier = Modifier.height(18.dp))
        CampoTexto("Numero de boleta", formulario.numeroBoleta, { alActualizar { actual -> actual.copy(numeroBoleta = it) } }, placeholder = "B001-2500")
        Spacer(modifier = Modifier.height(12.dp))
        CampoTexto("Cliente", formulario.cliente, { alActualizar { actual -> actual.copy(cliente = it) } }, placeholder = "Cliente mostrador")
        Spacer(modifier = Modifier.height(12.dp))
        CampoTexto("Monto", formulario.monto, { alActualizar { actual -> actual.copy(monto = it) } }, placeholder = "S/ 85.00")
        Spacer(modifier = Modifier.height(16.dp))
        SelectorOpciones(
            titulo = "Metodo de pago",
            opciones = listOf("Efectivo", "Yape", "Tarjeta", "Transferencia"),
            seleccion = formulario.metodoPago,
            alSeleccionar = { opcion -> alActualizar { actual -> actual.copy(metodoPago = opcion) } },
        )
        Spacer(modifier = Modifier.height(16.dp))
        SelectorOpciones(
            titulo = "Estado",
            opciones = listOf("Pagado", "Pendiente entrega", "Preparando pedido"),
            seleccion = formulario.estado,
            alSeleccionar = { opcion -> alActualizar { actual -> actual.copy(estado = opcion) } },
        )
        Spacer(modifier = Modifier.height(18.dp))
        BotonRegistrar("Registrar venta", Icons.Rounded.PointOfSale, alRegistrar)
    }
}

@Composable
private fun FormularioProveedorCard(
    formulario: FormularioProveedor,
    alActualizar: ((FormularioProveedor) -> FormularioProveedor) -> Unit,
    alRegistrar: () -> Unit,
) {
    TarjetaBase {
        TituloSeccion("Nuevo proveedor", "Guarda el contacto comercial y su estado operativo.")
        Spacer(modifier = Modifier.height(18.dp))
        CampoTexto("Nombre comercial", formulario.nombre, { alActualizar { actual -> actual.copy(nombre = it) } }, placeholder = "Distribuciones Centro")
        Spacer(modifier = Modifier.height(12.dp))
        CampoTexto("Contacto", formulario.contacto, { alActualizar { actual -> actual.copy(contacto = it) } }, placeholder = "Andrea Lopez")
        Spacer(modifier = Modifier.height(12.dp))
        CampoTexto("Telefono", formulario.telefono, { alActualizar { actual -> actual.copy(telefono = it) } }, placeholder = "999888777")
        Spacer(modifier = Modifier.height(12.dp))
        CampoTexto("Rubro", formulario.rubro, { alActualizar { actual -> actual.copy(rubro = it) } }, placeholder = "Limpieza")
        Spacer(modifier = Modifier.height(16.dp))
        SelectorOpciones(
            titulo = "Estado del proveedor",
            opciones = listOf("Activo", "Entrega manana", "Revisar precios"),
            seleccion = formulario.estado,
            alSeleccionar = { opcion -> alActualizar { actual -> actual.copy(estado = opcion) } },
        )
        Spacer(modifier = Modifier.height(18.dp))
        BotonRegistrar("Agregar proveedor", Icons.Rounded.AddBusiness, alRegistrar)
    }
}

@Composable
private fun FormularioUsuarioCard(
    formulario: FormularioUsuario,
    alActualizar: ((FormularioUsuario) -> FormularioUsuario) -> Unit,
    alRegistrar: () -> Unit,
) {
    TarjetaBase {
        TituloSeccion("Nuevo usuario del sistema", "Crea accesos para caja, almacen o administracion.")
        Spacer(modifier = Modifier.height(18.dp))
        CampoTexto("Nombre completo", formulario.nombre, { alActualizar { actual -> actual.copy(nombre = it) } }, placeholder = "Mariana Cruz")
        Spacer(modifier = Modifier.height(12.dp))
        CampoTexto("Usuario", formulario.usuario, { alActualizar { actual -> actual.copy(usuario = it) } }, placeholder = "mcaja02")
        Spacer(modifier = Modifier.height(16.dp))
        SelectorOpciones(
            titulo = "Rol",
            opciones = listOf("Administrador", "Cajera", "Almacenero"),
            seleccion = formulario.rol,
            alSeleccionar = { opcion -> alActualizar { actual -> actual.copy(rol = opcion) } },
        )
        Spacer(modifier = Modifier.height(16.dp))
        SelectorOpciones(
            titulo = "Estado",
            opciones = listOf("Activo", "Turno tarde", "Suspendido"),
            seleccion = formulario.estado,
            alSeleccionar = { opcion -> alActualizar { actual -> actual.copy(estado = opcion) } },
        )
        Spacer(modifier = Modifier.height(18.dp))
        BotonRegistrar("Crear usuario", Icons.Rounded.AdminPanelSettings, alRegistrar)
    }
}

@Composable
private fun ListaProductosCard(productos: List<Producto>) {
    TarjetaBase {
        TituloSeccion("Catalogo de productos", "Listado vivo de productos registrados en esta sesion.")
        Spacer(modifier = Modifier.height(18.dp))
        EncabezadoTabla("Codigo", "Producto", "Categoria", "Precio", "Estado")
        Spacer(modifier = Modifier.height(8.dp))
        productos.forEachIndexed { indice, producto ->
            FilaTablaProducto(producto.codigo, producto.nombre, producto.categoria, producto.precio, producto.estado)
            if (indice != productos.lastIndex) {
                HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp))
            }
        }
    }
}

@Composable
private fun ListaVentasCard(ventas: List<VentaReciente>) {
    TarjetaBase {
        TituloSeccion("Ventas recientes", "Comprobantes simulados con informacion comercial visible.")
        Spacer(modifier = Modifier.height(16.dp))
        ventas.forEachIndexed { indice, venta ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(venta.numeroBoleta, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("${venta.cliente} | ${venta.metodoPago}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Text(venta.monto, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(6.dp))
                    EtiquetaEstado(venta.estado, colorEstadoSegunTexto(venta.estado))
                }
            }
            if (indice != ventas.lastIndex) {
                HorizontalDivider(modifier = Modifier.padding(vertical = 14.dp))
            }
        }
    }
}

@Composable
private fun ListaProveedoresCard(proveedores: List<Proveedor>) {
    TarjetaBase {
        TituloSeccion("Proveedores registrados", "Directorio operativo con contacto, rubro y telefono.")
        Spacer(modifier = Modifier.height(16.dp))
        proveedores.forEachIndexed { indice, proveedor ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(proveedor.nombre, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("${proveedor.contacto} | ${proveedor.rubro}", style = MaterialTheme.typography.bodyMedium)
                    if (proveedor.telefono.isNotBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text("Tel: ${proveedor.telefono}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
                EtiquetaEstado(proveedor.estado, colorEstadoSegunTexto(proveedor.estado))
            }
            if (indice != proveedores.lastIndex) {
                HorizontalDivider(modifier = Modifier.padding(vertical = 14.dp))
            }
        }
    }
}

@Composable
private fun ListaUsuariosCard(usuarios: List<UsuarioSistema>) {
    TarjetaBase {
        TituloSeccion("Usuarios del sistema", "Control visual de accesos, roles y disponibilidad.")
        Spacer(modifier = Modifier.height(16.dp))
        usuarios.forEachIndexed { indice, usuario ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(usuario.nombre, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("@${usuario.usuario} | ${usuario.rol}", style = MaterialTheme.typography.bodyMedium)
                }
                EtiquetaEstado(usuario.estado, colorEstadoSegunTexto(usuario.estado))
            }
            if (indice != usuarios.lastIndex) {
                HorizontalDivider(modifier = Modifier.padding(vertical = 14.dp))
            }
        }
    }
}

@Composable
private fun TarjetaInventarioStock(productos: List<Producto>) {
    TarjetaBase {
        TituloSeccion("Control de stock", "Bloque listo para seguir creciendo con entradas y salidas.")
        Spacer(modifier = Modifier.height(18.dp))
        productos.forEachIndexed { indice, producto ->
            FilaDetalle(producto.nombre, "${producto.stock} unidades")
            if (indice != productos.lastIndex) {
                HorizontalDivider()
            }
        }
    }
}

@Composable
private fun TarjetaAlertas(datos: EstadoVisualTienda) {
    TarjetaBase {
        TituloSeccion("Alertas de inventario", "Productos que merecen atencion antes de afectar las ventas.")
        Spacer(modifier = Modifier.height(12.dp))
        datos.alertasInventario.forEachIndexed { indice, alerta ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.Top) {
                CajaIconoFormulario(Icons.Rounded.NotificationsActive, tamano = 38.dp, iconoTamano = 18.dp)
                Column(modifier = Modifier.weight(1f)) {
                    Text(alerta.producto, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Text("${alerta.unidadesDisponibles} unidades disponibles", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(alerta.sugerencia, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            if (indice != datos.alertasInventario.lastIndex) {
                HorizontalDivider(modifier = Modifier.padding(vertical = 14.dp))
            }
        }
    }
}

@Composable
private fun TarjetaVentasRecientes(datos: EstadoVisualTienda) {
    ListaVentasCard(datos.ventasRecientes.take(5))
}

@Composable
private fun TarjetaProveedoresClave(datos: EstadoVisualTienda) {
    ListaProveedoresCard(datos.proveedores.take(4))
}

@Composable
private fun TarjetaCajaActual() {
    TarjetaBase {
        TituloSeccion("Caja actual", "Datos referenciales de la sesion visual actual.")
        Spacer(modifier = Modifier.height(18.dp))
        FilaDetalle("Turno", "Manana")
        HorizontalDivider()
        FilaDetalle("Ventas al contado", "S/ 3,940")
        HorizontalDivider()
        FilaDetalle("Ventas por entregar", "S/ 920")
        HorizontalDivider()
        FilaDetalle("Ticket promedio", "S/ 82.10")
    }
}

@Composable
private fun TarjetaIndicadoresDisponibles(datos: EstadoVisualTienda) {
    TarjetaBase {
        Text("Indicadores disponibles", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        datos.resumenes.forEachIndexed { indice, resumen ->
            FilaDetalle(resumen.titulo, resumen.valor)
            if (indice != datos.resumenes.lastIndex) {
                HorizontalDivider()
            }
        }
    }
}

@Composable
private fun TarjetaIdeasSistema() {
    TarjetaBase {
        Text("Lo siguiente que necesita el sistema", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))
        listOf(
            "Compras y ordenes a proveedores",
            "Movimientos de inventario por fecha",
            "Permisos por usuario y auditoria",
            "Cierre de caja e indicadores por turno",
        ).forEachIndexed { indice, idea ->
            Text(idea, style = MaterialTheme.typography.bodyLarge)
            if (indice != 3) {
                HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
            }
        }
    }
}

@Composable
private fun VistaConFormulario(
    compacto: Boolean,
    formulario: @Composable () -> Unit,
    listado: @Composable () -> Unit,
) {
    if (compacto) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            formulario()
            listado()
        }
    } else {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Box(modifier = Modifier.weight(0.92f)) { formulario() }
            Box(modifier = Modifier.weight(1.08f)) { listado() }
        }
    }
}

@Composable
private fun CampoTexto(
    etiqueta: String,
    valor: String,
    alCambiar: (String) -> Unit,
    placeholder: String,
) {
    OutlinedTextField(
        value = valor,
        onValueChange = alCambiar,
        modifier = Modifier.fillMaxWidth(),
        label = { Text(etiqueta) },
        placeholder = { Text(placeholder) },
        shape = RoundedCornerShape(18.dp),
        singleLine = true,
    )
}

@Composable
private fun SelectorOpciones(
    titulo: String,
    opciones: List<String>,
    seleccion: String,
    alSeleccionar: (String) -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text(titulo, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            opciones.forEach { opcion ->
                val activa = opcion == seleccion
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = if (activa) ColoresTienda.AcentoPrincipal else MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.clickable { alSeleccionar(opcion) },
                ) {
                    Text(
                        text = opcion,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                        color = if (activa) Color.White else MaterialTheme.colorScheme.onSurface,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
        }
    }
}

@Composable
private fun BotonRegistrar(texto: String, icono: ImageVector, alRegistrar: () -> Unit) {
    Button(
        onClick = alRegistrar,
        modifier = Modifier.fillMaxWidth().height(54.dp),
        shape = RoundedCornerShape(18.dp),
        colors = ButtonDefaults.buttonColors(containerColor = ColoresTienda.AcentoSecundario, contentColor = Color.White),
    ) {
        Icon(icono, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(10.dp))
        Text(texto, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun BannerEstado(mensaje: String) {
    Surface(shape = RoundedCornerShape(24.dp), color = MaterialTheme.colorScheme.surface) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 18.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            CajaIconoFormulario(Icons.Rounded.Assessment, tamano = 40.dp, iconoTamano = 18.dp)
            Column {
                Text("Estado del sistema", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(mensaje, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
            }
        }
    }
}

@Composable
private fun CabeceraCompacta(datos: EstadoVisualTienda) {
    Surface(shape = RoundedCornerShape(30.dp), color = ColoresTienda.FondoCabecera) {
        Column(modifier = Modifier.padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                CajaIconoHero(Icons.Rounded.Storefront)
                Column {
                    Text(datos.nombreNegocio, style = MaterialTheme.typography.titleLarge, color = Color.White, fontWeight = FontWeight.Bold)
                    Text("Panel inteligente de operacion diaria", style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.74f))
                }
            }
            EtiquetaEstado("Vista adaptable activada", Color.White.copy(alpha = 0.16f), Color.White)
        }
    }
}

@Composable
private fun NavegacionCompacta(
    seccionActual: SeccionTienda,
    alCambiarSeccion: (SeccionTienda) -> Unit,
) {
    Surface(shape = RoundedCornerShape(28.dp), color = MaterialTheme.colorScheme.surface) {
        Row(
            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()).padding(horizontal = 14.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            SeccionTienda.entries.forEach { seccion ->
                val seleccionada = seccion == seccionActual
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = if (seleccionada) ColoresTienda.AcentoPrincipal else MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.clickable { alCambiarSeccion(seccion) },
                ) {
                    Row(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(iconoSeccion(seccion), contentDescription = null, tint = if (seleccionada) Color.White else MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                        Text(seccion.titulo, color = if (seleccionada) Color.White else MaterialTheme.colorScheme.onSurface, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }
    }
}

@Composable
private fun ItemMenuLateral(
    seccion: SeccionTienda,
    seleccionada: Boolean,
    alSeleccionar: () -> Unit,
) {
    val fondo = if (seleccionada) Color.White else Color.White.copy(alpha = 0.06f)
    val colorTexto = if (seleccionada) ColoresTienda.AcentoPrincipal else Color.White
    val colorDetalle = if (seleccionada) ColoresTienda.AcentoPrincipal.copy(alpha = 0.72f) else Color.White.copy(alpha = 0.70f)
    Surface(shape = RoundedCornerShape(24.dp), color = fondo, modifier = Modifier.fillMaxWidth().clickable(onClick = alSeleccionar)) {
        Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier.size(42.dp).background(if (seleccionada) ColoresTienda.FondoGradienteInferior else Color.White.copy(alpha = 0.10f), CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(iconoSeccion(seccion), contentDescription = null, tint = if (seleccionada) ColoresTienda.AcentoPrincipal else Color.White, modifier = Modifier.size(20.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(seccion.titulo, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = colorTexto)
                Text(seccion.descripcion, style = MaterialTheme.typography.bodySmall, color = colorDetalle)
            }
        }
    }
}

@Composable
private fun CabeceraPrincipal(seccionActual: SeccionTienda) {
    Surface(shape = RoundedCornerShape(32.dp), color = ColoresTienda.FondoCabecera) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 28.dp, vertical = 26.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(modifier = Modifier.weight(1f), horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.Top) {
                CajaIconoHero(iconoSeccion(seccionActual), tamano = 58.dp, iconoTamano = 28.dp)
                Column {
                    Text("Vista activa: ${seccionActual.titulo}", style = MaterialTheme.typography.labelLarge, color = Color.White.copy(alpha = 0.74f))
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Panel moderno para administrar tu tienda", style = MaterialTheme.typography.headlineMedium, color = Color.White, fontWeight = FontWeight.ExtraBold)
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Ahora con formularios simulados, modulos de usuarios y mejor base para seguir creciendo.", style = MaterialTheme.typography.bodyLarge, color = Color.White.copy(alpha = 0.76f))
                }
            }
            Spacer(modifier = Modifier.width(20.dp))
            Column(horizontalAlignment = Alignment.End) {
                EtiquetaEstado("Sistema de practica", Color.White.copy(alpha = 0.18f), Color.White)
                Spacer(modifier = Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(onClick = {}, colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)) {
                        Icon(Icons.Rounded.Assessment, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Exportar")
                    }
                    Button(
                        onClick = {},
                        colors = ButtonDefaults.buttonColors(containerColor = ColoresTienda.AcentoSecundario, contentColor = Color.White),
                    ) {
                        Icon(Icons.Rounded.PointOfSale, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Operar")
                    }
                }
            }
        }
    }
}

@Composable
private fun TarjetaIndicador(
    titulo: String,
    valor: String,
    detalle: String,
    tendencia: String,
    icono: ImageVector,
) {
    TarjetaBase(modifier = Modifier.width(278.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
            Column(modifier = Modifier.weight(1f)) {
                Text(titulo, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(modifier = Modifier.height(14.dp))
                Text(valor, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(detalle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            CajaIconoFormulario(icono, tamano = 44.dp, iconoTamano = 20.dp)
        }
        Spacer(modifier = Modifier.height(16.dp))
        EtiquetaEstado(tendencia, ColoresTienda.FondoBloqueResaltado, MaterialTheme.colorScheme.primary)
    }
}

@Composable
private fun TarjetaInfo(texto: String, icono: ImageVector) {
    Surface(shape = RoundedCornerShape(20.dp), color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(icono, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
            Text(texto, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun ChipHero(texto: String, icono: ImageVector) {
    Surface(shape = RoundedCornerShape(999.dp), color = Color.White.copy(alpha = 0.12f)) {
        Row(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icono, contentDescription = null, tint = Color.White, modifier = Modifier.size(18.dp))
            Text(texto, color = Color.White, style = MaterialTheme.typography.labelLarge)
        }
    }
}

@Composable
private fun ItemHero(texto: String, icono: ImageVector) {
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
        CajaIconoHero(icono, tamano = 34.dp, iconoTamano = 18.dp)
        Text(texto, style = MaterialTheme.typography.bodyMedium, color = Color.White.copy(alpha = 0.86f))
    }
}

@Composable
private fun CajaIconoHero(icono: ImageVector, tamano: androidx.compose.ui.unit.Dp = 56.dp, iconoTamano: androidx.compose.ui.unit.Dp = 28.dp) {
    Box(
        modifier = Modifier.size(tamano).background(Color.White.copy(alpha = 0.14f), CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icono, contentDescription = null, tint = Color.White, modifier = Modifier.size(iconoTamano))
    }
}

@Composable
private fun CajaIconoFormulario(icono: ImageVector, tamano: androidx.compose.ui.unit.Dp = 48.dp, iconoTamano: androidx.compose.ui.unit.Dp = 20.dp) {
    Box(
        modifier = Modifier.size(tamano).background(MaterialTheme.colorScheme.primary.copy(alpha = 0.10f), RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.Center,
    ) {
        Icon(icono, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(iconoTamano))
    }
}

@Composable
private fun EncabezadoTabla(
    codigo: String,
    producto: String,
    categoria: String,
    precio: String,
    estado: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(18.dp)).padding(horizontal = 18.dp, vertical = 12.dp),
    ) {
        Text(codigo, modifier = Modifier.weight(0.9f), fontWeight = FontWeight.Bold)
        Text(producto, modifier = Modifier.weight(2f), fontWeight = FontWeight.Bold)
        Text(categoria, modifier = Modifier.weight(1.4f), fontWeight = FontWeight.Bold)
        Text(precio, modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
        Text(estado, modifier = Modifier.weight(1.1f), fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun FilaTablaProducto(
    codigo: String,
    nombre: String,
    categoria: String,
    precio: String,
    estado: String,
) {
    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(codigo, modifier = Modifier.weight(0.9f), style = MaterialTheme.typography.bodyMedium)
        Text(nombre, modifier = Modifier.weight(2f), style = MaterialTheme.typography.bodyMedium)
        Text(categoria, modifier = Modifier.weight(1.4f), style = MaterialTheme.typography.bodyMedium)
        Text(precio, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
        Box(modifier = Modifier.weight(1.1f)) {
            EtiquetaEstado(estado, colorEstadoSegunTexto(estado))
        }
    }
}

private fun iconoSeccion(seccion: SeccionTienda): ImageVector {
    return when (seccion) {
        SeccionTienda.PANEL -> Icons.Rounded.Widgets
        SeccionTienda.PRODUCTOS -> Icons.Rounded.LocalMall
        SeccionTienda.INVENTARIO -> Icons.Rounded.Inventory2
        SeccionTienda.VENTAS -> Icons.Rounded.PointOfSale
        SeccionTienda.PROVEEDORES -> Icons.Rounded.AddBusiness
        SeccionTienda.USUARIOS -> Icons.Rounded.AdminPanelSettings
        SeccionTienda.REPORTES -> Icons.Rounded.BarChart
    }
}

private fun iconoResumen(titulo: String): ImageVector {
    return when {
        titulo.contains("venta", true) -> Icons.Rounded.Payments
        titulo.contains("producto", true) -> Icons.Rounded.LocalMall
        titulo.contains("stock", true) -> Icons.Rounded.NotificationsActive
        else -> Icons.Rounded.Assessment
    }
}

private fun iconoAccion(titulo: String): ImageVector {
    return when {
        titulo.contains("venta", true) -> Icons.Rounded.PointOfSale
        titulo.contains("producto", true) -> Icons.Rounded.Sell
        titulo.contains("proveedor", true) -> Icons.Rounded.AddBusiness
        titulo.contains("usuario", true) -> Icons.Rounded.AdminPanelSettings
        else -> Icons.Rounded.CreditCard
    }
}
