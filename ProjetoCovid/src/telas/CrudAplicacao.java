package telas;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;

public class CrudAplicacao extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CrudAplicacao frame = new CrudAplicacao();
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
	public CrudAplicacao() {
		setTitle("CRUD Aplicação");
		setIconImage(Toolkit.getDefaultToolkit().getImage(TelaInicial.class.getResource("/icones/iconedatela.png")));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(425, 100, 1000, 800);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnCadastrar = new JButton("Cadastrar Aplica\u00E7\u00E3o");
		btnCadastrar.setIcon(new ImageIcon(CrudAplicacao.class.getResource("/icones/cadastrar.png")));
		btnCadastrar.setForeground(new Color(0, 0, 0));
		btnCadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CadastrarAplicacao a = new CadastrarAplicacao();
				a.setVisible(true);
				dispose();
			}
		});
		btnCadastrar.setBackground(new Color(211, 211, 211));
		btnCadastrar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnCadastrar.setBounds(347, 180, 313, 67);
		contentPane.add(btnCadastrar);
		
		JButton btnAlterar = new JButton("Segunda Dose");
		btnAlterar.setIcon(new ImageIcon(CrudAplicacao.class.getResource("/icones/Segunda dose.png")));
		btnAlterar.setForeground(new Color(0, 0, 0));
		btnAlterar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AlterarAplicacao a = new AlterarAplicacao();
				a.setVisible(true);
				dispose();
			}
		});
		btnAlterar.setBackground(new Color(211, 211, 211));
		btnAlterar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnAlterar.setBounds(347, 370, 313, 67);
		contentPane.add(btnAlterar);
		
		JButton btnExcluir = new JButton("Excluir Aplica\u00E7\u00E3o");
		btnExcluir.setIcon(new ImageIcon(CrudAplicacao.class.getResource("/icones/excluir.png")));
		btnExcluir.setForeground(new Color(0, 0, 0));
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ExcluirAplicacao a = new ExcluirAplicacao();
				a.setVisible(true);
				dispose();
			}
		});
		btnExcluir.setBackground(new Color(211, 211, 211));
		btnExcluir.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnExcluir.setBounds(347, 466, 313, 67);
		contentPane.add(btnExcluir);
		

		
		JButton btnConsultar = new JButton("Consultar Aplica\u00E7\u00E3o");
		btnConsultar.setIcon(new ImageIcon(CrudAplicacao.class.getResource("/icones/consultar.png")));
		btnConsultar.setForeground(new Color(0, 0, 0));
		btnConsultar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ConsultarAplicacao a = new ConsultarAplicacao();
				a.setVisible(true);
				dispose();
			}
		});
		btnConsultar.setBackground(new Color(211, 211, 211));
		btnConsultar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnConsultar.setBounds(347, 275, 313, 67);
		contentPane.add(btnConsultar);
		
		JButton btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				HomeVacinacao a = new HomeVacinacao();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(CrudAplicacao.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane.add(btnVoltar);
	}

}
