public class CalculadoraTest {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        assert calc.somar(2, 3) == 5;
        assert calc.subtrair(5, 2) == 3;
        assert calc.multiplicar(4, 2) == 8;
        assert calc.dividir(10, 2) == 5;

        System.out.println("Todos os testes passaram!");
    }
}