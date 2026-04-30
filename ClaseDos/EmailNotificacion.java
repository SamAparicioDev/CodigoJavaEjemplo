package ClaseDos;
public class EmailNotificacion extends CanalComunicacion implements Notificador  {
    public EmailNotificacion(String nombreUsuario){
        super(nombreUsuario);
    }
    @Override
    public void enviar(String mensaje){
        System.out.println("[EMAIL] De: " + nombreUsuario + "-> Mensaje: " + mensaje);
    }
}
