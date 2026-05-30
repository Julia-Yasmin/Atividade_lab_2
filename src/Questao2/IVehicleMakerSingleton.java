package Questao2;

public class IVehicleMakerSingleton {
    private static HondaFactory honda;
    private static ToyotaFactory toyota;

    //O padrão singleton foi aplicado nessa classe para garantir que cada fabrica seja criada uma única vez//
    public static IVehicleMaker getHonda() {
        if (honda == null) {
            honda = new HondaFactory();
        }
        return honda;
    }

    public static IVehicleMaker getToyota() {
        if (toyota == null) {
            toyota = new ToyotaFactory();
        }
        return toyota;
    }
}
