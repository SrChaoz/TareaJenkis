
public class Calculadora {
    public int sumar(int a, int b) {
        return a + b;
    }

    public int restar(int a, int b) {
        return a - b;
    }

    public void metodoMalo() {
        // Vulnerabilidad: Contraseña en texto plano
        String password = "admin";

        // Code Smell: Variable declarada pero que nunca se usa para nada
        int variableInutil = 10;

        // Code Smell: Uso de System.out en lugar de un Logger adecuado
        System.out.println("Iniciando proceso con la clave: " + password);

        // Code Smell: Estructura de control redundante y vacía
        if (true) {
            // No hace nada
        }
    }

}