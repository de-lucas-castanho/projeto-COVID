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
import controle.Vacina;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;

import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.ParseException;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class ExcluirVacina extends JFrame {

	private JPanel contentPane;
	private JTextField txtNumRegistro;
	private JButton btnVoltar;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ExcluirVacina frame = new ExcluirVacina();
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
	public ExcluirVacina() {
		setTitle("Excluir Vacina");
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
		lblNumRegistro.setFont(new Font("Gadugi", Font.BOLD, 28));
		lblNumRegistro.setBounds(156, 197, 282, 38);
		contentPane.add(lblNumRegistro);
		
		txtNumRegistro = new JTextField();
        txtNumRegistro.addKeyListener(new KeyAdapter() {
			
			public void keyTyped(KeyEvent e) {
				String caracteres="0987654321";
				if(!caracteres.contains(e.getKeyChar()+"")){
				e.consume();
			}
			}
		});
		txtNumRegistro.setFont(new Font("Gadugi", Font.BOLD, 26));
		txtNumRegistro.setBounds(478, 185, 308, 65);
		contentPane.add(txtNumRegistro);
		txtNumRegistro.setColumns(10);
		
		JButton btnExcluir = new JButton("Excluir Vacina");
		btnExcluir.setForeground(new Color(0, 0, 0));
		btnExcluir.setBackground(new Color(211, 211, 211));
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (txtNumRegistro.getText().isEmpty()) {
					JOptionPane.showMessageDialog(null, "Digite um numero de registro.");
				}
				else {
				int numRegistro = Integer.parseInt(txtNumRegistro.getText());
				Vacina v = new Vacina();
				v.setNumeroRegistro(numRegistro);
				v.apagar();
				txtNumRegistro.setText("");
			}
		}});
		btnExcluir.setFont(new Font("Gadugi", Font.BOLD, 26));
		btnExcluir.setBounds(364, 283, 226, 65);
		contentPane.add(btnExcluir);
		
		btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrudVacina a = new CrudVacina();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(ExcluirVacina.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane.add(btnVoltar);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(130, 383, 728, 296);
		contentPane.add(scrollPane);
		
		
		scrollPane.setViewportView(table);
		 table = new JTable();
	        table.setModel(new DefaultTableModel(
	            new Object[][] {
	                {null, null},
	            },
	            new String[] {
	                "Numero de Registro", "Nome da Vacina"
	            }
	        ) {
	            boolean[] columnEditables = new boolean[] {
	                false, false
	            };
	            public boolean isCellEditable(int row, int column) {
	                return columnEditables[column];
	            }
	        });
	        table.getColumnModel().getColumn(0).setPreferredWidth(120);
	        table.getColumnModel().getColumn(1).setPreferredWidth(120);
	        scrollPane.setViewportView(table);
	        
	        JButton btnPesquisar = new JButton("Pesquisar");
	        btnPesquisar.addActionListener(new ActionListener() {
	        	public void actionPerformed(ActionEvent e) {
	        		try {
	                    Connection factory = ConnectionFactory.obtemConexao();

	                    String sql = "select v.numero_registro,v.nome from vacina v;";

	                    PreparedStatement ps = factory.prepareStatement(sql);

	                    ResultSet rs = ps.executeQuery();

	                    DefaultTableModel modelo = (DefaultTableModel) table.getModel();
	                    modelo.setNumRows(0);

	                    while (rs.next()) {

	                        modelo.addRow(new Object[] {rs.getInt("numero_registro"), rs.getString("nome")});

	                        }

	                    rs.close();
	                    factory.close();


	                } catch (Exception e1) {
	                    // TODO Auto-generated catch block
	                    e1.printStackTrace();
	                }

	            }
	        });
	        btnPesquisar.setBackground(new Color(211, 211, 211));
	        btnPesquisar.setFont(new Font("Gadugi", Font.BOLD, 16));
	        btnPesquisar.setBounds(130, 690, 128, 31);
	        contentPane.add(btnPesquisar);
	}
}
