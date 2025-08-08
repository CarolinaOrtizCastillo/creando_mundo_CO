#Creandom mi propio mundo orientado a objetos (POO)
class Vehiculo:

    def __init__ (self, marca, modelo):
        self.marca = marca
        self.modelo = modelo

    def enceder(self):
        print("El vehiculo ha sido encendido")

    def apagar(self):
        print("El vehiculo ha sido apagado")

    def info(self):
        print(f"Marca: {self.marca}, Modelo: {self.modelo}")

class Auto(Vehiculo):
    def encender(self):
        print(f"El auto {self.info()} está encendiendo con llave.")


class Motocicleta(Vehiculo):
    def encender(self):
        print(f"La motocicleta {self.info()} está encendiendo con botón.")


def main():
    vehiculos = [
        Auto("Maserati", "Gran Cabrio"),
        Motocicleta("Ducati", "Monster 1200"),
    ]

    for v in vehiculos:
        v.encender()  

if __name__ == "__main__":
    main()