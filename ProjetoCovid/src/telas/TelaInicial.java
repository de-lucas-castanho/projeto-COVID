package telas;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;
import java.awt.Toolkit;

public class TelaInicial extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaInicial frame = new TelaInicial();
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
	public TelaInicial() {
		setTitle("Tela Inicial");
		setIconImage(Toolkit.getDefaultToolkit().getImage(TelaInicial.class.getResource("/icones/iconedatela.png")));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(425, 100, 1000, 800);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnCidadao = new JButton("Cidad\u00E3o");
		btnCidadao.setIcon(new ImageIcon(TelaInicial.class.getResource("/icones/cidadao.png")));
		btnCidadao.setForeground(new Color(0, 0, 0));
		btnCidadao.setBackground(new Color(211, 211, 211));
		btnCidadao.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrudCidadao a = new CrudCidadao();
				a.setVisible(true);
				dispose();
			}
		});
		btnCidadao.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnCidadao.setBounds(365, 192, 247, 78);
		contentPane.add(btnCidadao);
		
		JButton btnCarteirinha = new JButton("Vacina\u00E7\u00E3o");
		btnCarteirinha.setIcon(new ImageIcon(TelaInicial.class.getResource("/icones/vacinacao.png")));
		btnCarteirinha.setForeground(new Color(0, 0, 0));
		btnCarteirinha.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				HomeVacinacao a = new HomeVacinacao();
				a.setVisible(true);
				dispose();
			}
		});
		btnCarteirinha.setBackground(new Color(211, 211, 211));
		btnCarteirinha.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnCarteirinha.setBounds(365, 427, 247, 78);
		contentPane.add(btnCarteirinha);
		
		JButton btnVacina = new JButton("Vacina");
		btnVacina.setIcon(new ImageIcon(TelaInicial.class.getResource("/icones/vacinazinha.png")));
		btnVacina.setForeground(new Color(0, 0, 0));
		btnVacina.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrudVacina a = new CrudVacina();
				a.setVisible(true);
				dispose();
			}
		});
		btnVacina.setBackground(new Color(211, 211, 211));
		btnVacina.setFont(new Font("Gadugi", Font.BOLD, 22));
		btnVacina.setBounds(365, 309, 247, 78);
		contentPane.add(btnVacina);
	}
}
