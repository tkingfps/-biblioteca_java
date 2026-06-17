package org.senai.exemplos.display;

import org.senai.exemplos.dao.LivroDAO;

import javax.swing.*;
import java.awt.*;

public class LivroDisplay extends JFrame {

    public LivroDisplay() {
        setTitle("Cadastro de Livro");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel painel = new JPanel();
        painel.setLayout(new GridLayout(7, 2, 10, 10));

        JLabel lblTitulo = new JLabel("Título");
        JTextField textTitulo = new JTextField();

        JLabel lblEditora = new JLabel("Editora");
        JTextField textEditora = new JTextField();

        JLabel lblIsbn = new JLabel("ISBN");
        JTextField textIsbn = new JTextField();

        JLabel lblAno = new JLabel("Ano de Publicação");
        JTextField textAno = new JTextField();

        JLabel lblAutor = new JLabel("ID do Autor");
        JTextField textAutor = new JTextField();

        JLabel lblCategoria = new JLabel("ID da Categoria");
        JTextField textCategoria = new JTextField();

        JButton btnSalvar = new JButton("Cadastrar");

        btnSalvar.addActionListener(e -> {
            try {
                String titulo = textTitulo.getText();
                String editora = textEditora.getText();
                String isbn = textIsbn.getText();

                int anoPublicacao = Integer.parseInt(textAno.getText());
                int idAutor = Integer.parseInt(textAutor.getText());
                int idCategoria = Integer.parseInt(textCategoria.getText());

                if (titulo.isEmpty() || editora.isEmpty() || isbn.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Preencha todos os campos de texto.");
                } else {
                    LivroDAO livroDAO = new LivroDAO();

                    livroDAO.salvarLivro(
                            titulo,
                            editora,
                            isbn,
                            anoPublicacao,
                            idAutor,
                            idCategoria
                    );

                    JOptionPane.showMessageDialog(null, "Livro cadastrado com sucesso!");

                    textTitulo.setText("");
                    textEditora.setText("");
                    textIsbn.setText("");
                    textAno.setText("");
                    textAutor.setText("");
                    textCategoria.setText("");
                }

            } catch (NumberFormatException erro) {
                JOptionPane.showMessageDialog(null, "Ano, ID do Autor e ID da Categoria devem ser números.");
            }
        });

        painel.add(lblTitulo);
        painel.add(textTitulo);

        painel.add(lblEditora);
        painel.add(textEditora);

        painel.add(lblIsbn);
        painel.add(textIsbn);

        painel.add(lblAno);
        painel.add(textAno);

        painel.add(lblAutor);
        painel.add(textAutor);

        painel.add(lblCategoria);
        painel.add(textCategoria);

        painel.add(new JLabel(""));
        painel.add(btnSalvar);

        add(painel);
    }
}