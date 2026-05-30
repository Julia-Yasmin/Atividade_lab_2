package Questao1;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main{
    public static void main(String[] args) {
        FabricanteCelular Apple = FabricanteCelularSingleton.getApple();
        Celular I = Apple.constroiCelular("IphoneX");

        I.fazLigacao();
        I.tirafoto();

        FabricanteCelular Samsung = FabricanteCelularSingleton.getSansung();
        Celular S = Samsung.constroiCelular("Galaxy8");

        S.fazLigacao();
        S.tirafoto();


    }

}