package screens;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Dimension;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Image;
import java.awt.Dialog.ModalityType;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import javax.swing.JButton;
import javax.swing.border.BevelBorder;

public class TelaInicial extends JFrame {

	private static final long serialVersionUID = 1L;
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
		setSize(new Dimension(944, 646));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(106, 106, 115));
		contentPane.setPreferredSize(new Dimension(1920, 1080));
		contentPane.setBorder(null);
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		 setExtendedState(JFrame.MAXIMIZED_BOTH);
		 setLocationRelativeTo(null);
		
			JLabel lblNewLabel = new JLabel("Capital");
			lblNewLabel.setFont(new Font("Amiri", Font.BOLD, 150));
			lblNewLabel.setBounds(495, 347, 497, 220);
			contentPane.add(lblNewLabel);
			
			JLabel lblSync = new JLabel("Sync");
			lblSync.setForeground(new Color(215, 146, 104));
			lblSync.setFont(new Font("Amiri", Font.BOLD, 150));
			lblSync.setBounds(958, 347, 336, 220);
			contentPane.add(lblSync);
			
			JLabel lblImagem = new JLabel("");
			lblImagem.setFont(new Font("Tahoma", Font.PLAIN, 99));
			lblImagem.setBounds(1259, 360, 280, 192);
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
			
			JLabel lblNewLabel_1 = new JLabel("Inteligência que conecta, gestão que direciona");
			lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 35));
			lblNewLabel_1.setBounds(602, 542, 728, 52);
			contentPane.add(lblNewLabel_1);
			
			JButton btnComecar = new JButton("Comece Agora");
			btnComecar.setForeground(new Color(0, 0, 0));
			btnComecar.setBackground(new Color(255, 255, 255));
			btnComecar.setFocusPainted(false);
			btnComecar.setBorder(null);
			btnComecar.setFont(new Font("Tahoma", Font.BOLD, 35));
			btnComecar.setBounds(793, 675, 343, 109);
			btnComecar.setBackground(new Color(215, 146, 104)); 
			contentPane.add(btnComecar);
			
			btnComecar.addActionListener(e -> {
			    TelaInfo telaInfo = new TelaInfo();
			    telaInfo.setVisible(true);
			});
	}
}
