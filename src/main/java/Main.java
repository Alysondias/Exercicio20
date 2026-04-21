import javax.swing.JOptionPane;
public class Main {

    public static void main(String[] args) {
        int controle;
        int resultado, numero1 = 10, numero2 = 5;
        controle = Integer.parseInt(JOptionPane.showInputDialog("Qual operação você quer executar ?"
        + " \n 1 - Adição \n 2 - Subtração"));
        
        switch (controle){
        case 1:
        resultado = numero1 + numero2;
        JOptionPane.showMessageDialog(null,"O resultado é: " + resultado);
        break;
        case 2:
        resultado = numero1 - numero2;
        JOptionPane.showMessageDialog(null,"O resultado é: " + resultado);
        break;
        default:
        JOptionPane.showMessageDialog(null,"Opção inválida! ");
        break;
        }
    }
}

