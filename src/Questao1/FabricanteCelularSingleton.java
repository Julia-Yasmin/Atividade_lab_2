package Questao1;

public class FabricanteCelularSingleton {
    private static FabricanteCelular Sansung;
    private static FabricanteCelular Apple;

    public static FabricanteCelular getSansung() {
        if ( Sansung == null){
            Sansung = new Sansung();

        }
        return Sansung;
    }
    public static FabricanteCelular getApple(){
        if( Apple == null){
            Apple = new Apple();

        }
        return Apple;
    }
}
