public class calculadora {
    //atibuto a memoria da nossa calculadora
    private double resultado;

    // Metodo Construtor: o que acontece quando você liga a calculador
    public calculadora() {
        this.resultado = 0;
    }

    //SETTER: Força o valor inicial
    public void setResultado(double novoValor) {
        this.resultado = novoValor;
    }

    //GETTER: A unica forma da main ler o valor
    public double getResultado() {
        return this.resultado;
    }

    //Metodos de açao (sem o static agora)
    public void somar(double num1, double num2) {
        this.resultado = num1 + num2;
    }

    public void subtrair(double num1, double num2) {
        this.resultado = num1 - num2;
    }

    public void multiplicar(double num1, double num2) {
        this.resultado = num1 * num2;

    }

    public void dividir(double num1, double num2) {

        if (num2 != 0) {
            this.resultado = num1 / num2;
        } else {
            this.resultado = 0;
        }
    }

    public String gerarReciboHTML() {
        return "<html><body style='width: 150px; text-align: center; font-family: sans-serif;'>"
                + "<h2 style='color: #2e67ff;'>Relatório</h2>"
                + "<hr color='#eeeeee'>"
                + "<p style='font-size: 12px; color: gray;'>Resultado Final:</p>"
                + "<p style='font-size: 22px; color: #1a8a2e;'><b>" + String.format("%.2f", this.resultado) + "</b></p>"
                + "</body></html>";
    }
}







