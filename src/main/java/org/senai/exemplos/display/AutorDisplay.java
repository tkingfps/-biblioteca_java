package org.senai.exemplos.display;

import org.senai.exemplos.dao.AutorDAO;
import org.senai.exemplos.dao.CategoriaDAO;

import javax.swing.*;
import java.awt.*;

public class AutorDisplay extends JFrame {
    public AutorDisplay() {
        setTitle("Cadastro de Autor");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(3, 2,10,10));

        JLabel lblClassficacao = new JLabel("Nome");
        JTextField textClassificacao = new JTextField();
        JButton btnSalvar = new JButton("Cadastrar");

        btnSalvar.addActionListener(e ->{
            String classificacao = textClassificacao.getText();

            if (classificacao.isEmpty()){
                JOptionPane.showMessageDialog(null, "Digite o nome do Autor");
            }else{
                AutorDAO autor = new AutorDAO();
                autor.salvarCategoria(classificacao);

                JOptionPane.showMessageDialog(null, "Autor salvo com sucesso!");
                textClassificacao.setText("");
            }
            //JOptionPane.showMessageDialog(null,"botão foi clicado");
        });

        painel.add(lblClassficacao);
        painel.add(textClassificacao);
        painel.add(new JLabel (""));
        painel.add(btnSalvar);
        add(painel);
    }

}
