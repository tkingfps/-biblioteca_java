package org.senai.exemplos.display;

import javax.swing.*;
import java.awt.*;
import org.senai.exemplos.dao.CategoriaDAO;

public class CategoriaDisplay extends JFrame {
    public CategoriaDisplay() {
        setTitle("Cadastro de Categoria");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(3, 2,10,10));

        JLabel lblClassficacao = new JLabel("Classificacao");
        JTextField textClassificacao = new JTextField();
        JButton btnSalvar = new JButton("Cadastrar");

        btnSalvar.addActionListener(e ->{
            String classificacao = textClassificacao.getText();

            if (classificacao.isEmpty()){
                JOptionPane.showMessageDialog(null, "Digite a classificação");
            }else{
                CategoriaDAO categoriaDAO = new CategoriaDAO();
                categoriaDAO.salvarCategoria(classificacao);

                JOptionPane.showMessageDialog(null, "Categoria salva com sucesso!");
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
