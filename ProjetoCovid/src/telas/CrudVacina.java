package telas;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;

public class CrudVacina extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CrudVacina frame = new CrudVacina();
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
	public CrudVacina() {
		setTitle("CRUD Vacina");
		setIconImage(Toolkit.getDefaultToolkit().getImage(TelaInicial.class.getResource("/icones/iconedatela.png")));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(425, 100, 1000, 800);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		
		JButton btnCadastrarVacina = new JButton("Cadastrar Vacina");
		btnCadastrarVacina.setIcon(new ImageIcon(CrudVacina.class.getResource("/icones/cadastrar.png")));
		btnCadastrarVacina.setBounds(347, 180, 303, 67);
		btnCadastrarVacina.setForeground(new Color(0, 0, 0));
		btnCadastrarVacina.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CadastrarVacina a = new CadastrarVacina();
				a.setVisible(true);
				dispose();
			}
		});
		btnCadastrarVacina.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnCadastrarVacina.setBackground(new Color(211, 211, 211));
		
		JButton btnAlterarVacina = new JButton("Alterar Vacina");
		btnAlterarVacina.setIcon(new ImageIcon(CrudVacina.class.getResource("/icones/alterar.png")));
		btnAlterarVacina.setBounds(347, 371, 303, 67);
		btnAlterarVacina.setForeground(new Color(0, 0, 0));
		btnAlterarVacina.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AlterarVacina a = new AlterarVacina();
				a.setVisible(true);
				dispose();
			}
		});
		btnAlterarVacina.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnAlterarVacina.setBackground(new Color(211, 211, 211));
		
		JButton btnConsultarVacina = new JButton("Consultar Vacina");
		btnConsultarVacina.setIcon(new ImageIcon(CrudVacina.class.getResource("/icones/consultar.png")));
		btnConsultarVacina.setBounds(347, 275, 303, 67);
		btnConsultarVacina.setForeground(new Color(0, 0, 0));
		btnConsultarVacina.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ConsultarVacina a = new ConsultarVacina();
				a.setVisible(true);
				dispose();
			}
		});
		btnConsultarVacina.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnConsultarVacina.setBackground(new Color(211, 211, 211));
		
		JButton btnExcluirVacina = new JButton("Excluir Vacina");
		btnExcluirVacina.setIcon(new ImageIcon(CrudVacina.class.getResource("/icones/excluir.png")));
		btnExcluirVacina.setBounds(347, 466, 303, 67);
		btnExcluirVacina.setForeground(new Color(0, 0, 0));
		btnExcluirVacina.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ExcluirVacina a = new ExcluirVacina();
				a.setVisible(true);
				dispose();
			}
		});
		btnExcluirVacina.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnExcluirVacina.setBackground(new Color(211, 211, 211));
		contentPane.setLayout(null);
		contentPane.add(btnConsultarVacina);
		contentPane.add(btnExcluirVacina);
		contentPane.add(btnCadastrarVacina);
		contentPane.add(btnAlterarVacina);
		
		JButton btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaInicial a = new TelaInicial();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(CrudVacina.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane.add(btnVoltar);
	}
}
