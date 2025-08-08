// Creando mi propio mundo orientado a objetos (POO)

class Vehiculo {
    protected String marca;
    protected String modelo;

    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void encender() {
        System.out.println("El vehículo ha sido encendido");
    }

    public void apagar() {
        System.out.println("El vehículo ha sido apagado");
    }

    public String info() {
        return "Marca: " + marca + ", Modelo: " + modelo;
    }
}

class Auto extends Vehiculo {

    public Auto(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void encender() {
        System.out.println("El auto " + info() + " está encendiendo con llave.");
    }
}

class Motocicleta extends Vehiculo {

    public Motocicleta(String marca, String modelo) {
        super(marca, modelo);
    }

    @Override
    public void encender() {
        System.out.println("La motocicleta " + info() + " está encendiendo con botón.");
    }
}

public class Main {
    public static void main(String[] args) {
        Vehiculo[] vehiculos = {
            new Auto("Maserati", "Gran Cabrio"),
            new Motocicleta("Ducati", "Monster 1200")
        };

        for (Vehiculo v : vehiculos) {
            v.encender();
        }
    }
}
