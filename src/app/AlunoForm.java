package app;

import javax.swing.*;
import java.awt.event.ActionEvent;
import javax.swing.table.DefaultTableModel;

public class AlunoForm extends JFrame {

	JTable tabela;
	DefaultTableModel model;
	
    JTextField txtNome = new JTextField();
    JTextField txtIdade = new JTextField();
    JTextField txtTurma = new JTextField();
    JTextField txtEmail = new JTextField();

    JButton btnSalvar = new JButton("Salvar");

    public AlunoForm() {

    	String[] colunas = {"ID", "Nome", "Idade", "Turma", "Email"};
    	model = new DefaultTableModel(colunas, 0);

    	tabela = new JTable(model);
    	JScrollPane scroll = new JScrollPane(tabela);
    	scroll.setBounds(10, 190, 260, 100);

    	add(scroll);
    	setSize(300, 350);
    	
        setTitle("Ficha Escolar");
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel l1 = new JLabel("Nome:");
        l1.setBounds(10, 20, 80, 20);
        add(l1);

        txtNome.setBounds(100, 20, 150, 20);
        add(txtNome);

        JLabel l2 = new JLabel("Idade:");
        l2.setBounds(10, 50, 80, 20);
        add(l2);

        txtIdade.setBounds(100, 50, 150, 20);
        add(txtIdade);

        JLabel l3 = new JLabel("Turma:");
        l3.setBounds(10, 80, 80, 20);
        add(l3);

        txtTurma.setBounds(100, 80, 150, 20);
        add(txtTurma);

        JLabel l4 = new JLabel("Email:");
        l4.setBounds(10, 110, 80, 20);
        add(l4);

        txtEmail.setBounds(100, 110, 150, 20);
        add(txtEmail);

        btnSalvar.setBounds(100, 150, 100, 30);
        add(btnSalvar);

        btnSalvar.addActionListener((ActionEvent e) -> {

            String nome = txtNome.getText();
            int idade = Integer.parseInt(txtIdade.getText());
            String turma = txtTurma.getText();
            String email = txtEmail.getText();

            AlunoDAO.insert(nome, idade, turma, email);

            carregarTabela(); // 👈 adicionar isto

            JOptionPane.showMessageDialog(this, "Aluno guardado!");
        });
        carregarTabela();
    }
    
    private void carregarTabela() {

        model.setRowCount(0);

        for (String[] row : AlunoDAO.getAll()) {
            model.addRow(row);
        }
    }
    
}
