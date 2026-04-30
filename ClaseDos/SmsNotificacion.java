package ClaseDos;

public class SmsNotificacion extends CanalComunicacion implements Notificador{

    public SmsNotificacion(String nombreUsuario){
        super(nombreUsuario);
    }
    public void mostrarInformacion(){
        System.out.println("Notificación por SMS configurada para: " + nombreUsuario);
    }
 
    @Override
    public void enviar(String mensaje){
        System.out.println("[Mensaje de texto] De: " + nombreUsuario + " -> Mensaje: " + mensaje);
    }
}
    

