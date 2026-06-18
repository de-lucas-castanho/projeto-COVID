package telas;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.text.MaskFormatter;

import controle.Cidadao;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.DropMode;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class CadastrarCidadao extends JFrame {

	private JPanel contentPane;
	private JTextField txtNome;
	private JTextField txtDtNascimento;
	private JTextField txtCpf;
	private JTextField txtEndereco;
	private JTextField txtTelefone;
	private JTextField txtEmail;
	private JButton btnCadastrar;
	private JButton btnVoltar;
	private MaskFormatter mascaraData;
	private MaskFormatter mascaraTelefone;
	private MaskFormatter mascaraCpf;
	
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CadastrarCidadao frame = new CadastrarCidadao();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public CadastrarCidadao() {
		setTitle("Cadastrar Cidadão");
		setIconImage(Toolkit.getDefaultToolkit().getImage(TelaInicial.class.getResource("/icones/iconedatela.png")));
		setBackground(Color.WHITE);
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(425, 100, 1000, 800);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNome = new JLabel("Nome :");
		lblNome.setForeground(new Color(0, 0, 0));
		lblNome.setFont(new Font("Gadugi", Font.PLAIN, 24));
		lblNome.setBounds(239, 83, 83, 35);
		contentPane.add(lblNome);
		
		txtNome = new JTextField();
		txtNome.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
					String caracteres="0987654321";
					if(caracteres.contains(e.getKeyChar()+"")){
					e.consume();
		}
		}
		});
		txtNome.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtNome.setBounds(332, 77, 368, 48);
		contentPane.add(txtNome);
		txtNome.setColumns(10);
		
		JLabel lblDtNascimento = new JLabel("Data de Nascimento : ");
		lblDtNascimento.setForeground(new Color(0, 0, 0));
		lblDtNascimento.setFont(new Font("Gadugi", Font.PLAIN, 24));
		lblDtNascimento.setBounds(225, 155, 252, 30);
		contentPane.add(lblDtNascimento);
		
		JLabel lblCpf = new JLabel("CPF :");
		lblCpf.setForeground(new Color(0, 0, 0));
		lblCpf.setFont(new Font("Gadugi", Font.PLAIN, 24));
		lblCpf.setBounds(254, 227, 68, 26);
		contentPane.add(lblCpf);
		
		JLabel lblEndereco = new JLabel("Endere\u00E7o :");
		lblEndereco.setForeground(new Color(0, 0, 0));
		lblEndereco.setFont(new Font("Gadugi", Font.PLAIN, 24));
		lblEndereco.setBounds(200, 295, 122, 35);
		contentPane.add(lblEndereco);
		
		JLabel lblTelefone = new JLabel("Telefone :");
		lblTelefone.setForeground(new Color(0, 0, 0));
		lblTelefone.setFont(new Font("Gadugi", Font.PLAIN, 24));
		lblTelefone.setBounds(200, 366, 124, 30);
		contentPane.add(lblTelefone);
		
		JLabel lblEmail = new JLabel("Email :");
		lblEmail.setForeground(new Color(0, 0, 0));
		lblEmail.setFont(new Font("Gadugi", Font.PLAIN, 24));
		lblEmail.setBounds(239, 437, 89, 30);
		contentPane.add(lblEmail);
		
		
		try {
			mascaraData = new MaskFormatter("##/##/####");
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		mascaraData.setPlaceholderCharacter('_');
		txtDtNascimento = new JFormattedTextField(mascaraData); 
		txtDtNascimento.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtDtNascimento.setColumns(10);
		txtDtNascimento.setBounds(479, 149, 221, 48);
		contentPane.add(txtDtNascimento);
		
		try {
			mascaraCpf = new MaskFormatter("###########");
		} catch (ParseException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}
		txtCpf = new JFormattedTextField(mascaraCpf);
		txtCpf.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				String caracteres="0987654321";
				if(!caracteres.contains(e.getKeyChar()+"")){
				e.consume();
			}
			}
		});
		txtCpf.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtCpf.setColumns(10);
		txtCpf.setBounds(332, 220, 368, 48);
		contentPane.add(txtCpf);
		
		txtEndereco = new JTextField();
		txtEndereco.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtEndereco.setColumns(10);
		txtEndereco.setBounds(332, 292, 368, 48);
		contentPane.add(txtEndereco);
		
		
		try {
			mascaraTelefone = new MaskFormatter("(##)#####-####");
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		mascaraTelefone.setPlaceholderCharacter('_');
		txtTelefone = new JFormattedTextField(mascaraTelefone);
		txtTelefone.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtTelefone.setColumns(10);
		txtTelefone.setBounds(332, 360, 368, 48);
		contentPane.add(txtTelefone);
		
		txtEmail = new JTextField();
		txtEmail.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtEmail.setColumns(10);
		txtEmail.setBounds(332, 431, 368, 48);
		contentPane.add(txtEmail);
		
		btnCadastrar = new JButton("Cadastrar Cidad\u00E3o");
		btnCadastrar.setForeground(new Color(0, 0, 0));
		btnCadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nome = txtNome.getText();
				String dtNascimento = txtDtNascimento.getText();
				String cpf = txtCpf.getText();
				String endereco = txtEndereco.getText();
				String telefone = txtTelefone.getText();
				String email = txtEmail.getText();
				Cidadao p = new Cidadao();
				
				if (txtNome.getText().isEmpty() ||
						txtDtNascimento.getText().isEmpty() ||
						txtCpf.getText().isEmpty() ||
						txtEndereco.getText().isEmpty() ||
						txtTelefone.getText().isEmpty() ||
						txtEmail.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null,"Dados incorretos e/ou faltantes.");
				}
				
				else {
					p.setNome(nome);
					p.setDtNascimento(dtNascimento);
					p.setCpf(cpf);
					p.setEndereco(endereco);
					p.setTelefone(telefone);
					p.setEmail(email);
					p.inserir();
					JOptionPane.showMessageDialog(null, "Cidadão Cadastrado!");
					txtNome.setText("");
					txtDtNascimento.setText("");
					txtCpf.setText("");
					txtEndereco.setText("");
					txtTelefone.setText("");
					txtEmail.setText("");
				}
			}
		});
		btnCadastrar.setBackground(new Color(211, 211, 211));
		btnCadastrar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnCadastrar.setBounds(375, 542, 238, 68);
		contentPane.add(btnCadastrar);
		
		btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrudCidadao a = new CrudCidadao();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(CadastrarCidadao.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane.add(btnVoltar);
		
	}
}