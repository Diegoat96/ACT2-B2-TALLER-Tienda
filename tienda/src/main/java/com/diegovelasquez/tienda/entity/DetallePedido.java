package com.diegovelasquez.tienda.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
@Table (name = "detalle_pedido")
public class DetallePedido {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id_detalle")
    private Integer idDetalle;

    @Column (name = "cantidad")
    private Integer cantidad;

    @Column (name = "precio_unitario")
    private BigDecimal precioUnitario;

    @ManyToOne
    @JoinColumn (name = "id_pedido")
    private Pedido pedido;

    @ManyToOne
    @JoinColumn (name = "id_producto", nullable = false)
    private Producto producto;

    //Metodos Getter and Setter

    public Integer getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(Integer idDetalle) {
        this.idDetalle = idDetalle;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }
}
