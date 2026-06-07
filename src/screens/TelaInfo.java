package screens;

import java.awt.EventQueue;

import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import Entities.Pessoa;
import Util.Dados;

import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;

public class TelaInfo extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaInfo frame = new TelaInfo();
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
	public TelaInfo() {
		setBackground(new Color(106, 106, 106));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setPreferredSize(new Dimension(1920, 1080));
		contentPane.setBackground(new Color(106, 106, 115));
		 setExtendedState(JFrame.MAXIMIZED_BOTH);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblImagem = new JLabel("");
		lblImagem.setBounds(51, 54, 187, 146);
		contentPane.add(lblImagem);
		
		ImageIcon imagem = new ImageIcon(
				  getClass().getResource("/img/logo.png")
				  );

				lblImagem.setIcon(imagem);
					
			Image img = imagem.getImage();

			Image imgRedimensionada = img.getScaledInstance(
				250, 
				150, 
				Image.SCALE_SMOOTH
				);

				lblImagem.setIcon(new ImageIcon(imgRedimensionada));
				
				JPanel panel = new JPanel();
				panel.setBackground(new Color(128, 128, 128));
				panel.setBounds(349, 122, 1388, 644);
				contentPane.add(panel);
				panel.setLayout(null);
				
				JLabel lblNewLabel = new JLabel("Informações do Usuário: ");
				lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 40));
				lblNewLabel.setBounds(104, 27, 581, 114);
				panel.add(lblNewLabel);
				
				JLabel lblNewLabel_1 = new JLabel("Nome");
				lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 25));
				lblNewLabel_1.setBounds(104, 136, 100, 31);
				panel.add(lblNewLabel_1);
				
				textField = new JTextField();
				textField.setBounds(104, 178, 1165, 79);
				panel.add(textField);
				textField.setColumns(10);
				
				textField_1 = new JTextField();
				textField_1.setColumns(10);
				textField_1.setBounds(104, 327, 1165, 79);
				panel.add(textField_1);
				
				JLabel lblNewLabel_1_1 = new JLabel("Valor Salarial Atual");
				lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 25));
				lblNewLabel_1_1.setBounds(105, 285, 215, 31);
				panel.add(lblNewLabel_1_1);
				
				JLabel lblNewLabel_1_1_1 = new JLabel("Tipo de Gestão");
				lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 25));
				lblNewLabel_1_1_1.setBounds(104, 435, 215, 31);
				panel.add(lblNewLabel_1_1_1);
				
				String[] opcoes = {"50/30/20", "70/30", "60/40"};
				
				JComboBox<String> comboBox = new JComboBox<>(opcoes);
				comboBox.setBounds(104, 489, 1173, 79);
				panel.add(comboBox);
				
				JButton btnContinuar = new JButton("Continuar");
				btnContinuar.setForeground(new Color(0, 0, 0));
				btnContinuar.setBackground(new Color(255, 255, 255));
				btnContinuar.setFocusPainted(false);
				btnContinuar.setBorder(null);
				btnContinuar.setFont(new Font("Tahoma", Font.PLAIN, 30));
				btnContinuar.setBounds(1080, 777, 238, 70);
				btnContinuar.setBackground(new Color(113, 166, 117)); 
				contentPane.add(btnContinuar);
				
				btnContinuar.addActionListener(e -> {
					String nome = textField.getText();
					double salario = Double.parseDouble(textField_1.getText());
					String tipoGestao = comboBox.getSelectedItem().toString();
					
					Pessoa pessoa = new Pessoa(nome, salario, tipoGestao);
					
					Dados dados = new Dados();
					dados.carregarMovimentacoes(pessoa);
					
				    TelaHome telaHome = new TelaHome(pessoa);
				    telaHome.setVisible(true);
				});
				
				JButton btnVoltar = new JButton("Voltar");
				btnVoltar.setForeground(new Color(0, 0, 0));
				btnVoltar.setBackground(new Color(255, 255, 255));
				btnVoltar.setFocusPainted(false);
				btnVoltar.setBorder(null);
				btnVoltar.setFont(new Font("Tahoma", Font.PLAIN, 30));
				btnVoltar.setBounds(668, 777, 238, 70);
				btnVoltar.setBackground(new Color(202, 94, 97)); 
				contentPane.add(btnVoltar);
				
				btnVoltar.addActionListener(e -> {
				    TelaInicial telaInicial = new TelaInicial();
				    telaInicial.setVisible(true);
				});
				

	}
}
