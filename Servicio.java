public class Servicio {
    private INotificador notificador;

    public Servicio(INotificador notificador) {
        this.notificador = notificador;
    }

    public void procesar() {
        System.out.println("Procesando tarea...");
        notificador.enviar("Proceso completado");
    }

    public static void main(String[] args) {
       
        INotificador notificador = new SMSNotificador();  // INotificador notificador = new SMSNotificador();
        

        Servicio servicio = new Servicio(notificador);
        servicio.procesar();
    }
}