public class App {
    public static void main(String[] args) throws Exception {
        System.out.print("Introduce una hora por favor: ");
        int hora = Integer.parseInt(System.console().readLine());

        if (hora >= 6 && hora <= 12) {
            System.out.print("Buenos dias");
        } else if (hora >= 13 && hora <= 20){
                System.out.print("Buenas tardes");
        } else if (hora >= 21 && hora <= 24 && hora >= 0 && hora <= 5){
            System.out.print("Buenas noches");
        } else {
            System.out.print("La hora introducida no es correcta");
        }
    }
}
