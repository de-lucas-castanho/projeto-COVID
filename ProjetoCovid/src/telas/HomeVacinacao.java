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

public class HomeVacinacao extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					HomeVacinacao frame = new HomeVacinacao();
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
	public HomeVacinacao() {
		setTitle("Home Vacinação");
		setIconImage(Toolkit.getDefaultToolkit().getImage(TelaInicial.class.getResource("/icones/iconedatela.png")));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(425, 100, 1000, 800);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnAplicacao = new JButton("Aplica\u00E7\u00E3o da Vacina");
		btnAplicacao.setIcon(new ImageIcon(HomeVacinacao.class.getResource("/icones/Aplica\u00E7\u00E3o.png")));
		btnAplicacao.setForeground(new Color(0, 0, 0));
		btnAplicacao.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrudAplicacao a = new CrudAplicacao();
				a.setVisible(true);
				dispose();
			}
		});
		btnAplicacao.setBackground(new Color(211, 211, 211));
		btnAplicacao.setFont(new Font("Gadugi", Font.BOLD, 24));
		btnAplicacao.setBounds(323, 230, 345, 104);
		contentPane.add(btnAplicacao);
		

		
		JButton btnRelatorio = new JButton("Relat\u00F3rio");
		btnRelatorio.setIcon(new ImageIcon(HomeVacinacao.class.getResource("/icones/relatorio.png")));
		btnRelatorio.setForeground(new Color(0, 0, 0));
		btnRelatorio.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Relatorio a = new Relatorio();
				a.setVisible(true);
				dispose();
			}
		});
		btnRelatorio.setBackground(new Color(211, 211, 211));
		btnRelatorio.setFont(new Font("Gadugi", Font.BOLD, 24));
		btnRelatorio.setBounds(323, 390, 345, 104);
		contentPane.add(btnRelatorio);
		
		JButton btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaInicial a = new TelaInicial();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(HomeVacinacao.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane.add(btnVoltar);
	}

}
