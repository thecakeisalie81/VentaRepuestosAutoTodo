package com.Autotodo.E_commerce.mapper;

import com.Autotodo.E_commerce.dto.carrito.CarritoDetalleRespuestaDTO;
import com.Autotodo.E_commerce.dto.carrito.CarritoRespuestaDTO;
import com.Autotodo.E_commerce.dto.categoria.CategoriaRespuestaDTO;
import com.Autotodo.E_commerce.dto.cliente.ClienteRespuestaDTO;
import com.Autotodo.E_commerce.dto.compra.CompraDetalleRespuestaDTO;
import com.Autotodo.E_commerce.dto.compra.CompraRespuestaDTO;
import com.Autotodo.E_commerce.dto.marca.MarcaRespuestaDTO;
import com.Autotodo.E_commerce.dto.medotoPago.MetodoPagoRespuestaDTO;
import com.Autotodo.E_commerce.dto.movimiento.MovimientoRespuestaDTO;
import com.Autotodo.E_commerce.dto.producto.ProductoRespuestaDTO;
import com.Autotodo.E_commerce.dto.proveedor.ProveedorRespuestaDTO;
import com.Autotodo.E_commerce.dto.usuario.UsuarioRespuestaDTO;
import com.Autotodo.E_commerce.dto.vehiculo.VehiculoRespuestaDTO;
import com.Autotodo.E_commerce.dto.vehiculo.VehiculoResumenDTO;
import com.Autotodo.E_commerce.dto.venta.VentaDetalleRespuestaDTO;
import com.Autotodo.E_commerce.dto.venta.VentaRespuestaDTO;
import com.Autotodo.E_commerce.model.carrito.Carrito;
import com.Autotodo.E_commerce.model.carrito.CarritoDetalle;
import com.Autotodo.E_commerce.model.compra.Compra;
import com.Autotodo.E_commerce.model.compra.DetalleCompra;
import com.Autotodo.E_commerce.model.metodoPago.MetodoPago;
import com.Autotodo.E_commerce.model.movimiento.MovimientoInventario;
import com.Autotodo.E_commerce.model.producto.*;
import com.Autotodo.E_commerce.model.usuarios.Cliente;
import com.Autotodo.E_commerce.model.usuarios.Usuario;
import com.Autotodo.E_commerce.model.venta.DetalleVenta;
import com.Autotodo.E_commerce.model.venta.Venta;

import java.util.List;

public class Mapper {

    public static CarritoRespuestaDTO toDTO(Carrito carrito) {
        if (carrito == null) {
            return null;
        }

        List<CarritoDetalleRespuestaDTO> listaDetalles = carrito.getListaCarrito().stream()
                .map(Mapper::toDTO).toList();

        return CarritoRespuestaDTO.builder()
                .id(carrito.getIdCarrito())
                .listaDetalles(listaDetalles)
                .build();
    }

    public static CarritoDetalleRespuestaDTO toDTO(CarritoDetalle detalle) {
        if (detalle == null) {
            return null;
        }
        return CarritoDetalleRespuestaDTO.builder()
                .id(detalle.getIdCarritoDetalle())
                .cantidad(detalle.getCantidad())
                .subtotal(detalle.calcularSubtotal())
                .producto(toDTO(detalle.getProducto()))
                .build();
    }

    public static CategoriaRespuestaDTO toDTO(Categoria categoria) {
        if (categoria == null) {
            return null;
        }
        return CategoriaRespuestaDTO.builder()
                .id(categoria.getIdCategoria())
                .nombre(categoria.getNombre())
                .descripcion(categoria.getDescripcion())
                .build();
    }

    public static ClienteRespuestaDTO toDTO(Cliente cliente) {
        if (cliente == null) {
            return null;
        }
        return ClienteRespuestaDTO.builder()
                .id(cliente.getId())
                .nombre(cliente.getNombre())
                .cedula(cliente.getCedula())
                .telefono(cliente.getTelefono())
                .correoElectronico(cliente.getCorreoElectronico())
                .direccion(cliente.getDireccion())
                .build();
    }

    public static CompraRespuestaDTO toDTO(Compra compra) {
        if (compra == null) {
            return null;
        }

        List<CompraDetalleRespuestaDTO> listaDetalles = compra.getListaDetallesCompra().stream()
                .map(Mapper::toDTO).toList();

        return CompraRespuestaDTO.builder()
                .id(compra.getIdCompra())
                .fecha(compra.getFecha())
                .total(compra.getTotal())
                .proveedor(toDTO(compra.getProveedor()))
                .build();
    }

    public static CompraDetalleRespuestaDTO toDTO(DetalleCompra detalleCompra) {
        if (detalleCompra == null) {
            return null;
        }
        return CompraDetalleRespuestaDTO.builder()
                .idDetalleCompra(detalleCompra.getIdDetalleCompra())
                .cantidad(detalleCompra.getCantidad())
                .precioUnitario(detalleCompra.getPrecioUnitario())
                .total(detalleCompra.calcularSubtotal())
                .producto(toDTO(detalleCompra.getProducto()))
                .build();
    }

    public static MarcaRespuestaDTO toDTO(Marca marca) {
        if (marca == null) {
            return null;
        }
        return MarcaRespuestaDTO.builder()
                .id(marca.getIdMarca())
                .nombre(marca.getNombre())
                .build();
    }

    public static MetodoPagoRespuestaDTO toDTO(MetodoPago metodoPago) {
        if (metodoPago == null) {
            return null;
        }
        return MetodoPagoRespuestaDTO.builder()
                .id(metodoPago.getId())
                .metodoPago(metodoPago.getMetodoDePago())
                .descripcion(metodoPago.getDescripcion())
                .evidencia(metodoPago.getEvidencia())
                .build();
    }

    public static MovimientoRespuestaDTO toDTO(MovimientoInventario movimiento) {
        if (movimiento == null) {
            return null;
        }
        return MovimientoRespuestaDTO.builder()
                .id(movimiento.getIdMovimiento())
                .tipoMovimiento(movimiento.getTipoMovimiento())
                .descripcion(movimiento.getDescripcion())
                .fecha(movimiento.getFecha())
                .build();
    }

    public static ProductoRespuestaDTO toDTO(Producto producto) {
        if (producto == null){
            return null;
        }

        List<VehiculoResumenDTO> listaVehiculos = producto.getVehiculosCompatibles().stream()
                .map(Mapper::toResumenDTO).toList();

        return ProductoRespuestaDTO.builder()
                .id(producto.getIdProducto())
                .codigo(producto.getCodigo())
                .nombre(producto.getNombre())
                .descripcion(producto.getDescripcion())
                .precio(producto.getPrecio())
                .stock(producto.getStock())
                .stockMinimo(producto.getStockMinimo())
                .categoria(producto.getCategoria().getNombre())
                .marca(producto.getMarca().getNombre())
                .vehiculos(listaVehiculos)
                .build();
    }

    public static ProveedorRespuestaDTO toDTO(Proveedor proveedor) {
        if (proveedor == null) {
            return null;
        }
        return ProveedorRespuestaDTO.builder()
                .idProveedor(proveedor.getIdProveedor())
                .nombre(proveedor.getNombre())
                .cedula(proveedor.getCedula())
                .telefono(proveedor.getTelefono())
                .correoElectronico(proveedor.getCorreoElectronico())
                .build();
    }

    public static UsuarioRespuestaDTO toDTO(Usuario usuario) {
        if (usuario == null) {
            return null;
        }
        return UsuarioRespuestaDTO.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .correoElectronico(usuario.getCorreoElectronico())
                .cedula(usuario.getCedula())
                .telefono(usuario.getTelefono())
                .direccion(usuario.getDireccion())
                .tipoEmpleado(usuario.getTipoEmpleado())
                .build();
    }

    public static VehiculoRespuestaDTO toDTO(Vehiculo vehiculo) {
        if (vehiculo == null) {
            return null;
        }

        List<ProductoRespuestaDTO> listaRepuestos = vehiculo.getRepuestosCompatibles().stream()
                .map(Mapper::toDTO).toList();

        return VehiculoRespuestaDTO.builder()
                .idVehiculo(vehiculo.getIdVehiculo())
                .nombreVehiculo(vehiculo.getNombreVehiculo())
                .anio(vehiculo.getAnio())
                .repuestosCompatibles(listaRepuestos)
                .build();
    }

    public static VehiculoResumenDTO toResumenDTO(Vehiculo vehiculo) {
        if (vehiculo == null) {
            return null;
        }

        return VehiculoResumenDTO.builder()
                .idVehiculo(vehiculo.getIdVehiculo())
                .nombreVehiculo(vehiculo.getNombreVehiculo())
                .anio(vehiculo.getAnio())
                .build();
    }

    public static VentaRespuestaDTO toDTO(Venta venta) {
        if (venta == null) {
            return null;
        }

        List<VentaDetalleRespuestaDTO> listaDetalles = venta.getListaDetalles().stream()
                .map(Mapper::toDTO).toList();

        return VentaRespuestaDTO.builder()
                .id(venta.getIdVenta())
                .fecha(venta.getFecha())
                .total(venta.calcularTotal())
                .metodoPago(toDTO(venta.getMetodoPago()))
                .usuario(toDTO(venta.getUsuario()))
                .cliente(toDTO(venta.getCliente()))
                .listaDetalles(listaDetalles)
                .build();
    }

    public static VentaDetalleRespuestaDTO toDTO(DetalleVenta detalle) {
        if (detalle == null) {
            return null;
        }
        return VentaDetalleRespuestaDTO.builder()
                .id(detalle.getIdDetalleVenta())
                .cantidad(detalle.getCantidad())
                .precioUnitario(detalle.getPrecioUnitario())
                .subtotal(detalle.getSubtotal())
                .producto(toDTO(detalle.getProducto()))
                .build();
    }
}
