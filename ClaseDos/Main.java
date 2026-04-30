package ClaseDos;

public class Main {
    public static void main(String[] args){
        EmailNotificacion email = new EmailNotificacion("Ecommerce de pedro");
        SmsNotificacion sms = new SmsNotificacion("Ips Su salud");
        sms.mostrarInformacion();
        email.mostrarInformacion();

        sms.enviar("Hoy los zapatos adidas tienen un descuento aplicando el cupon MASTER01");
        email.enviar("Hoy tenemos 20% de descuento en los servicios medicos a domicilio");
    }
}
