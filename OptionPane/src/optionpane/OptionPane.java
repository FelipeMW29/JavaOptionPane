/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package optionpane;

import javax.swing.JOptionPane;

public class OptionPane {

    public static void main(String[] args) {
        int escolha = 0;
        do {
            String nome = JOptionPane.showInputDialog(null, "DIGITE SEU NOME:");
            String email = JOptionPane.showInputDialog(null, "DIGITE SEU EMAIL:");
            String CPF = JOptionPane.showInputDialog(null, "DIGITE SEU CPF:");
            String datadenascimento = JOptionPane.showInputDialog(null, "DIGITE SUA DATA DE NASCIMENTO:");
            String cidade = JOptionPane.showInputDialog(null, "DIGITE A CIDADE QUE VOCÊ NASCEU:");
            String estado = JOptionPane.showInputDialog(null, "DIGITE O ESTADO EM QUE VOCÊ NASCEU:");

            escolha = JOptionPane.showConfirmDialog(null, "Deseja salvar?", "Confirmar", JOptionPane.YES_NO_CANCEL_OPTION);

            if (escolha == 0) {
                JOptionPane.showMessageDialog(null, "Nome digitado: " + nome + "\nEmail: " + email + "\nCPF: " + CPF + "\nData de nascimento: " + datadenascimento + "\nCidade: " + cidade + "\nEstado: " + estado);
            } else if (escolha == 2) {
                System.exit(0);
            }
        } while (escolha == 1);
    }
}
