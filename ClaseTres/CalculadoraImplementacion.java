package ClaseTres;

public class CalculadoraImplementacion implements Calculadora  {

    @Override
    public Double sumar(Double a, Double b) throws Exception {
       /*  try{ */
            return a + b;
      /*   }catch(Exception e){
            System.out.println("Los numeros deben ser enteros");
            return null;
        }
    } */
    
}

    @Override
    public Integer multiplicar(Integer a, Integer b)  {

         if(a == 0 || b == 0){
                throw new ArithmeticException("No se puede multiplicar por cero");
            }
            return a * b;
       } 
    }

