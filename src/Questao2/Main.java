package Questao2;

public class Main {
    public static void main(String[] args) {
        IVehicleMaker hondaFactory = IVehicleMakerSingleton.getHonda();
        Veiculo honda = hondaFactory.makeVehicle("Civic");

        honda.start();
        honda.drive();
        honda.stop();

        IVehicleMaker toyotaFactory = IVehicleMakerSingleton.getToyota();
        Veiculo toyota = toyotaFactory.makeVehicle("Corolla");

        toyota.start();
        toyota.drive();
        toyota.stop();
    }
}