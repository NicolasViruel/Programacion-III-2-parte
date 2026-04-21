package com.tup.programacion3.entities;

import com.tup.programacion3.enums.Estado;
import com.tup.programacion3.enums.FormaPago;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Pedido {
    private Long id;
    private Estado estado;
    private FormaPago formaPago;
    private Set<DetallePedido> detalles;

    public Pedido(Long id, Estado estado, FormaPago formaPago) {
        this.id = id;
        this.estado = estado;
        this.formaPago = formaPago;
        this.detalles = new LinkedHashSet<>();
    }

    public Long getId() {
        return id;
    }

    public Estado getEstado() {
        return estado;
    }

    public FormaPago getFormaPago() {
        return formaPago;
    }

    public Set<DetallePedido> getDetalles() {
        return new LinkedHashSet<>(detalles);
    }

    public boolean agregarDetalle(DetallePedido detalle) {
        return detalles.add(detalle);
    }

    public double calcularTotal() {
        return detalles.stream()
                .mapToDouble(DetallePedido::getSubtotal)
                .sum();
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "id=" + id +
                ", estado=" + estado +
                ", formaPago=" + formaPago +
                ", total=" + calcularTotal() +
                ", detalles=" + detalles +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pedido pedido = (Pedido) o;
        return Objects.equals(id, pedido.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
