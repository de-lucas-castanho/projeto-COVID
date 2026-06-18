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
import javax.swing.JButton;
import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.ParseException;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;

public class AlterarVacina extends JFrame {

	private JPanel contentPane;
	private JTextField txtNumRegistro;
	private JTextField txtVacina;
	private JTextField txtQtdDoses;
	private JTextField txtPeriodoDoses;
	private JButton btnPesquisar;
	private JButton btnAlterar;
	private JButton btnLimpar;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AlterarVacina frame = new AlterarVacina();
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
	public AlterarVacina() {
		setTitle("Alterar Vacina");
		setIconImage(Toolkit.getDefaultToolkit().getImage(TelaInicial.class.getResource("/icones/iconedatela.png")));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(425, 100, 1000, 800);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(60, 179, 113));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel contentPane_1 = new JPanel();
		contentPane_1.setLayout(null);
		contentPane_1.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane_1.setBackground(new Color(0, 128, 128));
		contentPane_1.setBounds(0, 0, 994, 771);
		contentPane.add(contentPane_1);
		
		JLabel lblNewLabel_1 = new JLabel("Vacina :");
		lblNewLabel_1.setForeground(new Color(0, 0, 0));
		lblNewLabel_1.setFont(new Font("Gadugi", Font.BOLD, 30));
		lblNewLabel_1.setBounds(342, 253, 113, 48);
		contentPane_1.add(lblNewLabel_1);
		
		JLabel lblNumRegistro = new JLabel("N\u00FAmero de Registro :");
		lblNumRegistro.setForeground(new Color(0, 0, 0));
		lblNumRegistro.setFont(new Font("Gadugi", Font.BOLD, 30));
		lblNumRegistro.setBounds(158, 201, 307, 41);
		contentPane_1.add(lblNumRegistro);
		
		btnPesquisar = new JButton("Pesquisar");
		btnPesquisar.setForeground(new Color(0, 0, 0));
		btnPesquisar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (txtNumRegistro.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Digite um numero de registro.");				
					}
				else {
				Vacina v = new Vacina();
				int numRegistro = Integer.parseInt(txtNumRegistro.getText());
				v.setNumeroRegistro(numRegistro);
				v.consultar();
				
				if (v.getNome() == null ||
						v.getNumeroRegistro()==0 ||
						v.getPeriodo() == 0 ||
						v.getQtdDoses() == 0) {
					
					if (v.getPeriodo()==0 && v.getQtdDoses() != 0) {
						txtVacina.setText(v.getNome());
						txtQtdDoses.setText(Integer.toString(v.getQtdDoses()));
						txtPeriodoDoses.setText(Integer.toString(v.getPeriodo()));
						txtNumRegistro.setEditable(false);
						txtVacina.setEditable(true);
						txtQtdDoses.setEditable(true);
						txtPeriodoDoses.setEditable(true);
						btnAlterar.setEnabled(true);
						btnPesquisar.setEnabled(false);
						btnLimpar.setEnabled(true);	
					} else {
					JOptionPane.showMessageDialog(null, "Vacina não encontrada. Digite um novo numero de registro.");
					txtNumRegistro.setText("");
					}
				} else {
					
				txtVacina.setText(v.getNome());
				txtQtdDoses.setText(Integer.toString(v.getQtdDoses()));
				txtPeriodoDoses.setText(Integer.toString(v.getPeriodo()));
				txtNumRegistro.setEditable(false);
				txtVacina.setEditable(true);
				txtQtdDoses.setEditable(true);
				txtPeriodoDoses.setEditable(true);
				btnAlterar.setEnabled(true);
				btnPesquisar.setEnabled(false);
				btnLimpar.setEnabled(true);
				
				}
			}
		}});
		btnPesquisar.setFont(new Font("Gadugi", Font.PLAIN, 18));
		btnPesquisar.setBackground(new Color(211, 211, 211));
		btnPesquisar.setBounds(739, 202, 144, 35);
		contentPane_1.add(btnPesquisar);
		
 		txtQtdDoses = new JTextField();
        txtQtdDoses.addKeyListener(new KeyAdapter() {
			
			public void keyTyped(KeyEvent e) {
				String caracteres="021";
				if(!caracteres.contains(e.getKeyChar()+"")){
				e.consume();
			}
			}
		});
		txtQtdDoses.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtQtdDoses.setColumns(10);
		txtQtdDoses.setBounds(465, 318, 229, 48);
		txtQtdDoses.setEditable(false);
		contentPane_1.add(txtQtdDoses);
		
		txtPeriodoDoses = new JTextField();
        txtPeriodoDoses.addKeyListener(new KeyAdapter() {
			
			public void keyTyped(KeyEvent e) {
				String caracteres="0987654321";
				if(!caracteres.contains(e.getKeyChar()+"")){
				e.consume();
			}
			}
		});
		txtPeriodoDoses.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtPeriodoDoses.setColumns(10);
		txtPeriodoDoses.setBounds(524, 386, 170, 48);
		txtPeriodoDoses.setEditable(false);
		contentPane_1.add(txtPeriodoDoses);
		
		JLabel lblPeriodoEntreDoses = new JLabel("Per\u00EDodo entre doses :");
		lblPeriodoEntreDoses.setForeground(new Color(0, 0, 0));
		lblPeriodoEntreDoses.setBounds(217, 387, 297, 41);
		contentPane_1.add(lblPeriodoEntreDoses);
		lblPeriodoEntreDoses.setFont(new Font("Gadugi", Font.BOLD, 30));
		
		JLabel lblQtdDeDoses = new JLabel("Qtd. de doses :");
		lblQtdDeDoses.setForeground(new Color(0, 0, 0));
		lblQtdDeDoses.setBounds(245, 314, 210, 48);
		contentPane_1.add(lblQtdDeDoses);
		lblQtdDeDoses.setFont(new Font("Gadugi", Font.BOLD, 30));
		
		JButton btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrudVacina a = new CrudVacina();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(AlterarVacina.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane_1.add(btnVoltar);
		
		btnLimpar = new JButton("Limpar");
		btnLimpar.setForeground(new Color(0, 0, 0));
		btnLimpar.setBackground(new Color(211, 211, 211));
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVacina.setText("");
				txtQtdDoses.setText("");
				txtPeriodoDoses.setText("");
				txtNumRegistro.setText("");
				txtNumRegistro.setEditable(true);
				btnPesquisar.setEnabled(true);
				txtVacina.setEditable(false);
				txtQtdDoses.setEditable(false);
				txtPeriodoDoses.setEditable(false);
				btnAlterar.setEnabled(false);
				btnLimpar.setEnabled(false);
			}
		});
		btnLimpar.setEnabled(false);
		btnLimpar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnLimpar.setBounds(550, 491, 144, 68);
		contentPane_1.add(btnLimpar);
		
		btnAlterar = new JButton("Alterar");
		btnAlterar.setBounds(288, 491, 210, 68);
		contentPane_1.add(btnAlterar);
		btnAlterar.setForeground(new Color(0, 0, 0));
		btnAlterar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String nome = txtVacina.getText();
				String qtdDoses = txtQtdDoses.getText();
				String periodo = txtPeriodoDoses.getText();
				int numRegistro = Integer.parseInt(txtNumRegistro.getText());
				JOptionPane.showMessageDialog(null, "Vacina alterada.");
				Vacina v = new Vacina();
				v.setNumeroRegistro(numRegistro);
				v.setNome(nome);
				v.setQtdDoses(Integer.parseInt(qtdDoses));
				v.setPeriodo(Integer.parseInt(periodo));
				v.atualizar();
				txtVacina.setEditable(false);
				txtQtdDoses.setEditable(false);
				txtPeriodoDoses.setEditable(false);
				btnAlterar.setEnabled(false);
				txtVacina.setText("");
				txtQtdDoses.setText("");
				txtPeriodoDoses.setText("");
				txtNumRegistro.setText("");
				txtNumRegistro.setEditable(true);
				btnPesquisar.setEnabled(true);
				btnLimpar.setEnabled(false);
				
			}
		});
		btnAlterar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnAlterar.setBackground(new Color(211, 211, 211));
		btnAlterar.setEnabled(false);
		
		txtNumRegistro = new JTextField();
		txtNumRegistro.setBounds(465, 194, 229, 48);
		contentPane_1.add(txtNumRegistro);
		txtNumRegistro.addKeyListener(new KeyAdapter() {
			
			public void keyTyped(KeyEvent e) {
				String caracteres="0987654321";
				if(!caracteres.contains(e.getKeyChar()+"")){
				e.consume();
			}
			}
		});
		txtNumRegistro.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtNumRegistro.setColumns(10);
		
		txtVacina = new JTextField();
		txtVacina.setBounds(465, 256, 229, 48);
		contentPane_1.add(txtVacina);
		txtVacina.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtVacina.setColumns(10);
		txtVacina.setEditable(false);
		
		JLabel lblDoses = new JLabel("Doses.");
		lblDoses.setForeground(Color.BLACK);
		lblDoses.setFont(new Font("Gadugi", Font.BOLD, 30));
		lblDoses.setBounds(725, 323, 98, 31);
		contentPane_1.add(lblDoses);
		
		JLabel lblDias = new JLabel("Dias.");
		lblDias.setForeground(Color.BLACK);
		lblDias.setFont(new Font("Gadugi", Font.BOLD, 30));
		lblDias.setBounds(728, 391, 68, 31);
		contentPane_1.add(lblDias);
	
}
}