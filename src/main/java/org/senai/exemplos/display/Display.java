package org.senai.exemplos.display;

import javax.swing.*;
import java.awt.*;

public class Display extends JFrame {

    public Display() {
        setTitle("Controle de Livros em Estoque");
        setSize(750, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.setBackground(new Color(245, 247, 250));

        painelPrincipal.add(criarCabecalho(), BorderLayout.NORTH);
        painelPrincipal.add(criarMenu(), BorderLayout.CENTER);

        add(painelPrincipal);
    }

    private JPanel criarCabecalho() {
        JPanel cabecalho = new JPanel();
        cabecalho.setLayout(new BoxLayout(cabecalho, BoxLayout.Y_AXIS));
        cabecalho.setBackground(new Color(245, 247, 250));
        cabecalho.setBorder(BorderFactory.createEmptyBorder(35, 20, 25, 20));

        JLabel titulo = new JLabel("Sistema Bibliotecário");
        titulo.setFont(new Font("Arial", Font.BOLD, 34));
        titulo.setForeground(new Color(35, 45, 60));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel("Gerencie livros, autores, categorias e estoque");
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitulo.setForeground(new Color(100, 110, 120));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        cabecalho.add(titulo);
        cabecalho.add(Box.createVerticalStrut(10));
        cabecalho.add(subtitulo);

        return cabecalho;
    }

    private JPanel criarMenu() {
        JPanel menu = new JPanel(new GridLayout(2, 2, 25, 25));
        menu.setBackground(new Color(245, 247, 250));
        menu.setBorder(BorderFactory.createEmptyBorder(20, 80, 60, 80));

        JButton categoria = criarBotaoCard(
                "Categorias",
                "Cadastrar e gerenciar categorias"
        );

        categoria.addActionListener(e -> {
            CategoriaDisplay categoriaDisplay = new CategoriaDisplay();
            categoriaDisplay.setVisible(true);
        });

        JButton autor = criarBotaoCard(
                "Autores",
                "Cadastrar e gerenciar autores"
        );

        autor.addActionListener(e -> {
            // Troque pelo nome da sua tela de autor
            AutorDisplay autorDisplay = new AutorDisplay();
            autorDisplay.setVisible(true);

            JOptionPane.showMessageDialog(this, "Abrir tela de autores");
        });

        JButton livro = criarBotaoCard(
                "Livros",
                "Cadastrar e consultar livros"
        );

        livro.addActionListener(e -> {
            // Troque pelo nome da sua tela de livro
            LivroDisplay livro1 = new LivroDisplay();
            livro1.setVisible(true);

            //JOptionPane.showMessageDialog(this, "Abrir tela de livros");
        });

        JButton estoque = criarBotaoCard(
                "Estoque",
                "Controlar entrada e saída de livros"
        );

        estoque.addActionListener(e -> {
            // Troque pelo nome da sua tela de estoque
            EstoqueDisplay estoqueDisplay = new EstoqueDisplay();
            estoqueDisplay.setVisible(true);

            //JOptionPane.showMessageDialog(this, "Abrir tela de estoque");
        });

        menu.add(categoria);
        menu.add(autor);
        menu.add(livro);
        menu.add(estoque);

        return menu;
    }

    private JButton criarBotaoCard(String titulo, String descricao) {
        JButton botao = new JButton();

        botao.setText(
                "<html>" +
                        "<div style='text-align: center;'>" +
                        "<span style='font-size: 18px; font-weight: bold;'>" + titulo + "</span>" +
                        "<br><br>" +
                        "<span style='font-size: 11px;'>" + descricao + "</span>" +
                        "</div>" +
                        "</html>"
        );

        botao.setFont(new Font("Arial", Font.PLAIN, 16));
        botao.setBackground(Color.WHITE);
        botao.setForeground(new Color(35, 45, 60));
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));

        botao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 230), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        return botao;
    }
}