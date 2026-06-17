package org.senai.exemplos.display;

import org.senai.exemplos.dao.EstoqueDAO;

import javax.swing.*;
import java.awt.*;

public class EstoqueDisplay extends JFrame {

    public EstoqueDisplay() {
        setTitle("Controle de Estoque");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(5, 2, 10, 10));

        JLabel lblIdLivro = new JLabel("ID do Livro:");
        JTextField txtIdLivro = new JTextField();

        JLabel lblQuantEstoque = new JLabel("Quantidade em Estoque:");
        JTextField txtQuantEstoque = new JTextField();

        JLabel lblQuantIdeal = new JLabel("Quantidade Ideal:");
        JTextField txtQuantIdeal = new JTextField();

        JButton btnSalvar = new JButton("Salvar Estoque");

        btnSalvar.addActionListener(e -> {
            String idLivroTexto = txtIdLivro.getText();
            String quantEstoqueTexto = txtQuantEstoque.getText();
            String quantIdealTexto = txtQuantIdeal.getText();

            if (idLivroTexto.isEmpty() || quantEstoqueTexto.isEmpty() || quantIdealTexto.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Preencha todos os campos.");
            } else {
                try {
                    int idLivro = Integer.parseInt(idLivroTexto);
                    int quantEstoque = Integer.parseInt(quantEstoqueTexto);
                    int quantIdeal = Integer.parseInt(quantIdealTexto);

                    EstoqueDAO estoqueDAO = new EstoqueDAO();
                    estoqueDAO.salvarEstoque(quantEstoque, quantIdeal, idLivro);

                    JOptionPane.showMessageDialog(null, "Estoque salvo com sucesso!");

                    txtIdLivro.setText("");
                    txtQuantEstoque.setText("");
                    txtQuantIdeal.setText("");

                } catch (NumberFormatException erro) {
                    JOptionPane.showMessageDialog(null, "Digite apenas números nos campos de ID e quantidade.");
                }
            }
        });

        painel.add(lblIdLivro);
        painel.add(txtIdLivro);

        painel.add(lblQuantEstoque);
        painel.add(txtQuantEstoque);

        painel.add(lblQuantIdeal);
        painel.add(txtQuantIdeal);

        painel.add(new JLabel(""));
        painel.add(btnSalvar);

        add(painel);
    }
}