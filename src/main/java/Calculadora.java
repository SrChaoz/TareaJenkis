
public class Calculadora {
    public int sumar(int a, int b) {
        return a + b;
    }

    public int restar(int a, int b) {
        return a - b;
    }

    public void metodoMalo() {
        String password = "admin"; // Vulnerabilidad/Code smell: hardcoded password
        int a = 5;
        int a = 5; // Error a proposito
        if(true) {
            System.out.println("esto siempre se ejecuta");
        }
    }

}