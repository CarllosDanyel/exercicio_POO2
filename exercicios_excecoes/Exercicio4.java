public class Exercicio4 {
    
    // Método recursivo SEM condição de parada (gera StackOverflowError)
    public static void metodoRecursivoProblematico() {
        System.out.println("Chamada recursiva infinita...");
        metodoRecursivoProblematico(); // Recursão infinita
    }
    
    // Método recursivo CORRIGIDO com condição de parada
    public static void metodoRecursivoCorrigido(int contador) {
        if (contador <= 0) { // Condição de parada
            System.out.println("Recursão finalizada!");
            return;
        }
        System.out.println("Contador: " + contador);
        metodoRecursivoCorrigido(contador - 1);
    }
    
    public static void main(String[] args) {
        System.out.println("=== Método Corrigido ===");
        metodoRecursivoCorrigido(5);
        
        // Descomente a linha abaixo para testar o StackOverflowError
        // metodoRecursivoProblematico();
    }
}