package com.Autotodo.E_commerce.service.productoService;

import com.Autotodo.E_commerce.dto.producto.ProductoActualizacionDTO;
import com.Autotodo.E_commerce.dto.producto.ProductoRegistroDTO;
import com.Autotodo.E_commerce.dto.producto.ProductoRespuestaDTO;

public interface IProductoService {
    ProductoRespuestaDTO getProductoById(Integer id);
    ProductoRespuestaDTO saveProducto(ProductoRegistroDTO producto);
    ProductoRespuestaDTO updateProducto(Integer id, ProductoActualizacionDTO producto);
    void deleteProducto(Integer id);
}
