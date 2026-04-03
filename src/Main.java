import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        DiscoRock[] inventario = {
                new DiscoRock("Brothers in Arms", "Dire Straits", 25.50, 5),
                new DiscoRock("Back in Black", "AC/DC", 20.00, 8),
                new DiscoRock("Appetite for Destruction", "Guns N' Roses", 22.00, 2)
        };

        int opcionPrincipal;

        do {
            System.out.println("\n============================");
            System.out.println("GESTOR DE TIENDA DE DISCOS");
            System.out.println("============================");
            System.out.println("1. Mostrar inventario completo");
            System.out.println("2. Realizar una venta");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");

            opcionPrincipal = entrada.nextInt();

            switch (opcionPrincipal) {
                case 1:
                    System.out.println("\n--- INVENTARIO ACTUAL ---");
                    for (int i = 0; i < inventario.length; i++) {
                        System.out.print((i + 1) + ". ");
                        inventario[i].mostrarDetalles();
                    }
                    break;

                case 2:
                    System.out.println("\n--- REALIZAR VENTA ---");
                    for (int i = 0; i < inventario.length; i++) {
                        System.out.println((i + 1) + ". " + inventario[i].getTitulo() +
                                " (" + inventario[i].getBanda() + ") - Stock: " +
                                inventario[i].getStock() + " un.");
                    }
                    System.out.println("0. Cancelar y volver al menu");
                    System.out.print("\nSeleccione el numero de disco a vender: ");

                    int opcionDisco = entrada.nextInt();

                    if (opcionDisco == 0) {
                        System.out.println("Operacion cancelada.");
                        break;
                    }

                    int indice = opcionDisco - 1;

                    if (indice >= 0 && indice < inventario.length) {
                        System.out.print("Ingrese la cantidad a vender: ");
                        int cantidad = entrada.nextInt();

                        System.out.print("Confirma la venta de " + cantidad + " unidad(es) de " +
                                inventario[indice].getTitulo() + "? (1 = Si, 2 = No): ");
                        int confirmacion = entrada.nextInt();

                        if (confirmacion == 1) {
                            boolean exito = inventario[indice].vender(cantidad);

                            if (exito) {
                                double total = inventario[indice].getPrecio() * cantidad;
                                System.out.println("Venta realizada con exito. Total a cobrar: $" + total);
                            } else {
                                System.out.println("Error: No hay suficiente stock. Stock actual: " +
                                        inventario[indice].getStock());
                            }
                        } else {
                            System.out.println("Venta cancelada por el usuario.");
                        }
                    } else {
                        System.out.println("Opcion de disco no valida.");
                    }
                    break;

                case 3:
                    System.out.println("\nCerrando el sistema...");
                    break;

                default:
                    System.out.println("\nOpcion no reconocida. Intente nuevamente.");
            }

        } while (opcionPrincipal != 3);

        entrada.close();
    }
}

class DiscoRock {
    private String titulo;
    private String banda;
    private double precio;
    private int stock;

    public DiscoRock(String titulo, String banda, double precio, int stock) {
        this.titulo = titulo;
        this.banda = banda;
        this.precio = precio;
        this.stock = stock;
    }

    public DiscoRock(String titulo, String banda) {
        this.titulo = titulo;
        this.banda = banda;
        this.precio = 15.00;
        this.stock = 10;
    }

    public void mostrarDetalles() {
        System.out.println("Disco: " + titulo + " | Banda: " + banda + " | Precio: $" + precio + " | Stock: " + stock + " un.");
    }

    public boolean vender(int cantidad) {
        if (cantidad > 0 && cantidad <= this.stock) {
            this.stock -= cantidad;
            return true;
        }
        return false;
    }

    public boolean vender() {
        return vender(1);
    }

    public double getPrecio() { return this.precio; }
    public String getTitulo() { return this.titulo; }
    public String getBanda() { return this.banda; }
    public int getStock() { return this.stock; }
}