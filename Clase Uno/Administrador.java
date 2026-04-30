public class Administrador extends Empleado   {

    private String departamento;

    public Administrador(String nombre, double salario, String departamento){
        super(nombre, salario);
        this.departamento = departamento;
    }

    
    public String decirCualEsMiNombre(String nombre, String departamento) {
        return "Tu nombre es: " + nombre + " y eres el administrador del departamento: " + departamento;
    }
    
}
