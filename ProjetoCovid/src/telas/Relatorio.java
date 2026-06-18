package telas;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.MaskFormatter;

import controle.Cidadao;
import controle.ConnectionFactory;

import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;

import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.awt.event.ActionEvent;

import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JTable;
import javax.swing.border.LineBorder;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class Relatorio extends JFrame {

	private JPanel contentPane;
	private JTable Relatorio;
	private JTable Relatorio2;
	private JTextField txtPrimeiraData;
	private JTextField txtSegundaData;
	private JButton btnRelatorio;
	private LocalDate primeiraDose;
	private LocalDate segundaDose;
	DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	private MaskFormatter mascaraData1;
	private MaskFormatter mascaraData2;

	public void setPrimeiraDose(java.sql.Date d){
		 primeiraDose = d.toLocalDate();
		 }
	
	public void setSegundaDose(java.sql.Date d){
		 segundaDose = d.toLocalDate();
		 }
	
	public String getPrimeiraDoseFormatado(){
		 return formato.format(primeiraDose);
		 }
	
	public String getSegundaDoseFormatado(){
		 return formato.format(segundaDose);
		 }
	
	public void setPrimeiraDoseFormatado(String d) {
		//try {
			primeiraDose = LocalDate.parse(d, formato);
		//} catch( excp) {
			//System.err.println("Erro na formatação" + excp.getMessage());
		//}
		 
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
					Relatorio frame = new Relatorio();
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
	public Relatorio() {
		setTitle("Relatório");
		setIconImage(Toolkit.getDefaultToolkit().getImage(TelaInicial.class.getResource("/icones/iconedatela.png")));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(425, 100, 1000, 800);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
		
		
		
		JButton btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				HomeVacinacao a = new HomeVacinacao();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(Relatorio.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane.add(btnVoltar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(71, 245, 837, 379);
		contentPane.add(scrollPane);
		
		Relatorio2 = new JTable();
		Relatorio2.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null, null},
			},
			new String[] {
				"Nome", "Email", "Telefone", "Nome da Vacina", "Data 2 dose"
			}
		) {
			boolean[] columnEditables = new boolean[] {
				false, false, false, false, false
			};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		Relatorio2.getColumnModel().getColumn(3).setPreferredWidth(88);
		Relatorio2.getColumnModel().getColumn(4).setPreferredWidth(90);
		Relatorio2.setFont(new Font("Gadugi", Font.PLAIN, 16));
		scrollPane.setViewportView(Relatorio2);
		
		try {
			mascaraData1 = new MaskFormatter("##/##/####");
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
			
		} 
		mascaraData1.setPlaceholderCharacter('_');
		txtPrimeiraData = new JFormattedTextField(mascaraData1);
		txtPrimeiraData.setForeground(Color.BLACK);
		txtPrimeiraData.setFont(new Font("Gadugi", Font.BOLD, 16));
		txtPrimeiraData.setBounds(335, 137, 116, 38);
		contentPane.add(txtPrimeiraData);
		txtPrimeiraData.setColumns(10);
		
		try {
			mascaraData2 = new MaskFormatter("##/##/####");
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		mascaraData2.setPlaceholderCharacter('_');
		txtSegundaData = new JFormattedTextField(mascaraData2);
		txtSegundaData.addFocusListener(new FocusAdapter() {
			@Override
			public void focusLost(FocusEvent e) {
				
			}
		});
		txtSegundaData.setForeground(Color.BLACK);
		txtSegundaData.setFont(new Font("Gadugi", Font.BOLD, 16));
		txtSegundaData.setBounds(624, 137, 116, 38);
		contentPane.add(txtSegundaData);
		txtSegundaData.setColumns(10);
		
		btnRelatorio = new JButton("Pesquisar");
		btnRelatorio.setForeground(new Color(0, 0, 0));
		btnRelatorio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if ("__/__/____".equals(txtPrimeiraData.getText()) || "__/__/____".equals(txtSegundaData.getText())) {
					JOptionPane.showMessageDialog(null, "Digite as duas datas.");
				} else {
				
				setPrimeiraDoseFormatado(txtPrimeiraData.getText());
				setSegundaDoseFormatado(txtSegundaData.getText());
				
				
				if (primeiraDose.isAfter(segundaDose)) {
					JOptionPane.showMessageDialog(null, "Data incorreta. Insira novamente.");
					txtPrimeiraData.setText("");
					txtSegundaData.setText("");
				}
				
				try {
					
					
				Connection factory = ConnectionFactory.obtemConexao();
				
				String sql = "select c.nome,c.email,c.telefone, v.nome, cv.primeira_dose, cv.segunda_dose"
						+ " from cidadao c, carteira_vacinacao cv, vacina v"
						+ " where cv.idcidadao = c.idCidadao"
						+ " and cv.idvacina = v.idvacina"
						+ " and tomou = 0"
						+ " and segunda_dose between ? and ?";
						 
				PreparedStatement ps = factory.prepareStatement(sql);				
				
				ps.setDate(1, java.sql.Date.valueOf(primeiraDose));
				ps.setDate(2, java.sql.Date.valueOf(segundaDose));
				ResultSet rs = ps.executeQuery();
				DefaultTableModel modelo = (DefaultTableModel) Relatorio2.getModel();
				modelo.setNumRows(0);
				
				while (rs.next()) {
					
					modelo.addRow(new Object[] {rs.getString("nome"), rs.getString("email"), rs.getString("telefone"), rs.getString("v.nome"), (rs.getDate("segunda_dose"))});
					
					}
				
				rs.close();
				factory.close();
								
			} catch (SQLException a) {
				a.printStackTrace();
			}
			}
		}
		});
		btnRelatorio.setBackground(new Color(211, 211, 211));
		btnRelatorio.setFont(new Font("Gadugi", Font.BOLD, 24));
		btnRelatorio.setBounds(71, 648, 203, 51);
		contentPane.add(btnRelatorio);
		
		JLabel lblRelatorio = new JLabel("Relat\u00F3rio de Vacina\u00E7\u00E3o");
		lblRelatorio.setForeground(Color.BLACK);
		lblRelatorio.setFont(new Font("Gadugi", Font.BOLD, 28));
		lblRelatorio.setBounds(347, 39, 300, 31);
		contentPane.add(lblRelatorio);
		
		JLabel lblNewLabel = new JLabel("Digite uma data da qual voc\u00EA deseja pesquisar quais cidad\u00E3os v\u00E3o tomar a segunda dose.");
		lblNewLabel.setForeground(Color.BLACK);
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Gadugi", Font.BOLD, 18));
		lblNewLabel.setBounds(119, 81, 759, 31);
		contentPane.add(lblNewLabel);
		
		JLabel lblPrimeiraData = new JLabel("Inicio da Data :");
		lblPrimeiraData.setForeground(Color.BLACK);
		lblPrimeiraData.setFont(new Font("Gadugi", Font.BOLD, 16));
		lblPrimeiraData.setBounds(209, 140, 116, 26);
		contentPane.add(lblPrimeiraData);
		
		JLabel lblFinalData = new JLabel("Fim da Data :");
		lblFinalData.setForeground(Color.BLACK);
		lblFinalData.setFont(new Font("Gadugi", Font.BOLD, 16));
		lblFinalData.setBounds(515, 138, 99, 31);
		contentPane.add(lblFinalData);
		
	}
}
