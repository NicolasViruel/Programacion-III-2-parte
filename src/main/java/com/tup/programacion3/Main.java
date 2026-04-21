package com.tup.programacion3;

import com.tup.programacion3.entities.Categoria;
import com.tup.programacion3.entities.DetallePedido;
import com.tup.programacion3.entities.Pedido;
import com.tup.programacion3.entities.Producto;
import com.tup.programacion3.entities.Usuario;
import com.tup.programacion3.enums.Estado;
import com.tup.programacion3.enums.FormaPago;
import com.tup.programacion3.enums.Rol;

import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Categoria bebidas = new Categoria(1L, "Bebidas");
        Categoria almacen = new Categoria(2L, "Almacen");
        Categoria limpieza = new Categoria(3L, "Limpieza");

        Set<Categoria> categorias = new LinkedHashSet<>(List.of(bebidas, almacen, limpieza));

        Producto p1 = new Producto(1L, "Agua Mineral", 1200, bebidas);
        Producto p2 = new Producto(2L, "Gaseosa Cola", 1800, bebidas);
        Producto p3 = new Producto(3L, "Jugo Naranja", 1500, bebidas);
        Producto p4 = new Producto(4L, "Arroz 1kg", 1900, almacen);
        Producto p5 = new Producto(5L, "Fideos Spaghetti", 1400, almacen);
        Producto p6 = new Producto(6L, "Yerba 500g", 2400, almacen);
        Producto p7 = new Producto(7L, "Detergente", 2300, limpieza);
        Producto p8 = new Producto(8L, "Lavandina", 1600, limpieza);
        Producto p9 = new Producto(9L, "Esponja", 800, limpieza);
        Producto p10 = new Producto(10L, "Jabon en Polvo", 4200, limpieza);

        Set<Producto> productos = new LinkedHashSet<>(List.of(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10));

        Usuario usuario1 = new Usuario(1L, "Ana Perez", "ana@mail.com", Rol.CLIENTE);
        Usuario usuario2 = new Usuario(2L, "Bruno Diaz", "bruno@mail.com", Rol.CLIENTE);

        Pedido pedido1 = new Pedido(1L, Estado.PENDIENTE, FormaPago.TRANSFERENCIA);
        pedido1.agregarDetalle(new DetallePedido(1L, p1, 2));
        pedido1.agregarDetalle(new DetallePedido(2L, p4, 1));

        Pedido pedido2 = new Pedido(2L, Estado.PAGADO, FormaPago.TARJETA_CREDITO);
        pedido2.agregarDetalle(new DetallePedido(3L, p2, 1));
        pedido2.agregarDetalle(new DetallePedido(4L, p7, 2));

        Pedido pedido3 = new Pedido(3L, Estado.ENVIADO, FormaPago.EFECTIVO);
        pedido3.agregarDetalle(new DetallePedido(5L, p3, 2));
        pedido3.agregarDetalle(new DetallePedido(6L, p10, 1));

        usuario1.agregarPedido(pedido1);
        usuario1.agregarPedido(pedido2);
        usuario2.agregarPedido(pedido3);

        Set<Usuario> usuarios = new LinkedHashSet<>(List.of(usuario1, usuario2));

        System.out.println("=== Un producto ===");
        System.out.println(p1);

        System.out.println("\n=== Listado de productos cargados ===");
        productos.forEach(System.out::println);

        Usuario usuarioConMasPedidos = usuarios.stream()
                .max(Comparator.comparingInt(u -> u.getPedidos().size()))
                .orElseThrow();

        System.out.println("\n=== Pedidos del usuario con mas pedidos ===");
        System.out.println(usuarioConMasPedidos);
        usuarioConMasPedidos.getPedidos().forEach(System.out::println);

        Producto productoDuplicadoLogico = new Producto(1L, "Agua Mineral Premium", 2200, bebidas);
        System.out.println("\n=== Comparacion de nuevo producto contra la coleccion ===");
        for (Producto producto : productos) {
            boolean esIgual = productoDuplicadoLogico.equals(producto);
            System.out.println("Nuevo producto vs " + producto.getNombre() + " -> equals: " + esIgual);
        }
        System.out.println("Set contiene al nuevo producto? " + productos.contains(productoDuplicadoLogico));
        boolean agregado = productos.add(productoDuplicadoLogico);
        System.out.println("Se pudo agregar al Set? " + agregado);
        System.out.println("Total de productos en Set: " + productos.size());

        // Se imprime para dejar evidencia de categorias instanciadas en consola.
        System.out.println("\n=== Categorias cargadas ===");
        categorias.forEach(System.out::println);
    }
}
