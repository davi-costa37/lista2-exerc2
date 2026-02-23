package lista2rec;

public class recursivacontrollerex2 {

    public int calcularResto(int dividendo, int divisor) {

        // Tratamento para divisor 0
        if (divisor == 0) {
            throw new ArithmeticException("Divisão por zero não é permitida.");
        }

        // Caso base: quando o dividendo for menor que o divisor
        if (dividendo < divisor) {
            return dividendo;
        }

        // Se o dividendo for negativo
        if (dividendo < 0) {
            return -calcularResto(-dividendo, divisor);
        }

        // Chamada recursiva (subtração sucessiva)
        return calcularResto(dividendo - divisor, divisor);
    }
}