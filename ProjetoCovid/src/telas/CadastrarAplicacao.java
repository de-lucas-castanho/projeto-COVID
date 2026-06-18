package telas;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.text.MaskFormatter;

import controle.CarteiraVacinacao;
import controle.Cidadao;
import controle.ConnectionFactory;
import controle.Vacina;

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
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class CadastrarAplicacao extends JFrame {

	private JPanel contentPane;
	private JTextField txtCPF;
	private JTextField txtNumRegistro;
	private JTextField txtPrimeiraDose;
	private JTextField txtSegundaDose;
	private JButton btnCadastrar;
	private int idCidadao=0;
	private int idvacina=0;
	private int qtdDoses = 0;
	private JButton btnVoltar;
	private MaskFormatter mascaraData;
	private MaskFormatter mascaraCpf;
	private LocalDate primeiraDose;
	private LocalDate segundaDose;
	DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	
	public void setPrimeiraDose(java.sql.Date d){
		 primeiraDose = d.toLocalDate();
		 }
	
	public void setSegundaDose(java.sql.Date d){
		 segundaDose = d.toLocalDate();
		 }
	
	public String getSegundaDoseFormatado(){
		 return formato.format(segundaDose);
		 }
	
	public void setPrimeiraDoseFormatado(String d) {
		 primeiraDose = LocalDate.parse(d, formato);
	}
	
	public void setSegundaDoseFormatado(String d) {
		 segundaDose = LocalDate.parse(d, formato);
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CadastrarAplicacao frame = new CadastrarAplicacao();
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
	public CadastrarAplicacao() {
		setTitle("Cadastrar Aplicação");
		setIconImage(Toolkit.getDefaultToolkit().getImage(TelaInicial.class.getResource("/icones/iconedatela.png")));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(425, 100, 1000, 800);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblCPF = new JLabel("CPF do Cidad\u00E3o :");
		lblCPF.setForeground(new Color(0, 0, 0));
		lblCPF.setFont(new Font("Gadugi", Font.BOLD, 26));
		lblCPF.setBounds(59, 161, 205, 30);
		contentPane.add(lblCPF);
		
		JLabel lblNumRegistro = new JLabel("N\u00FAmero de Registro da Vacina :");
		lblNumRegistro.setForeground(new Color(0, 0, 0));
		lblNumRegistro.setFont(new Font("Gadugi", Font.BOLD, 24));
		lblNumRegistro.setBounds(505, 153, 364, 48);
		contentPane.add(lblNumRegistro);
		
		JLabel lblPrimeiraDose = new JLabel("Data da Primeira Dose :");
		lblPrimeiraDose.setForeground(new Color(0, 0, 0));
		lblPrimeiraDose.setFont(new Font("Gadugi", Font.BOLD, 24));
		lblPrimeiraDose.setBounds(59, 420, 270, 30);
		contentPane.add(lblPrimeiraDose);
		
		JLabel lblSegundaDose = new JLabel("Data da Segunda Dose :");
		lblSegundaDose.setForeground(new Color(0, 0, 0));
		lblSegundaDose.setFont(new Font("Gadugi", Font.BOLD, 24));
		lblSegundaDose.setBounds(505, 418, 280, 35);
		contentPane.add(lblSegundaDose);
		
		JLabel lblNome = new JLabel("");
		lblNome.setForeground(Color.BLACK);
		lblNome.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblNome.setBackground(Color.BLACK);
		lblNome.setBounds(245, 228, 231, 35);
		contentPane.add(lblNome);
		
		JLabel lblTelefone = new JLabel("");
		lblTelefone.setForeground(Color.BLACK);
		lblTelefone.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblTelefone.setBackground(Color.WHITE);
		lblTelefone.setBounds(264, 274, 231, 35);
		contentPane.add(lblTelefone);
		
		JLabel lblEndereco = new JLabel("");
		lblEndereco.setForeground(Color.BLACK);
		lblEndereco.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblEndereco.setBackground(Color.WHITE);
		lblEndereco.setBounds(264, 320, 231, 35);
		contentPane.add(lblEndereco);
		
		JLabel lblVacina = new JLabel("");
		lblVacina.setForeground(Color.BLACK);
		lblVacina.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblVacina.setBackground(Color.WHITE);
		lblVacina.setBounds(667, 228, 231, 35);
		contentPane.add(lblVacina);
		
		JLabel lblQtdDoses = new JLabel("");
		lblQtdDoses.setForeground(Color.BLACK);
		lblQtdDoses.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblQtdDoses.setBackground(Color.WHITE);
		lblQtdDoses.setBounds(647, 274, 20, 35);
		contentPane.add(lblQtdDoses);
		
		JLabel lblPeriodo = new JLabel("");
		lblPeriodo.setForeground(Color.BLACK);
		lblPeriodo.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblPeriodo.setBackground(Color.WHITE);
		lblPeriodo.setBounds(596, 320, 26, 35);
		contentPane.add(lblPeriodo);
		
		try {
			mascaraCpf = new MaskFormatter("###########");
		} catch (ParseException e2) {
			// TODO Auto-generated catch block
			e2.printStackTrace();
		}
		
		txtCPF = new JFormattedTextField(mascaraCpf);
		txtCPF.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				
				if (txtCPF.getText().isBlank()) {
					JOptionPane.showMessageDialog(null, "Digite um CPF.");
				}
				
				Cidadao p = new Cidadao();
				String cpf = txtCPF.getText();
				p.setCpf(cpf);
				p.consultar();
				idCidadao = p.getId();
				
				if (idCidadao != 0) {
					lblNome.setText(p.getNome());
					lblTelefone.setText(p.getTelefone());
					lblEndereco.setText(p.getEndereco());
					JOptionPane.showMessageDialog(null, "Cidadão Encontrado!");
					txtNumRegistro.setEnabled(true);
					
					
				} else {
					JOptionPane.showMessageDialog(null, "Cidadão Não Encontrado!");
					txtCPF.setText("");
				}
			
			}
		});
		txtCPF.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtCPF.setBounds(274, 156, 221, 44);
		contentPane.add(txtCPF);
		txtCPF.setColumns(10);

		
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
		txtNumRegistro.setEnabled(false);
		txtNumRegistro.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				if (txtNumRegistro.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Insira o número de registro da vacina.");
				
				} else {
					
				Vacina p = new Vacina();
				int numeroRegistro = Integer.parseInt(txtNumRegistro.getText());
				p.setNumeroRegistro(numeroRegistro);
				p.consultar();
				idvacina = p.getId();
					
					if (p.getNome() == null ||
							p.getPeriodo() == 0 ||
							p.getQtdDoses() ==0 ||
							p.getNumeroRegistro() == 0) {
						
						if (p.getPeriodo()==0 && p.getQtdDoses() !=0) {
							lblVacina.setText(p.getNome());
							lblQtdDoses.setText(Integer.toString(p.getQtdDoses()));
							lblPeriodo.setText(Integer.toString(p.getPeriodo()));
							JOptionPane.showMessageDialog(null, "Vacina Encontrada!");
							txtPrimeiraDose.setEnabled(true);
							btnCadastrar.setEnabled(true);
							if (p.getQtdDoses()==2) {
								txtSegundaDose.setEnabled(true);
						}
						} else {
							JOptionPane.showMessageDialog(null, "Vacina Não Encontrada!");
							txtNumRegistro.setText("");
						}
								
				} else {
					lblVacina.setText(p.getNome());
					lblQtdDoses.setText(Integer.toString(p.getQtdDoses()));
					lblPeriodo.setText(Integer.toString(p.getPeriodo()));
					JOptionPane.showMessageDialog(null, "Vacina Encontrada!");
					txtPrimeiraDose.setEnabled(true);
					btnCadastrar.setEnabled(true);
					if (p.getQtdDoses()==2) {
					txtSegundaDose.setEnabled(true);
				}
				}
				}
			}
		});
		txtNumRegistro.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtNumRegistro.setColumns(10);
		txtNumRegistro.setBounds(879, 158, 91, 41);
		contentPane.add(txtNumRegistro);
		
		try {
			mascaraData = new MaskFormatter("##/##/####");
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		mascaraData.setPlaceholderCharacter('_');
		txtPrimeiraDose = new JFormattedTextField(mascaraData);
		txtPrimeiraDose.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				setPrimeiraDoseFormatado(txtPrimeiraDose.getText());
				
				String sql = "select (? + interval periodo day) as previsao2dose from vacina v where numero_registro = ?";
				
				ConnectionFactory factory = new ConnectionFactory();
				try (Connection c = factory.obtemConexao()){
				//3: Pré compila o comando
				PreparedStatement ps = c.prepareStatement(sql);
				ps.setDate(1, java.sql.Date.valueOf(primeiraDose));
				ps.setInt(2, Integer.parseInt(txtNumRegistro.getText()));
				//4: Executa o comando e guarda o resultado em um ResultSet
				ResultSet rs = ps.executeQuery();
				
				if (rs.next()){
				
				setSegundaDose(rs.getDate("previsao2dose"));
				
				}	
			} catch (Exception ee){
				ee.printStackTrace();
			}
				txtSegundaDose.setText(getSegundaDoseFormatado());
			}
		});
		txtPrimeiraDose.setEnabled(false);
		txtPrimeiraDose.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtPrimeiraDose.setColumns(10);
		txtPrimeiraDose.setBounds(339, 414, 157, 44);
		contentPane.add(txtPrimeiraDose);
		
		try {
			mascaraData = new MaskFormatter("##/##/####");
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		mascaraData.setPlaceholderCharacter('_');
		txtSegundaDose = new JFormattedTextField(mascaraData);		
		txtSegundaDose.setEnabled(false);
		txtSegundaDose.setFont(new Font("Gadugi", Font.PLAIN, 22));
		txtSegundaDose.setColumns(10);
		txtSegundaDose.setBounds(795, 414, 157, 44);
		contentPane.add(txtSegundaDose);
		
		btnCadastrar = new JButton("Cadastrar Aplica\u00E7\u00E3o");
		btnCadastrar.setEnabled(false);
		btnCadastrar.setForeground(new Color(0, 0, 0));
		btnCadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) { 
				
				if (txtCPF.getText().isEmpty()||
						txtNumRegistro.getText().isEmpty() ||
						  txtPrimeiraDose.getText().isEmpty() ||
						  txtSegundaDose.getText().isEmpty()){
					JOptionPane.showMessageDialog(null, "Dados incorretos e/ou faltantes.");
					
					
				} else {
				CarteiraVacinacao a = new CarteiraVacinacao();
				a.setIdCidadao(idCidadao);
				a.setIdvacina(idvacina);
				String dtPrimeiraDose = txtPrimeiraDose.getText();
				a.setPrimeiraDose(dtPrimeiraDose);
				
				int quantidade = Integer.parseInt(lblQtdDoses.getText());
				
				if (quantidade == 2) {
				String dtSegundaDose = txtSegundaDose.getText();
				a.setSegundaDose(dtSegundaDose);
				}
				a.setTomou(0);
				a.inserir();
				JOptionPane.showMessageDialog(null, "Aplicação cadastrada.");
				
				txtPrimeiraDose.setEnabled(false);
				txtSegundaDose.setEnabled(false);
				txtNumRegistro.setEnabled(false);
				lblNome.setText("");
				lblTelefone.setText("");
				lblEndereco.setText("");
				lblVacina.setText("");
				lblQtdDoses.setText("");
				lblPeriodo.setText("");
				btnCadastrar.setEnabled(false);
				}
				txtPrimeiraDose.setText("");
				txtSegundaDose.setText("");
				txtCPF.setText("");
				txtNumRegistro.setText("");
				
			}
		});
		btnCadastrar.setBackground(new Color(211, 211, 211));
		btnCadastrar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnCadastrar.setBounds(375, 542, 245, 68);
		contentPane.add(btnCadastrar);
		
		btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrudAplicacao a = new CrudAplicacao();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(CadastrarAplicacao.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane.add(btnVoltar);
		
		JLabel lblNomeDoCidadao = new JLabel("Nome do cidad\u00E3o :");
		lblNomeDoCidadao.setForeground(Color.BLACK);
		lblNomeDoCidadao.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblNomeDoCidadao.setBounds(59, 228, 160, 30);
		contentPane.add(lblNomeDoCidadao);
		
		JLabel lblTelefoneDoCidadao = new JLabel("Telefone do cidad\u00E3o :");
		lblTelefoneDoCidadao.setForeground(Color.BLACK);
		lblTelefoneDoCidadao.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblTelefoneDoCidadao.setBounds(57, 274, 184, 30);
		contentPane.add(lblTelefoneDoCidadao);
		
		JLabel lblEnderecoDoCidadao = new JLabel("Endere\u00E7o do cidad\u00E3o :");
		lblEnderecoDoCidadao.setForeground(Color.BLACK);
		lblEnderecoDoCidadao.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblEnderecoDoCidadao.setBounds(59, 320, 195, 30);
		contentPane.add(lblEnderecoDoCidadao);
		
		JLabel lblNomeDaVacina = new JLabel("Nome da vacina :");
		lblNomeDaVacina.setForeground(Color.BLACK);
		lblNomeDaVacina.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblNomeDaVacina.setBounds(505, 228, 160, 30);
		contentPane.add(lblNomeDaVacina);
		
		JLabel lblQtdDeDoses = new JLabel("Qtd. de doses :");
		lblQtdDeDoses.setForeground(Color.BLACK);
		lblQtdDeDoses.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblQtdDeDoses.setBounds(505, 274, 160, 30);
		contentPane.add(lblQtdDeDoses);
		
		JLabel lblPeriodoDoses = new JLabel("Per\u00EDodo :");
		lblPeriodoDoses.setForeground(Color.BLACK);
		lblPeriodoDoses.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblPeriodoDoses.setBounds(505, 320, 81, 30);
		contentPane.add(lblPeriodoDoses);
		
		JLabel lblDoses = new JLabel("doses.");
		lblDoses.setForeground(Color.BLACK);
		lblDoses.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblDoses.setBounds(667, 274, 58, 35);
		contentPane.add(lblDoses);
		
		JLabel lblDias = new JLabel("dias.");
		lblDias.setForeground(Color.BLACK);
		lblDias.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblDias.setBounds(632, 320, 39, 35);
		contentPane.add(lblDias);
		
		
		
		
		
	}
}