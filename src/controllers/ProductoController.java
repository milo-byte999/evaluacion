package controllers;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import models.Producto;

public class ProductoController {

    /**
     * Filtra productos por un precio mínimo y los devuelve ordenados
     * de mayor a menor precio, sin nombres repetidos.
     *
     * Estructura usada: TreeSet<Producto>
     * - TreeSet ordena automáticamente según el Comparator que le pasamos.
     * - La "unicidad" (no repetidos) en un TreeSet NO depende de equals(),
     *   depende de que el Comparator devuelva 0 para dos elementos.
     */
    public Set<Producto> filtrarYOrdenar(List<Producto> producto, double precioMinimo) {

        Set<Producto> productosFiltrados = new TreeSet<>((p1, p2) -> {

            // Regla de duplicado: mismo nombre = mismo producto,
            // sin importar el precio. Si esto da true, TreeSet
            // descarta el segundo elemento que intente agregarse.
            if (p1.getNombre().equalsIgnoreCase(p2.getNombre())) {
                return 0;
            }

            // Orden descendente por precio: comparamos p2 contra p1
            // (al revés de lo natural) para invertir el orden.
            int comparacionPrecio = Double.compare(p2.getPrecio(), p1.getPrecio());
            if (comparacionPrecio != 0)
                return comparacionPrecio;

            // Desempate: si el precio es igual, ordena alfabéticamente
            return p1.getNombre().compareToIgnoreCase(p2.getNombre());
        });

        // Recorremos la lista original y solo agregamos los que
        // cumplen el precio mínimo. El TreeSet se encarga solo
        // de ordenar y descartar duplicados al momento de add().
        for (Producto p : producto) {
            if (p.getPrecio() >= precioMinimo) {
                productosFiltrados.add(p);
            }
        }

        // Imprime el resultado para verificar el proceso
        for (Producto p : productosFiltrados) {
            System.out.println(p);
        }

        return productosFiltrados;
    }

    /**
     * Agrupa los nombres de productos por categoría, sin nombres
     * repetidos dentro de cada grupo, manteniendo el orden de
     * aparición original.
     *
     * Estructura usada: Map<String, Set<String>>
     * - TreeMap por fuera: ordena las categorías alfabéticamente solo.
     * - LinkedHashSet por dentro: evita nombres repetidos y respeta
     *   el orden en que fueron llegando (a diferencia de TreeSet,
     *   que los ordenaría alfabéticamente, algo que aquí NO se pide).
     */
    public Map<String, Set<String>> agruparPorCategoria(List<Producto> productos) {
        Map<String, Set<String>> grupos = new TreeMap<>();
        grupos.put("LACTEOS", new LinkedHashSet<>());
        grupos.put("FRUTAS", new LinkedHashSet<>());

        for (Producto p : productos) {
            String categoria;

            // Traducimos la categoría del producto a la llave del mapa.
            // El else final es obligatorio: sin él, "categoria" podría
            // quedar sin valor y el código no compilaría.
            if (p.getCategoria().equals("Lácteo")) {
                categoria = "LACTEOS";
            } else if (p.getCategoria().equals("Fruta")) {
                categoria = "FRUTAS";
            } else {
                categoria = "OTROS";
                // putIfAbsent: solo crea el grupo "OTROS" la primera vez
                // que aparece, para no pisar el set si ya existía.
                grupos.putIfAbsent("OTROS", new LinkedHashSet<>());
            }

            Set<String> set = grupos.get(categoria);

            // Unicidad manual: aquí el Set NO evita duplicados solo,
            // porque estamos usando LinkedHashSet<String> y dos nombres
            // iguales en distinta capitalización ("juan" vs "Juan")
            // SÍ serían distintos para un HashSet/LinkedHashSet normal.
            // Por eso recorremos a mano con equalsIgnoreCase.
            boolean existe = false;
            for (String n : set) {
                if (n.equalsIgnoreCase(p.getNombre())) {
                    existe = true;
                    break;
                }
            }
            if (!existe) {
                set.add(p.getNombre());
            }
        }

        System.out.println(grupos);
        return grupos;
    }
}