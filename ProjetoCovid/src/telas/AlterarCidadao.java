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
import java.sql.Date;
import java.text.ParseException;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class AlterarCidadao extends JFrame {

	private JPanel contentPane;
	private JTextField txtNome;
	private JTextField txtDtNascimento;
	private JTextField txtCpf;
	private JTextField txtEndereco;
	private JTextField txtTelefone;
	private JTextField txtEmail;
	private JButton btnAlterar;
	private JButton btnPesquisar;
	private JButton btnVoltar;
	private MaskFormatter mascaraData;
	private MaskFormatter mascaraTelefone;
	private MaskFormatter mascaraCpf;
	private JButton btnLimpar;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AlterarCidadao frame = new AlterarCidadao();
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
	public AlterarCidadao() {
		setTitle("Alterar Cidadão");
		setIconImage(Toolkit.getDefaultToolkit().getImage(TelaInicial.class.getResource("/icones/iconedatela.png")));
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
		lblNome.setBounds(239, 157, 83, 35);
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
		txtNome.setEditable(false);
		txtNome.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtNome.setBounds(332, 151, 368, 48);
		contentPane.add(txtNome);
		txtNome.setColumns(10);
		
		JLabel lblDtNascimento = new JLabel("Data de Nascimento : ");
		lblDtNascimento.setForeground(new Color(0, 0, 0));
		lblDtNascimento.setFont(new Font("Gadugi", Font.PLAIN, 24));
		lblDtNascimento.setBounds(231, 229, 238, 30);
		contentPane.add(lblDtNascimento);
		
		JLabel lblCpf = new JLabel("CPF :");
		lblCpf.setForeground(new Color(0, 0, 0));
		lblCpf.setFont(new Font("Gadugi", Font.PLAIN, 24));
		lblCpf.setBounds(254, 88, 68, 26);
		contentPane.add(lblCpf);
		
		JLabel lblEndereco = new JLabel("Endere\u00E7o :");
		lblEndereco.setForeground(new Color(0, 0, 0));
		lblEndereco.setFont(new Font("Gadugi", Font.PLAIN, 24));
		lblEndereco.setBounds(200, 295, 122, 35);
		contentPane.add(lblEndereco);
		
		JLabel lblTelefone = new JLabel("Telefone :");
		lblTelefone.setForeground(new Color(0, 0, 0));
		lblTelefone.setFont(new Font("Gadugi", Font.PLAIN, 24));
		lblTelefone.setBounds(213, 365, 112, 30);
		contentPane.add(lblTelefone);
		
		JLabel lblEmail = new JLabel("Email :");
		lblEmail.setForeground(new Color(0, 0, 0));
		lblEmail.setFont(new Font("Gadugi", Font.PLAIN, 24));
		lblEmail.setBounds(248, 436, 74, 30);
		contentPane.add(lblEmail);
		
		try {
			mascaraData = new MaskFormatter("##/##/####");
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		mascaraData.setPlaceholderCharacter('_');
		txtDtNascimento = new JFormattedTextField(mascaraData);
		txtDtNascimento.setEditable(false);
		txtDtNascimento.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtDtNascimento.setColumns(10);
		txtDtNascimento.setBounds(479, 221, 221, 48);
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
		txtCpf.setBounds(332, 78, 368, 48);
		contentPane.add(txtCpf);
		
		txtEndereco = new JTextField();
		txtEndereco.setEditable(false);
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
		txtTelefone.setEditable(false);
		txtTelefone.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtTelefone.setColumns(10);
		txtTelefone.setBounds(332, 360, 368, 48);
		contentPane.add(txtTelefone);
		
		txtEmail = new JTextField();
		txtEmail.setEditable(false);
		txtEmail.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtEmail.setColumns(10);
		txtEmail.setBounds(332, 431, 368, 48);
		contentPane.add(txtEmail);
		
		btnAlterar = new JButton("Alterar Cidad\u00E3o");
		btnAlterar.setEnabled(false);
		btnAlterar.setForeground(new Color(0, 0, 0));
		btnAlterar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if (txtCpf.getText().isBlank()) {
					JOptionPane.showMessageDialog(null, "Digite um CPF.");				
					}
				
				else {
				String nome = txtNome.getText();
				String dtNascimento = txtDtNascimento.getText();
				String cpf = txtCpf.getText();
				String endereco = txtEndereco.getText();
				String telefone = txtTelefone.getText();
				String email = txtEmail.getText();
				Cidadao p = new Cidadao();
				p.setNome(nome);
				p.setDtNascimento(dtNascimento);
				p.setCpf(cpf);
				p.setEndereco(endereco);
				p.setTelefone(telefone);
				p.setEmail(email);
				p.atualizar();
				JOptionPane.showMessageDialog(null, "Cidadão alterado.");
				txtNome.setText("");
				txtDtNascimento.setText("");
				txtCpf.setText("");
				txtEndereco.setText("");
				txtTelefone.setText("");
				txtEmail.setText("");
				txtNome.setEditable(false);
				txtDtNascimento.setEditable(false);
				txtEndereco.setEditable(false);
				txtTelefone.setEditable(false);
				txtEmail.setEditable(false);	
				btnAlterar.setEnabled(false);
				btnLimpar.setEnabled(false);
				btnPesquisar.setEnabled(true);
				txtCpf.setEditable(true);
				
				}
			}
		});
		btnAlterar.setBackground(new Color(211, 211, 211));
		btnAlterar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnAlterar.setBounds(254, 541, 238, 68);
		contentPane.add(btnAlterar);
		
		btnPesquisar = new JButton("Pesquisar");
		btnPesquisar.setForeground(new Color(0, 0, 0));
		btnPesquisar.addActionListener(new ActionListener() { 
			public void actionPerformed(ActionEvent e) {
				
				if (txtCpf.getText().isBlank()) {
					JOptionPane.showMessageDialog(null, "Digite um CPF.");				
					}
				else {
					
				Cidadao p = new Cidadao();
				String cpf = txtCpf.getText();
				p.setCpf(cpf);
				p.consultar();
				if (p.getNome()==null ||
						p.getDtNascimentoFormatado()==null ||
						p.getCpf()==null ||
						p.getEndereco()==null ||
						p.getTelefone()==null ||
						p.getEmail()==null) {
					txtCpf.setText("");
					JOptionPane.showMessageDialog(null, "Cidadão não foi encontrado. Digite um novo CPF.");
				} else {
				
				txtNome.setText(p.getNome());
				if (txtNome.getText().isEmpty()) {
					txtDtNascimento.setText("");
				} else {
					txtDtNascimento.setText(p.getDtNascimentoFormatado());
				}
				txtCpf.setText(p.getCpf());
				txtEndereco.setText(p.getEndereco());
				txtTelefone.setText(p.getTelefone());
				txtEmail.setText(p.getEmail());
				txtNome.setEditable(true);
				txtDtNascimento.setEditable(true);
				txtCpf.setEditable(true);
				txtEndereco.setEditable(true);
				txtTelefone.setEditable(true);
				txtEmail.setEditable(true);	
				btnAlterar.setEnabled(true);
				btnLimpar.setEnabled(true);
				btnPesquisar.setEnabled(false);
				txtCpf.setEditable(false);
					}
				}
			}
		});
		btnPesquisar.setBackground(new Color(211, 211, 211));
		btnPesquisar.setFont(new Font("Gadugi", Font.PLAIN, 18));
		btnPesquisar.setBounds(754, 88, 144, 35);
		contentPane.add(btnPesquisar);
		
		btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrudCidadao a = new CrudCidadao();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(AlterarCidadao.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane.add(btnVoltar);
		
		btnLimpar = new JButton("Limpar");
		btnLimpar.setForeground(Color.BLACK);
		btnLimpar.setBackground(new Color(211, 211, 211));
		btnLimpar.setEnabled(false);
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtNome.setText("");
				txtDtNascimento.setText("");
				txtCpf.setText("");
				txtEndereco.setText("");
				txtTelefone.setText("");
				txtEmail.setText("");
				btnAlterar.setEnabled(false);
				btnLimpar.setEnabled(false);
				txtNome.setEditable(false);
				txtDtNascimento.setEditable(false);
				txtEndereco.setEditable(false);
				txtTelefone.setEditable(false);
				txtEmail.setEditable(false);	
				btnAlterar.setEnabled(false);
				btnLimpar.setEnabled(false);
				btnPesquisar.setEnabled(true);
				txtCpf.setEditable(true);
			}
		});
		btnLimpar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnLimpar.setBounds(568, 541, 132, 68);
		contentPane.add(btnLimpar);
	}
}
