package Questao2;

public class ToyotaFactory implements IVehicleMaker{

    public Veiculo makeVehicle(String modelo){
        if(modelo.equals("Corolla")){
            return new Corolla();
        }
        else if(modelo.equals("Hillux")) {
            return new Hilux();
        }
        else{
            return new Etios();
        }
    }
}
//O padrão Factory foi usado para criar modelos de carros da Toyota//