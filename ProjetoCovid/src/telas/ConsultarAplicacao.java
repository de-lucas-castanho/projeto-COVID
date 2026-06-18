package telas;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.text.MaskFormatter;

import controle.CarteiraVacinacao;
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
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import javax.swing.JCheckBox;

public class ConsultarAplicacao extends JFrame {

	private JPanel contentPane;
	private JTextField txtCPF;
	private JTextField txtNumRegistro;
	private JTextField txtPrimeiraDose;
	private JTextField txtSegundaDose;
	private int idCidadao=0;
	private int idvacina=0;
	private MaskFormatter mascaraDataP;
	private MaskFormatter mascaraDataS;
	private MaskFormatter mascaraCpf;
	private JButton btnLimpar;
	private LocalDate primeiraDose;
	private LocalDate segundaDose;
	DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	public void setPrimeiraDoseFormatado(String d) {
		 primeiraDose = LocalDate.parse(d, formato);
	}
	
	public void setSegundaDose(java.sql.Date d){
		 segundaDose = d.toLocalDate();
		 }
	
	public String getSegundaDoseFormatado(){
		 return formato.format(segundaDose);
		 }
	
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ConsultarAplicacao frame = new ConsultarAplicacao();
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
	public ConsultarAplicacao() {
		setTitle("Consultar Aplicação");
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
		
		JLabel lblNumRegistro = new JLabel("N\u00FAmero de Registro da Vacina :");
		lblNumRegistro.setForeground(new Color(0, 0, 0));
		lblNumRegistro.setFont(new Font("Gadugi", Font.BOLD, 24));
		lblNumRegistro.setBounds(491, 158, 364, 48);
		contentPane_1.add(lblNumRegistro);
		
		JLabel lblCPF = new JLabel("CPF do Cidad\u00E3o :");
		lblCPF.setForeground(new Color(0, 0, 0));
		lblCPF.setFont(new Font("Gadugi", Font.BOLD, 26));
		lblCPF.setBounds(39, 161, 238, 41);
		contentPane_1.add(lblCPF);
		
		try {
			mascaraDataP = new MaskFormatter("##/##/####");
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		mascaraDataP.setPlaceholderCharacter('_');
		txtPrimeiraDose = new JFormattedTextField(mascaraDataP);
		txtPrimeiraDose.setEditable(false);
		txtPrimeiraDose.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtPrimeiraDose.setColumns(10);
		txtPrimeiraDose.setBounds(341, 448, 139, 48);
		contentPane_1.add(txtPrimeiraDose);
		
		try {
			mascaraDataS = new MaskFormatter("##/##/####");
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		mascaraDataS.setPlaceholderCharacter('_');
		txtSegundaDose = new JFormattedTextField(mascaraDataS);
		txtSegundaDose.setEditable(false);
		txtSegundaDose.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtSegundaDose.setColumns(10);
		txtSegundaDose.setBounds(825, 448, 139, 48);
		contentPane_1.add(txtSegundaDose);
		
		JCheckBox caixaSegundaDose = new JCheckBox("2\u00B0 dose aplicada");
		caixaSegundaDose.setEnabled(false);
		caixaSegundaDose.setFont(new Font("Gadugi", Font.BOLD, 15));
		caixaSegundaDose.setBounds(825, 381, 139, 23);
		contentPane_1.add(caixaSegundaDose);
		
		JLabel lblNomeDoCidadao = new JLabel("Nome do cidad\u00E3o :");
		lblNomeDoCidadao.setForeground(Color.BLACK);
		lblNomeDoCidadao.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblNomeDoCidadao.setBounds(61, 253, 160, 30);
		contentPane_1.add(lblNomeDoCidadao);
		
		JLabel lblNome = new JLabel("");
		lblNome.setForeground(Color.BLACK);
		lblNome.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblNome.setBackground(Color.BLACK);
		lblNome.setBounds(249, 253, 231, 30);
		contentPane_1.add(lblNome);
		
		JLabel lblTelefoneDoCidadao = new JLabel("Telefone do cidad\u00E3o :");
		lblTelefoneDoCidadao.setForeground(Color.BLACK);
		lblTelefoneDoCidadao.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblTelefoneDoCidadao.setBounds(61, 314, 184, 30);
		contentPane_1.add(lblTelefoneDoCidadao);
		
		JLabel lblTelefone = new JLabel("");
		lblTelefone.setForeground(Color.BLACK);
		lblTelefone.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblTelefone.setBackground(Color.WHITE);
		lblTelefone.setBounds(264, 314, 231, 30);
		contentPane_1.add(lblTelefone);
		
		JLabel lblEnderecoDoCidadao = new JLabel("Endere\u00E7o do cidad\u00E3o :");
		lblEnderecoDoCidadao.setForeground(Color.BLACK);
		lblEnderecoDoCidadao.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblEnderecoDoCidadao.setBounds(61, 377, 195, 30);
		contentPane_1.add(lblEnderecoDoCidadao);
		
		JLabel lblEndereco = new JLabel("");
		lblEndereco.setForeground(Color.BLACK);
		lblEndereco.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblEndereco.setBackground(Color.WHITE);
		lblEndereco.setBounds(264, 377, 231, 30);
		contentPane_1.add(lblEndereco);
		
		JLabel lblNomeDaVacina = new JLabel("Nome da vacina :");
		lblNomeDaVacina.setForeground(Color.BLACK);
		lblNomeDaVacina.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblNomeDaVacina.setBounds(510, 253, 160, 30);
		contentPane_1.add(lblNomeDaVacina);
		
		JLabel lblVacina = new JLabel("");
		lblVacina.setForeground(Color.BLACK);
		lblVacina.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblVacina.setBackground(Color.WHITE);
		lblVacina.setBounds(668, 253, 231, 30);
		contentPane_1.add(lblVacina);
		
		JLabel lblQtdDeDoses = new JLabel("Qtd. de doses :");
		lblQtdDeDoses.setForeground(Color.BLACK);
		lblQtdDeDoses.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblQtdDeDoses.setBounds(510, 314, 126, 30);
		contentPane_1.add(lblQtdDeDoses);
		
		JLabel lblQtdDoses = new JLabel("");
		lblQtdDoses.setForeground(Color.BLACK);
		lblQtdDoses.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblQtdDoses.setBackground(Color.WHITE);
		lblQtdDoses.setBounds(646, 314, 20, 30);
		contentPane_1.add(lblQtdDoses);
		
		JLabel lblDoses = new JLabel("doses.");
		lblDoses.setForeground(Color.BLACK);
		lblDoses.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblDoses.setBounds(670, 312, 58, 35);
		contentPane_1.add(lblDoses);
		
		JLabel lblPeriodoDoses = new JLabel("Per\u00EDodo :");
		lblPeriodoDoses.setForeground(Color.BLACK);
		lblPeriodoDoses.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblPeriodoDoses.setBounds(510, 377, 81, 30);
		contentPane_1.add(lblPeriodoDoses);
		
		JLabel lblPeriodo = new JLabel("");
		lblPeriodo.setForeground(Color.BLACK);
		lblPeriodo.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblPeriodo.setBackground(Color.WHITE);
		lblPeriodo.setBounds(610, 377, 26, 30);
		contentPane_1.add(lblPeriodo);
		
		JLabel lblDias = new JLabel("dias.");
		lblDias.setForeground(Color.BLACK);
		lblDias.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblDias.setBounds(655, 375, 39, 35);
		contentPane_1.add(lblDias);
		
		JLabel lblSegundaDose = new JLabel("Data da Segunda Dose :");
		lblSegundaDose.setForeground(new Color(0, 0, 0));
		lblSegundaDose.setBounds(510, 451, 272, 41);
		contentPane_1.add(lblSegundaDose);
		lblSegundaDose.setFont(new Font("Gadugi", Font.BOLD, 24));
		
		JLabel lblPrimeiraDose = new JLabel("Data da Primeira Dose :");
		lblPrimeiraDose.setForeground(new Color(0, 0, 0));
		lblPrimeiraDose.setBounds(59, 447, 272, 48);
		contentPane_1.add(lblPrimeiraDose);
		lblPrimeiraDose.setFont(new Font("Gadugi", Font.BOLD, 24));
		
		try {
			mascaraCpf = new MaskFormatter("###########");
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		txtCPF = new JFormattedTextField(mascaraCpf);
		txtCPF.setBounds(264, 159, 221, 48);
		contentPane_1.add(txtCPF);
		txtCPF.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtCPF.setColumns(10);
		
		txtNumRegistro = new JTextField();
		txtNumRegistro.setEditable(false);
		txtNumRegistro.setBounds(865, 159, 99, 48);
		contentPane_1.add(txtNumRegistro);
		txtNumRegistro.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtNumRegistro.setColumns(10);
		
		JButton btnConsultar = new JButton("Consultar");
		btnConsultar.setBounds(197, 565, 195, 58);
		contentPane_1.add(btnConsultar);
		btnConsultar.setForeground(new Color(0, 0, 0));
		btnConsultar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 
				if (txtCPF.getText().isBlank()) {
					JOptionPane.showMessageDialog(null, "Digite um CPF.");
				} else {
				
			    Cidadao c = new Cidadao();
				String CPF = txtCPF.getText();
				c.setCpf(CPF);
				c.consultar();
				lblNome.setText(c.getNome());
				lblTelefone.setText(c.getTelefone());
				lblEndereco.setText(c.getEndereco());
				idCidadao = c.getId();
				CarteiraVacinacao cv = new CarteiraVacinacao();
				cv.setIdCidadao(idCidadao);
				cv.consultar();
				
				if (cv.getIdCidadao() == 0 ||
						cv.getIdvacina() == 0 ||
						cv.getNumRegistro() == 0) {
				JOptionPane.showMessageDialog(null, "Aplicação não encontrada. Insira um novo CPF.");
				txtCPF.setText("");
				
				} else {
					
					int numeroRegistro = cv.getNumRegistro();
					Vacina v = new Vacina();
					v.setNumeroRegistro(numeroRegistro);
					v.consultar();
					lblVacina.setText(v.getNome());
					lblQtdDoses.setText(Integer.toString(v.getQtdDoses()));
					lblPeriodo.setText(Integer.toString(v.getPeriodo()));
					txtNumRegistro.setText(Integer.toString(cv.getNumRegistro()));
					txtPrimeiraDose.setText(cv.getPrimeiraDoseFormatado());
					if (cv.getSegundaDose() != null) {
					txtSegundaDose.setText(cv.getSegundaDoseFormatado());
					}
					if (cv.getTomou()==1) {
						caixaSegundaDose.setSelected(true);
					}
					txtCPF.setEditable(false);
					btnLimpar.setEnabled(true);
					btnConsultar.setEnabled(false);
				}
				}
			}
		});
		btnConsultar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnConsultar.setBackground(new Color(211, 211, 211));
		
		JButton btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrudAplicacao a = new CrudAplicacao();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(ConsultarAplicacao.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane_1.add(btnVoltar);
		
		btnLimpar = new JButton("Limpar");
		btnLimpar.setBackground(new Color(211, 211, 211));
		btnLimpar.setEnabled(false);
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				txtCPF.setText("");
				txtNumRegistro.setText("");
				txtPrimeiraDose.setText("");
				txtSegundaDose.setText("");
				txtCPF.setEditable(true);
				btnLimpar.setEnabled(false);
				btnConsultar.setEnabled(true);
				caixaSegundaDose.setSelected(false);
				lblNome.setText("");
				lblTelefone.setText("");
				lblEndereco.setText("");
				lblVacina.setText("");
				lblQtdDoses.setText("");
				lblPeriodo.setText("");
			}
		});
		btnLimpar.setForeground(new Color(0, 0, 0));
		btnLimpar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnLimpar.setBounds(645, 565, 159, 58);
		contentPane_1.add(btnLimpar);
		
	}
}