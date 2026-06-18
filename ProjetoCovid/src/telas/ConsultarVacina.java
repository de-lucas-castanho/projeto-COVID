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
import javax.swing.JButton;
import javax.swing.JFormattedTextField;

import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.ParseException;

public class ConsultarVacina extends JFrame {

	private JPanel contentPane;
	private JTextField txtNumRegistro;
	private JTextField txtVacina;
	private JTextField txtQtdDoses;
	private JTextField txtPeriodoDoses;
	private JButton btnLimpar;
	private JButton btnConsultarVacina;
	private JLabel lblDoses;
	private JLabel lblDias;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ConsultarVacina frame = new ConsultarVacina();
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
	public ConsultarVacina() {
		setTitle("Consultar Vacina");
		setIconImage(Toolkit.getDefaultToolkit().getImage(TelaInicial.class.getResource("/icones/iconedatela.png")));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(425, 100, 1000, 800);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNumRegistro = new JLabel("N\u00FAmero de Registro :");
		lblNumRegistro.setForeground(new Color(0, 0, 0));
		lblNumRegistro.setFont(new Font("Gadugi", Font.BOLD, 30));
		lblNumRegistro.setBounds(264, 200, 303, 41);
		contentPane.add(lblNumRegistro);
		
		JLabel lblNewLabel = new JLabel("Vacina :");
		lblNewLabel.setForeground(new Color(0, 0, 0));
		lblNewLabel.setFont(new Font("Gadugi", Font.BOLD, 30));
		lblNewLabel.setBounds(264, 269, 113, 48);
		contentPane.add(lblNewLabel);
		
		JLabel lblQtdDeDoses = new JLabel("Quantidade de doses :");
		lblQtdDeDoses.setForeground(new Color(0, 0, 0));
		lblQtdDeDoses.setFont(new Font("Gadugi", Font.BOLD, 30));
		lblQtdDeDoses.setBounds(264, 343, 320, 48);
		contentPane.add(lblQtdDeDoses);
		
		JLabel lblPerodoEntreDoses = new JLabel("Per\u00EDodo entre doses :");
		lblPerodoEntreDoses.setForeground(new Color(0, 0, 0));
		lblPerodoEntreDoses.setFont(new Font("Gadugi", Font.BOLD, 30));
		lblPerodoEntreDoses.setBounds(264, 420, 303, 41);
		contentPane.add(lblPerodoEntreDoses);
		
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
		txtNumRegistro.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtNumRegistro.setColumns(10);
		txtNumRegistro.setBounds(573, 199, 125, 48);
		contentPane.add(txtNumRegistro);
		
		txtVacina = new JTextField();
		txtVacina.setEditable(false);
		txtVacina.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtVacina.setColumns(10);
		txtVacina.setBounds(426, 272, 272, 48);
		contentPane.add(txtVacina);
		
		txtQtdDoses = new JTextField();
		txtQtdDoses.setEditable(false);
		txtQtdDoses.setHorizontalAlignment(SwingConstants.LEFT);
		txtQtdDoses.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtQtdDoses.setColumns(10);
		txtQtdDoses.setBounds(602, 346, 96, 48);
		contentPane.add(txtQtdDoses);
		
		txtPeriodoDoses = new JTextField();
		txtPeriodoDoses.setEditable(false);
		txtPeriodoDoses.setHorizontalAlignment(SwingConstants.LEFT);
		txtPeriodoDoses.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtPeriodoDoses.setColumns(10);
		txtPeriodoDoses.setBounds(602, 419, 96, 48);
		contentPane.add(txtPeriodoDoses);
		
		btnLimpar = new JButton("Limpar");
		btnLimpar.setBackground(new Color(211, 211, 211));
		btnLimpar.setEnabled(false);
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtVacina.setText("");
				txtQtdDoses.setText("");
				txtPeriodoDoses.setText("");
				txtNumRegistro.setText("");
				txtNumRegistro.setEditable(true);
				btnLimpar.setEnabled(false);
				btnConsultarVacina.setEnabled(true);
			}
		});
		btnLimpar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnLimpar.setBounds(556, 525, 142, 68);
		contentPane.add(btnLimpar);
		
		btnConsultarVacina = new JButton("Consultar Vacina");
		btnConsultarVacina.setForeground(new Color(0, 0, 0));
		btnConsultarVacina.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if (txtNumRegistro.getText().isBlank()) {
					JOptionPane.showMessageDialog(null, "Digite um número de registro.");
				} else {
				
				Vacina v = new Vacina();
				int numRegistro = Integer.parseInt(txtNumRegistro.getText());
				v.setNumeroRegistro(numRegistro);
				v.consultar();
				
				if (v.getNome()==null ||
						v.getNumeroRegistro()==0 ||
						v.getPeriodo()==0 || 
						v.getQtdDoses() ==0) {
					
					if (v.getPeriodo()==0 && v.getQtdDoses() != 0) {
						txtVacina.setText(v.getNome());
						txtQtdDoses.setText(Integer.toString(v.getQtdDoses()));
						txtPeriodoDoses.setText(Integer.toString(v.getPeriodo()));
						txtNumRegistro.setEditable(false);
						btnLimpar.setEnabled(true);
						btnConsultarVacina.setEnabled(false);
						btnLimpar.setEnabled(true);
					
					} else {
						txtNumRegistro.setText("");
						JOptionPane.showMessageDialog(null, "Vacina não encontrada. Digite um novo número de registro.");
						
					}
				} else {
					txtVacina.setText(v.getNome());
					txtQtdDoses.setText(Integer.toString(v.getQtdDoses()));
					txtPeriodoDoses.setText(Integer.toString(v.getPeriodo()));
					txtNumRegistro.setEditable(false);
					btnLimpar.setEnabled(true);
					btnConsultarVacina.setEnabled(false);
					btnLimpar.setEnabled(true);
				}
				}
			}
		});
		btnConsultarVacina.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnConsultarVacina.setBackground(new Color(211, 211, 211));
		btnConsultarVacina.setBounds(264, 525, 238, 68);
		contentPane.add(btnConsultarVacina);
		
		JButton btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrudVacina a = new CrudVacina();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(ConsultarVacina.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane.add(btnVoltar);
		
		JButton button = new JButton("New button");
		button.setBounds(651, 512, 0, -2);
		contentPane.add(button);
		
		lblDoses = new JLabel("Doses.");
		lblDoses.setForeground(Color.BLACK);
		lblDoses.setFont(new Font("Gadugi", Font.BOLD, 30));
		lblDoses.setBounds(724, 352, 98, 31);
		contentPane.add(lblDoses);
		
		lblDias = new JLabel("Dias.");
		lblDias.setForeground(Color.BLACK);
		lblDias.setFont(new Font("Gadugi", Font.BOLD, 30));
		lblDias.setBounds(724, 425, 68, 31);
		contentPane.add(lblDias);
		
		
	}
}