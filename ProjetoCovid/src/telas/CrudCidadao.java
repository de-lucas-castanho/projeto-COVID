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
import javax.swing.SwingConstants;

public class CrudCidadao extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					CrudCidadao frame = new CrudCidadao();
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
	public CrudCidadao() {
		setTitle("CRUD Cidadão");
		setIconImage(Toolkit.getDefaultToolkit().getImage(TelaInicial.class.getResource("/icones/iconedatela.png")));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(425, 100, 1000, 800);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnCadastrar = new JButton("Cadastrar Cidad\u00E3o");
		btnCadastrar.setIcon(new ImageIcon(CrudCidadao.class.getResource("/icones/cadastrar.png")));
		btnCadastrar.setForeground(new Color(0, 0, 0));
		btnCadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CadastrarCidadao a = new CadastrarCidadao();
				a.setVisible(true);
				dispose();
			}
		});
		btnCadastrar.setBackground(new Color(211, 211, 211));
		btnCadastrar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnCadastrar.setBounds(347, 180, 313, 67);
		contentPane.add(btnCadastrar);
		
		JButton btnAlterar = new JButton("Alterar Cidad\u00E3o");
		btnAlterar.setIcon(new ImageIcon(CrudCidadao.class.getResource("/icones/alterar.png")));
		btnAlterar.setForeground(new Color(0, 0, 0));
		btnAlterar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AlterarCidadao a = new AlterarCidadao();
				a.setVisible(true);
				dispose();
			}
		});
		btnAlterar.setBackground(new Color(211, 211, 211));
		btnAlterar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnAlterar.setBounds(347, 371, 313, 67);
		contentPane.add(btnAlterar);
		
		JButton btnExcluir = new JButton("Excluir Cidad\u00E3o");
		btnExcluir.setIcon(new ImageIcon(CrudCidadao.class.getResource("/icones/excluir.png")));
		btnExcluir.setForeground(new Color(0, 0, 0));
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ExcluirCidadao a = new ExcluirCidadao();
				a.setVisible(true);
				dispose();
			}
		});
		btnExcluir.setBackground(new Color(211, 211, 211));
		btnExcluir.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnExcluir.setBounds(347, 466, 313, 67);
		contentPane.add(btnExcluir);
		

		
		JButton btnConsultar = new JButton("Consultar Cidad\u00E3o");
		btnConsultar.setIcon(new ImageIcon(CrudCidadao.class.getResource("/icones/consultar.png")));
		btnConsultar.setForeground(new Color(0, 0, 0));
		btnConsultar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ConsultarCidadao a = new ConsultarCidadao();
				a.setVisible(true);
				dispose();
			}
		});
		btnConsultar.setBackground(new Color(211, 211, 211));
		btnConsultar.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnConsultar.setBounds(346, 275, 314, 67);
		contentPane.add(btnConsultar);
		
		JButton btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaInicial a = new TelaInicial();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(CrudCidadao.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane.add(btnVoltar);
	}
}
