package Questao1;

public class Sansung implements FabricanteCelular {

    public Celular constroiCelular(String modelo) {
        if(modelo.equals("Galaxy20")){
            return new Galaxy20();
        }
        else {
            return new Galaxy8();
        }
    }
}
