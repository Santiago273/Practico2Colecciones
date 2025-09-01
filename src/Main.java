import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        Set<Producto> productos = new HashSet<>();
        Producto p1 = new Producto("1234495", "Harina");
        Producto p2 = new Producto("1234465495", "Cafe");
        Producto p3 = new Producto("123982635", "Queso");
        Producto p4 = new Producto("1234495", "Harina");

        productos.add(p1);
        productos.add(p2);
        productos.add(p3);
        productos.add(p4);

        System.out.println("PRODUCTOS CARGADOS");

        for (Producto p: productos) {
            System.out.println(p);
        }
    }
}
