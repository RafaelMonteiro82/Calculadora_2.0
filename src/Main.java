import javax.swing.*;

class Main {
    public static void main(String[] args) {
        double num1 = 0;
        char operador;
        double num2 = 0;


        calculadora minhaCalc = new calculadora();

        while (true) {
            Object[] operacoes = {"+", "-", "*", "/"};
            Object selecao = JOptionPane.showInputDialog(null, "Escolha um o operador: "
                    , "Menu de opções", JOptionPane.QUESTION_MESSAGE, null, operacoes, operacoes[0]);
            // trava de segurança regra de negocio
            if (selecao == null) {
                JOptionPane.showMessageDialog(null, "Operação Cancelada até Logo");
                break;
            }
            operador = selecao.toString().charAt(0);

            boolean entradaValida = false; // escudo não coloca qualquer coisa!
            while (!entradaValida) {
                String entrada = JOptionPane.showInputDialog("Digite o valor 1: ");
                if (entrada == null) return;
                try {
                    num1 = Double.parseDouble(entrada);
                    entradaValida = true; //se chegou aqui deu certo!

                    //se chegou aqui deu certo!
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Digite apenas números", "Erro de digitação", JOptionPane.ERROR_MESSAGE);

                }

            }

            entradaValida = false;
            while (!entradaValida) {
                String entrada = JOptionPane.showInputDialog("Digite o valor 2: ");
                if (entrada == null) return;
                try {
                    num2 = Double.parseDouble(entrada);
                    entradaValida = true; //se chegou aqui deu certo!
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(null, "Digite apenas números");

                }

            }


            switch (operador) {
                case '+':
                    minhaCalc.somar(num1, num2);
                    break;
                case '-':
                    minhaCalc.subtrair(num1, num2);
                    break;
                case '*':
                    minhaCalc.multiplicar(num1, num2);
                    break;
                case '/':
                    minhaCalc.dividir(num1, num2);
                    break;
            }

            String recibo = minhaCalc.gerarReciboHTML();
            JOptionPane.showMessageDialog(null , recibo , " Gabinete Digital ", JOptionPane.PLAIN_MESSAGE);
        }
    }
}












