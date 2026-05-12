public class Main {

    public static void main(String[] args) {

        Singleton objeto1 = Singleton.getInstancia();
        Singleton objeto2 = Singleton.getInstancia();

        objeto1.mostrarMensaje();

        if (objeto1 == objeto2) {
            System.out.println("Solo existe una instancia");
        }
    }
} 