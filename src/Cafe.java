public class Cafe {
    private String nombre;
    private String tamano;
    private double precio;

    public Cafe(String nombre, String tamano, double precio) {
        this.nombre = nombre;
        this.tamano = tamano;
        this.precio = precio;

        MostrarTicket();
    }

    public void MostrarTicket() {
        System.out.println("========== TICKET ==========");
        System.out.println("Café: " + this.nombre);
        System.out.println("Tamaño: " + this.tamano);
        System.out.println("Precio: $" + this.precio);
        System.out.println("============================");
    }
}