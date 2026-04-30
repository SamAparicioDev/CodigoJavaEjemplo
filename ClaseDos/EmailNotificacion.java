package ClaseDos;
public class EmailNotificacion extends CanalComunicacion implements Notificador  {
    public EmailNotificacion(String nombreUsuario){
        super(nombreUsuario);
    }
    public void mostrarInformacion(){
        System.out.println("Notificación por Email configurada para: " + nombreUsuario);
    }
    @Override
    public void enviar(String mensaje){
        System.out.println("[EMAIL] De: " + nombreUsuario + " -> Mensaje: " + mensaje);
    }
}
