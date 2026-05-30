package Questao1;

public class Apple implements FabricanteCelular {
    
    public Celular constroiCelular(String modelo) {
        if(modelo.equals("IphoneX")){
            return new IphoneX();
        }
        else{
            return new IphoneS();
        }
    }
}
