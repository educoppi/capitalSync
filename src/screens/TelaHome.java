package screens;

import java.awt.Color;


import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

import org.jfree.chart.labels.StandardPieSectionLabelGenerator;
import org.jfree.chart.plot.PiePlot;

import java.time.Month;
import java.util.Map;
import java.util.TreeMap;

import org.jfree.chart.plot.CategoryPlot;
import org.jfree.data.category.DefaultCategoryDataset;

import Entities.Movimentacao;
import Entities.Pessoa;

public class TelaHome extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	public static void main(String[] args) {
		EventQueue.invokeLater(() -> {
			try {
				//TelaHome frame = new TelaHome(pessoa);
				//frame.setVisible(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		});
	}

	public TelaHome(Pessoa pessoa) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);

		contentPane = new JPanel();
		contentPane.setPreferredSize(new Dimension(1920, 1080));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setBackground(new Color(106, 106, 115));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		setExtendedState(JFrame.MAXIMIZED_BOTH);

		JLabel lblNewLabel = new JLabel("Home");
		lblNewLabel.setForeground(Color.WHITE);
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblNewLabel.setBounds(557, 71, 135, 49);
		contentPane.add(lblNewLabel);

		ImageIcon logoIcon = new ImageIcon(getClass().getResource("/img/logo.png"));
		Image logoImg = logoIcon.getImage();
		Image logoRedimensionada = logoImg.getScaledInstance(250, 150, Image.SCALE_SMOOTH);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(53, 53, 53));
		panel.setBounds(0, 0, 458, 1080);
		contentPane.add(panel);
		panel.setLayout(null);

		JLabel lblHome = new JLabel("Home");
		lblHome.setForeground(Color.WHITE);
		lblHome.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblHome.setBounds(137, 323, 135, 49);
		panel.add(lblHome);

		JLabel lblHistorico = new JLabel("Histórico");
		lblHistorico.setForeground(Color.WHITE);
		lblHistorico.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblHistorico.setBounds(118, 433, 181, 49);
		panel.add(lblHistorico);
		
		lblHistorico.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		    	
		    	TelaHistorico telaHistorico = new TelaHistorico(pessoa);
		    	telaHistorico.setVisible(true);
		    	dispose();
		    }
		});

		JLabel lblConfiguracoes = new JLabel("Configurações");
		lblConfiguracoes.setForeground(Color.WHITE);
		lblConfiguracoes.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblConfiguracoes.setBounds(75, 529, 288, 49);
		panel.add(lblConfiguracoes);
		
		lblConfiguracoes.addMouseListener(new MouseAdapter() {
		    @Override
		    public void mouseClicked(MouseEvent e) {
		    	
		    	TelaConfig telaConfig = new TelaConfig(pessoa);
		    	telaConfig.setVisible(true);
		    	dispose();
		    }
		});

		JLabel lblImagem = new JLabel();
		lblImagem.setBounds(89, 54, 250, 150);
		lblImagem.setIcon(new ImageIcon(logoRedimensionada));
		panel.add(lblImagem);

		JButton btnVoltar = new JButton("Sair");
		btnVoltar.setBounds(101, 677, 238, 70);
		btnVoltar.setForeground(Color.BLACK);
		btnVoltar.setBackground(new Color(202, 94, 97));
		btnVoltar.setFocusPainted(false);
		btnVoltar.setBorder(null);
		btnVoltar.setFont(new Font("Tahoma", Font.PLAIN, 30));
		panel.add(btnVoltar);

		JLabel lblValorSalarial = new JLabel("Renda Líquida:");
		lblValorSalarial.setForeground(Color.BLACK);
		lblValorSalarial.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblValorSalarial.setBounds(557, 181, 250, 49);
		contentPane.add(lblValorSalarial);
		
		// cria a variavel renda liquida unindo os valores de necessidade, desejo e investimento
		
		double rendaLiquida = pessoa.getNecessidades() + pessoa.getDesejos() + pessoa.getInvestimentos();

		JLabel lblSalario = new JLabel("R$ " + rendaLiquida);
		lblSalario.setForeground(new Color(114, 194, 128));
		lblSalario.setFont(new Font("Tahoma", Font.BOLD, 40));
		lblSalario.setBounds(557, 253, 299, 49);
		contentPane.add(lblSalario);
		
		JLabel lblTipoGestao = new JLabel(pessoa.getTipoGestao());
		lblTipoGestao.setFont(new Font("Tahoma", Font.BOLD, 30));
		lblTipoGestao.setBounds(705, 415, 250, 49);
		contentPane.add(lblTipoGestao);

		double salario = pessoa.getSalario();

		DefaultPieDataset<String> dataset = new DefaultPieDataset<>();

		switch (pessoa.getTipoGestao()) {

		    case "50/30/20":
		        dataset.setValue("Necessidades", pessoa.getNecessidades());
		        dataset.setValue("Desejos", pessoa.getDesejos());
		        dataset.setValue("Investimentos", pessoa.getInvestimentos());
		        break;

		    case "70/30":
		        dataset.setValue("Gastos", pessoa.getNecessidades());
		        dataset.setValue("Investimentos", pessoa.getInvestimentos());
		        break;

		    case "60/40":
		        dataset.setValue("Gastos", pessoa.getNecessidades());
		        dataset.setValue("Investimentos", pessoa.getInvestimentos());
		        break;
		}

		JFreeChart grafico = ChartFactory.createPieChart(
		        "Distribuição do Salário",
		        dataset,
		        true,
		        true,
		        false
		);
		
		PiePlot<?> plot = (PiePlot<?>) grafico.getPlot();

		plot.setLabelGenerator(
		    new StandardPieSectionLabelGenerator(
		        "{0}: R$ {1} ({2})"
		    )
		);

		ChartPanel chartPanel = new ChartPanel(grafico);
		chartPanel.setBounds(470, 390, 617, 501);

		contentPane.add(chartPanel);
		
		JLabel lblGesto = new JLabel("Gestão:");
		lblGesto.setForeground(Color.BLACK);
		lblGesto.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblGesto.setBounds(557, 396, 250, 49);
		contentPane.add(lblGesto);
		
		// Agrupa os gastos por mês
		Map<Integer, Double> gastosPorMes = new TreeMap<>();

		for (Movimentacao mov : pessoa.getHistorico()) {

		    int mes = mov.getDataHora().getMonthValue();

		    gastosPorMes.put(
		        mes,
		        gastosPorMes.getOrDefault(mes, 0.0) + mov.getValor()
		    );
		}

		// Dataset do gráfico mensal
		DefaultCategoryDataset datasetMensal = new DefaultCategoryDataset();

		for (Map.Entry<Integer, Double> entry : gastosPorMes.entrySet()) {

		    String nomeMes = Month.of(entry.getKey()).name();

		    datasetMensal.addValue(
		        entry.getValue(),
		        "Gastos",
		        nomeMes
		    );
		}

		// Cria gráfico de barras
		JFreeChart graficoMensal = ChartFactory.createBarChart(
		        "Gastos por Mês",
		        "Mês",
		        "Valor (R$)",
		        datasetMensal
		);

		// Personalização
		CategoryPlot plotMensal =
		        (CategoryPlot) graficoMensal.getPlot();

		plotMensal.setBackgroundPaint(Color.WHITE);

		// Painel do gráfico
		ChartPanel chartMensal = new ChartPanel(graficoMensal);
		chartMensal.setBounds(1114, 390, 600, 430);

		contentPane.add(chartMensal);
		
		JButton btnAtividade = new JButton("Nova Atividade");
		btnAtividade.setForeground(new Color(0, 0, 0));
		btnAtividade.setBackground(new Color(255, 255, 255));
		btnAtividade.setFocusPainted(false);
		btnAtividade.setBorder(null);
		btnAtividade.setFont(new Font("Tahoma", Font.PLAIN, 30));
		btnAtividade.setBounds(1214, 246, 238, 70);
		btnAtividade.setBackground(new Color (255, 255, 255)); 
		contentPane.add(btnAtividade);
		
		btnAtividade.addActionListener(e -> {
		    TelaNovaAtividade telaNovaAtividade = new TelaNovaAtividade(pessoa);
		    telaNovaAtividade.setVisible(true);
		    dispose();
		});
		
		btnVoltar.addActionListener(e -> {
			TelaInicial telaInicial = new TelaInicial();
			telaInicial.setVisible(true);
			dispose();
		});
		
	}
}