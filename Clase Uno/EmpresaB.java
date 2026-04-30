public class EmpresaB implements BonificacionEmpresaInterface{
    
  
    @Override
    public double calcularBonificacion(double salario, int estadisticaDesempeño){
        
       double formula =  salario * estadisticaDesempeño * 2.5;

        return formula;
    }
    
}
