package telas;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.text.MaskFormatter;

import controle.Cidadao;
import controle.Vacina;

import java.awt.Color;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.ParseException;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;

public class CadastrarVacina extends JFrame {

	private JPanel contentPane;
	private JTextField txtPeriodo;
	private JTextField txtNome;
	private JTextField txtQtdDeDoses;
	private JTextField txtNumRegistro;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CadastrarVacina frame = new CadastrarVacina();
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
	public CadastrarVacina() {
		setTitle("Cadastrar Vacina");
		setIconImage(Toolkit.getDefaultToolkit().getImage(TelaInicial.class.getResource("/icones/iconedatela.png")));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(425, 100, 1000, 800);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		JLabel lblNome = new JLabel("Nome da Vacina :");
		lblNome.setForeground(new Color(0, 0, 0));
		lblNome.setBounds(226, 186, 249, 39);
		lblNome.setFont(new Font("Gadugi", Font.BOLD, 30));
		
		JLabel lblQtdDeDoses = new JLabel("Quantidade de doses :");
		lblQtdDeDoses.setForeground(new Color(0, 0, 0));
		lblQtdDeDoses.setBounds(226, 255, 325, 39);
		lblQtdDeDoses.setFont(new Font("Gadugi", Font.BOLD, 30));
		
		JLabel lblPeriodo = new JLabel("Per\u00EDodo entre doses :");
		lblPeriodo.setForeground(new Color(0, 0, 0));
		lblPeriodo.setBounds(228, 323, 306, 34);
		lblPeriodo.setFont(new Font("Gadugi", Font.BOLD, 30));
				
		txtPeriodo = new JTextField();
		txtPeriodo.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				String caracteres="0987654321";
                if(!caracteres.contains(e.getKeyChar()+"")){
                e.consume();
            }
			}
		});
		txtPeriodo.setHorizontalAlignment(SwingConstants.LEFT);
		txtPeriodo.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtPeriodo.setBounds(588, 322, 132, 44);
		txtPeriodo.setColumns(10);
		
		JButton btnAdicionar = new JButton("Adicionar");
		btnAdicionar.setForeground(new Color(0, 0, 0));
		btnAdicionar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (txtNumRegistro.getText().isEmpty() || 
						txtPeriodo.getText().isEmpty() ||
						txtNome.getText().isEmpty() ||
						txtQtdDeDoses.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Dados incorretos e/ou faltantes.");
				}
				else {
				String nome = txtNome.getText();
				String qtddoses = txtQtdDeDoses.getText();
				int periodo = Integer.parseInt(txtPeriodo.getText());
				int numRegistro = Integer.parseInt(txtNumRegistro.getText());
				Vacina v = new Vacina();
				v.setNome(nome);
				v.setQtdDoses(Integer.parseInt(qtddoses));
				v.setPeriodo(periodo);;
				v.setNumeroRegistro(numRegistro);
				v.inserir();
				JOptionPane.showMessageDialog(null, "Vacina Cadastrada.");
				txtNumRegistro.setText("");
				txtPeriodo.setText("");
				txtNome.setText("");
				txtQtdDeDoses.setText("");
			}
		}});
		btnAdicionar.setBounds(368, 506, 238, 68);
		btnAdicionar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnAdicionar.setBackground(new Color(211, 211, 211));
		contentPane.setLayout(null);
		contentPane.add(btnAdicionar);
		contentPane.add(lblPeriodo);
		contentPane.add(txtPeriodo);
		contentPane.add(lblQtdDeDoses);
		contentPane.add(lblNome);
		
		txtNome = new JTextField();
		txtNome.setForeground(new Color(0, 0, 0));
		txtNome.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtNome.setBounds(492, 181, 228, 44);
		contentPane.add(txtNome);
		txtNome.setColumns(10);
		
		txtQtdDeDoses = new JTextField();
		txtQtdDeDoses.addKeyListener(new KeyAdapter() {
			
			public void keyTyped(KeyEvent e) {
				String caracteres="21";
				if(!caracteres.contains(e.getKeyChar()+"")){
				e.consume();
			}
			}
		});
		txtQtdDeDoses.setHorizontalAlignment(SwingConstants.LEFT);
		txtQtdDeDoses.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtQtdDeDoses.setBounds(588, 256, 132, 44);
		contentPane.add(txtQtdDeDoses);
		txtQtdDeDoses.setColumns(10);
		
		JLabel lblNumRegistro = new JLabel("N\u00FAmero de Registro :");
		lblNumRegistro.setForeground(Color.BLACK);
		lblNumRegistro.setFont(new Font("Gadugi", Font.BOLD, 30));
		lblNumRegistro.setBounds(228, 385, 306, 44);
		contentPane.add(lblNumRegistro);
		
		txtNumRegistro = new JTextField();
		txtNumRegistro.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {
				String caracteres="0987654321";
                if(!caracteres.contains(e.getKeyChar()+"")){
                e.consume();
            }
			}
		});
		txtNumRegistro.setHorizontalAlignment(SwingConstants.LEFT);
		txtNumRegistro.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtNumRegistro.setColumns(10);
		txtNumRegistro.setBounds(588, 389, 132, 44);
		contentPane.add(txtNumRegistro);
		
		JButton btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrudVacina a = new CrudVacina();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(CadastrarVacina.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane.add(btnVoltar);
		
		JLabel lblDoses = new JLabel("Doses.");
		lblDoses.setForeground(Color.BLACK);
		lblDoses.setFont(new Font("Gadugi", Font.BOLD, 30));
		lblDoses.setBounds(742, 259, 98, 31);
		contentPane.add(lblDoses);
		
		JLabel lblDias = new JLabel("Dias.");
		lblDias.setForeground(Color.BLACK);
		lblDias.setFont(new Font("Gadugi", Font.BOLD, 30));
		lblDias.setBounds(742, 325, 68, 31);
		contentPane.add(lblDias);
	}
}
