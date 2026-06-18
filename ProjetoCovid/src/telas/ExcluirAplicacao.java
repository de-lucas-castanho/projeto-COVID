package telas;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.text.MaskFormatter;

import controle.CarteiraVacinacao;
import controle.Cidadao;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JFormattedTextField;

import java.awt.event.ActionListener;
import java.text.ParseException;
import java.awt.event.ActionEvent;
import javax.swing.ImageIcon;

public class ExcluirAplicacao extends JFrame {

	private JPanel contentPane;
	private JTextField txtCpf;
	private int idcidadao;
	private JButton btnVoltar;
	private MaskFormatter mascaraCpf;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ExcluirAplicacao frame = new ExcluirAplicacao();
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
	public ExcluirAplicacao() {
		setTitle("Excluir Aplicação");
		setIconImage(Toolkit.getDefaultToolkit().getImage(TelaInicial.class.getResource("/icones/iconedatela.png")));
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(425, 100, 1000, 800);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(0, 128, 128));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblCpf = new JLabel("CPF do Cidad\u00E3o:");
		lblCpf.setForeground(new Color(0, 0, 0));
		lblCpf.setFont(new Font("Gadugi", Font.BOLD, 27));
		lblCpf.setBounds(231, 250, 209, 65);
		contentPane.add(lblCpf);
		
		try {
			mascaraCpf = new MaskFormatter("###########");
		} catch (ParseException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		txtCpf = new JFormattedTextField(mascaraCpf);
		txtCpf.setFont(new Font("Gadugi", Font.BOLD, 26));
		txtCpf.setBounds(450, 251, 308, 65);
		contentPane.add(txtCpf);
		txtCpf.setColumns(10);
		
		JButton btnExcluir = new JButton("Excluir Aplica\u00E7\u00E3o");
		btnExcluir.setForeground(new Color(0, 0, 0));
		btnExcluir.setBackground(new Color(211, 211, 211));
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if (txtCpf.getText().isBlank()) {
                    JOptionPane.showMessageDialog(null, "Digite um CPF.");
                    } else {

                            String cpf = txtCpf.getText();
                            Cidadao c = new Cidadao();
                            c.setCpf(cpf);
                            c.consultar();
                            idcidadao = c.getId();
                            
                            if (idcidadao != 0) {
                            	
                            CarteiraVacinacao cv = new CarteiraVacinacao();
                            cv.setIdCidadao(idcidadao);
                            cv.apagar();
                            //JOptionPane.showMessageDialog(null, "Aplicação Excluida!");
                            txtCpf.setText("");
                            } else {
                                    JOptionPane.showMessageDialog(null, "CPF não encontrado. Digite um novo CPF.");
                                    txtCpf.setText("");
                    }
                }
			}
		});
		btnExcluir.setFont(new Font("Gadugi", Font.BOLD, 24));
		btnExcluir.setBounds(376, 368, 243, 86);
		contentPane.add(btnExcluir);
		
		btnVoltar = new JButton("");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrudAplicacao a = new CrudAplicacao();
				a.setVisible(true);
				dispose();
			}
		});
		btnVoltar.setIcon(new ImageIcon(ExcluirAplicacao.class.getResource("/icones/leftarrowbutton_121546.png")));
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setFont(new Font("Gadugi", Font.BOLD, 17));
		btnVoltar.setBorderPainted(false);
		btnVoltar.setBackground(new Color(0, 128, 128));
		btnVoltar.setBounds(24, 22, 48, 48);
		contentPane.add(btnVoltar);
	}
}
