import clasesyobjetos.Producto;

public class Main {
    public static void main (String[] args)
    {
        Producto producto = new Producto();
        System.out.println(producto);
        producto.setNombre("producto1");
        producto.setCantidad(1);
        producto.setCodigo("001");
        producto.setPrecio(25.43f);

        System.out.println(producto.getNombre());
        System.out.println(producto.getCantidad());
        System.out.println(producto.getPrecio());
        System.out.println(producto.getCodigo());

        System.out.println(producto);
    }

}
