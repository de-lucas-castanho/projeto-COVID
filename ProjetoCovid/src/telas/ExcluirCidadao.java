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

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.ParseException;

public class ExcluirCidadao extends JFrame {

	private JPanel contentPane;
	private JTextField txtCpf;
	private JButton btnVoltar;
	private MaskFormatter mascaraCpf;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ExcluirCidadao frame = new ExcluirCidadao();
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
	public ExcluirCidadao() {
		setTitle("Excluir Cidadão");
		setIconImage(Toolkit.getDefaultToolkit().getImage(TelaInicial.class.getResource("/icones/iconedatela.png")));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(425, 100, 1000, 800);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblCpf = new JLabel("CPF do Cidad\u00E3o:");
		lblCpf.setForeground(new Color(0, 0, 0));
		lblCpf.setFont(new Font("Gadugi", Font.BOLD, 24));
		lblCpf.setBounds(235, 247, 205, 65);
		contentPane.add(lblCpf);
		
		try {
			mascaraCpf = new MaskFormatter("###########");
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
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
		txtCpf.setFont(new Font("Gadugi", Font.BOLD, 26));
		txtCpf.setBounds(450, 251, 308, 65);
		contentPane.add(txtCpf);
		txtCpf.setColumns(10);
		
		JButton btnExcluir = new JButton("Excluir Cadastro");
		btnExcluir.setForeground(new Color(0, 0, 0));
		btnExcluir.setBackground(new Color(211, 211, 211));
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if (txtCpf.getText().isBlank()) {
					JOptionPane.showMessageDialog(null, "Digite um CPF.");
				}
				else {
								
				String cpf = txtCpf.getText();
				Cidadao c = new Cidadao();
				c.setCpf(cpf);
				c.apagar();
				txtCpf.setText("");
				
				}
			}
		});
		btnExcluir.setFont(new Font("Gadugi", Font.BOLD, 24));
		btnExcluir.setBounds(344, 368, 243, 86);
		contentPane.add(btnExcluir);
		
		btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrudCidadao a = new CrudCidadao();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(ExcluirCidadao.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane.add(btnVoltar);
	}
}
