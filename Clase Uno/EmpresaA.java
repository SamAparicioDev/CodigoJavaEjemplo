public class EmpresaA implements BonificacionEmpresaInterface{
    
  
    @Override
    public double calcularBonificacion(double salario, int estadisticaDesempeño){
        
        double formula =  salario * estadisticaDesempeño * 1.5;

        return formula;
    }

   
}
