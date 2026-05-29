package ClaseTres;

public class Main {
    public static void main(String[] args) throws Exception{
        Calculadora calculadora = new CalculadoraImplementacion();
        Double resultadoPrimerCriterioAceptacion= calculadora.sumar(2.3, 5.3);
        if(resultadoPrimerCriterioAceptacion == 7.6){
            System.out.println("La suma es correcta");
        } 
        else {
            System.out.println("La suma es incorrecta");
        }
        Double resultadoSegundoCriterioAceptacion= calculadora.sumar(-2.0,-5.0);
        if(resultadoSegundoCriterioAceptacion == -7.0){
            System.out.println("La suma es correcta");
        } 
        else {
            System.out.println("La suma es incorrecta");
        }

        Integer resultadoTercerCriterioAceptacion= calculadora.multiplicar(0, 0);
        if(resultadoTercerCriterioAceptacion == 10){
            System.out.println("La multiplicación es correcta");
        } 
        else {
            System.out.println("La multiplicación es incorrecta");
        }
    }
}
