package Questao2;

public class HondaFactory implements IVehicleMaker {
    public Veiculo makeVehicle(String modelo){

        if(modelo.equals("Civic")){
            return new Civic();
        }
        else if(modelo.equals("City")){
            return new City();

        }
        else{
            return new Fit();
        }
    }
    //O padrão Factory foi usado para criar modelos de carros da Toyota//
}
