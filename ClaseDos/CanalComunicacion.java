package ClaseDos;

public abstract class CanalComunicacion{

 protected String nombreUsuario;

 public CanalComunicacion(String nombreUsuario){
        this.nombreUsuario = nombreUsuario;
 }

 public void mostrarInformacion(){
    System.out.println("Canal configurado para: " + nombreUsuario);
 }

}