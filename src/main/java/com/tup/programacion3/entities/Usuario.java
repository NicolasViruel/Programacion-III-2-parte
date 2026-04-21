package com.tup.programacion3.entities;

import com.tup.programacion3.enums.Rol;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Usuario {
    private Long id;
    private String nombre;
    private String email;
    private Rol rol;
    private Set<Pedido> pedidos;

    public Usuario(Long id, String nombre, String email, Rol rol) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.rol = rol;
        this.pedidos = new LinkedHashSet<>();
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public Rol getRol() {
        return rol;
    }

    public Set<Pedido> getPedidos() {
        return new LinkedHashSet<>(pedidos);
    }

    public boolean agregarPedido(Pedido pedido) {
        return pedidos.add(pedido);
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", rol=" + rol +
                ", cantidadPedidos=" + pedidos.size() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(id, usuario.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
