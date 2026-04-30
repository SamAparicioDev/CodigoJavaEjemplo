public class Empleado {

    private String nombre;
    private double salario;


    public Empleado(String nombre, double salario) {
        this.nombre = nombre;
        this.salario = salario;
    }

    public String decirCualEsMiNombre(String nombre){
        return "Tu nombre es: " + nombre + " y eres: por ahora solo un empleado sin cargo";
    }


  
    
    
}
