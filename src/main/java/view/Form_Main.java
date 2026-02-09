package view;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Color;
import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JMenuBar;
import javax.swing.JSeparator;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.SwingConstants;

/**
 * ╔═══════════════════════════════════════════╗
 * ║  GESTION COMMERCIALE - APPLICATION MAIN  ║
 * ║  Software Engineer: Abdellah Bouskri     ║
 * ║  Version: 1.0.0                          ║
 * ║  2024/2025 - ILISI JEE Module            ║
 * ╚═══════════════════════════════════════════╝
 */
public class Form_Main extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	// Application Properties
	private static final String APP_TITLE = "🏢 Gestion Commerciale";
	private static final String APP_VERSION = "1.0.0";
	private static final String AUTHOR = "Abdellah Bouskri - Software Engineer";
	private static final Color PRIMARY_COLOR = new Color(41, 128, 185);      // Blue
	private static final Color SECONDARY_COLOR = new Color(52, 73, 94);      // Dark Blue
	private static final Color ACCENT_COLOR = new Color(230, 126, 34);       // Orange
	private static final Color SUCCESS_COLOR = new Color(46, 204, 113);      // Green
	private static final Color TEXT_COLOR = new Color(255, 255, 255);        // White

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Form_Main frame = new Form_Main();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame with professional styling.
	 */
	public Form_Main() {
		// Window Configuration
		setTitle(APP_TITLE + " - v" + APP_VERSION);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(50, 50, 800, 600);
		setResizable(false);
		setLocationRelativeTo(null);
		setIconImage(null);
		
		// Content Pane
		contentPane = new JPanel();
		contentPane.setBackground(new Color(236, 240, 241)); // Light gray background
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout());
		
		// ===== HEADER PANEL =====
		JPanel headerPanel = createHeaderPanel();
		contentPane.add(headerPanel, BorderLayout.NORTH);
		
		// ===== MENU BAR =====
		JMenuBar menuBar = createMenuBar();
		setJMenuBar(menuBar);
		
		// ===== MAIN CONTENT PANEL =====
		JPanel mainPanel = createMainContentPanel();
		contentPane.add(mainPanel, BorderLayout.CENTER);
		
		// ===== FOOTER PANEL =====
		JPanel footerPanel = createFooterPanel();
		contentPane.add(footerPanel, BorderLayout.SOUTH);
	}
	
	/**
	 * Creates the professional header panel with application info.
	 */
	private JPanel createHeaderPanel() {
		JPanel headerPanel = new JPanel();
		headerPanel.setBackground(PRIMARY_COLOR);
		headerPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 20, 15));
		headerPanel.setPreferredSize(new Dimension(0, 100));
		headerPanel.setBorder(new LineBorder(SECONDARY_COLOR, 2));
		
		// Title Label
		JLabel titleLabel = new JLabel("🏢 GESTION COMMERCIALE");
		titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
		titleLabel.setForeground(TEXT_COLOR);
		headerPanel.add(titleLabel);
		
		// Subtitle with version
		JLabel versionLabel = new JLabel(" • v" + APP_VERSION + " • Professional Edition");
		versionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
		versionLabel.setForeground(new Color(189, 195, 199));
		headerPanel.add(versionLabel);
		
		return headerPanel;
	}
	
	/**
	 * Creates the main content panel with welcome message.
	 */
	private JPanel createMainContentPanel() {
		JPanel mainPanel = new JPanel();
		mainPanel.setBackground(new Color(236, 240, 241));
		mainPanel.setBorder(new EmptyBorder(30, 50, 30, 50));
		mainPanel.setLayout(null);
		
		// Welcome Section
		JPanel welcomePanel = new JPanel();
		welcomePanel.setBounds(50, 30, 650, 200);
		welcomePanel.setBackground(Color.WHITE);
		welcomePanel.setBorder(new LineBorder(PRIMARY_COLOR, 2));
		welcomePanel.setLayout(null);
		mainPanel.add(welcomePanel);
		
		JLabel welcomeTitle = new JLabel("Bienvenue dans Gestion Commerciale");
		welcomeTitle.setFont(new Font("Segoe UI", Font.BOLD, 18));
		welcomeTitle.setForeground(PRIMARY_COLOR);
		welcomeTitle.setBounds(20, 15, 400, 25);
		welcomePanel.add(welcomeTitle);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(20, 45, 610, 2);
		welcomePanel.add(separator);
		
		JLabel description1 = new JLabel("📋 Cette application vous permet de gérer efficacement vos clients, produits et commandes.");
		description1.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		description1.setForeground(SECONDARY_COLOR);
		description1.setBounds(20, 60, 610, 20);
		welcomePanel.add(description1);
		
		JLabel description2 = new JLabel("🗄️ Powered by Hibernate ORM & MySQL Database");
		description2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		description2.setForeground(ACCENT_COLOR);
		description2.setBounds(20, 90, 610, 20);
		welcomePanel.add(description2);
		
		JLabel description3 = new JLabel("✅ Interface intuitive • ✅ Données sécurisées • ✅ Performances optimales");
		description3.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		description3.setForeground(SUCCESS_COLOR);
		description3.setBounds(20, 120, 610, 20);
		welcomePanel.add(description3);
		
		// Project Info Section
		JPanel infoPanel = new JPanel();
		infoPanel.setBounds(50, 250, 650, 120);
		infoPanel.setBackground(Color.WHITE);
		infoPanel.setBorder(new LineBorder(SECONDARY_COLOR, 1));
		infoPanel.setLayout(null);
		mainPanel.add(infoPanel);
		
		JLabel infoTitle = new JLabel("📚 Information Projet");
		infoTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
		infoTitle.setForeground(PRIMARY_COLOR);
		infoTitle.setBounds(15, 10, 200, 20);
		infoPanel.add(infoTitle);
		
		JLabel info1 = new JLabel("• Cycle d'ingénieur ILISI - 2ème année");
		info1.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		info1.setForeground(SECONDARY_COLOR);
		info1.setBounds(15, 35, 620, 15);
		infoPanel.add(info1);
		
		JLabel info2 = new JLabel("• Module JEE / Framework Hibernate 6.2.22");
		info2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		info2.setForeground(SECONDARY_COLOR);
		info2.setBounds(15, 55, 620, 15);
		infoPanel.add(info2);
		
		JLabel info3 = new JLabel("• Enseigné par Pr. Omar EL BEGGAR");
		info3.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		info3.setForeground(SECONDARY_COLOR);
		info3.setBounds(15, 75, 620, 15);
		infoPanel.add(info3);
		
		return mainPanel;
	}
	
	/**
	 * Creates the professional menu bar.
	 */
	private JMenuBar createMenuBar() {
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(SECONDARY_COLOR);
		menuBar.setForeground(TEXT_COLOR);
		
		// Main Menu
		JMenu mainMenu = new JMenu("📋 Gestion");
		mainMenu.setFont(new Font("Segoe UI", Font.BOLD, 12));
		mainMenu.setForeground(TEXT_COLOR);
		menuBar.add(mainMenu);
		
		// Client Management
		JMenuItem clientItem = new JMenuItem("👥 Gestion Client");
		clientItem.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		clientItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Form_Client().setVisible(true);
			}
		});
		mainMenu.add(clientItem);
		
		// Order Management
		JMenuItem orderItem = new JMenuItem("📦 Gestion Commande");
		orderItem.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		orderItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				new Form_Commande().setVisible(true);
			}
		});
		mainMenu.add(orderItem);
		
		mainMenu.addSeparator();
		
		// Exit
		JMenuItem exitItem = new JMenuItem("🚪 Quitter");
		exitItem.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		exitItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		mainMenu.add(exitItem);
		
		// About Menu
		JMenu aboutMenu = new JMenu("ℹ️ À Propos");
		aboutMenu.setFont(new Font("Segoe UI", Font.BOLD, 12));
		aboutMenu.setForeground(TEXT_COLOR);
		menuBar.add(aboutMenu);
		
		JMenuItem aboutItem = new JMenuItem("À Propos de l'Application");
		aboutItem.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		aboutItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				showAboutDialog();
			}
		});
		aboutMenu.add(aboutItem);
		
		return menuBar;
	}
	
	/**
	 * Creates the footer panel with status information.
	 */
	private JPanel createFooterPanel() {
		JPanel footerPanel = new JPanel();
		footerPanel.setBackground(SECONDARY_COLOR);
		footerPanel.setLayout(new BorderLayout());
		footerPanel.setBorder(new LineBorder(PRIMARY_COLOR, 1));
		footerPanel.setPreferredSize(new Dimension(0, 50));
		
		// Left side - Author info
		JLabel authorLabel = new JLabel("👨‍💻 " + AUTHOR);
		authorLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		authorLabel.setForeground(TEXT_COLOR);
		authorLabel.setBorder(new EmptyBorder(10, 15, 10, 10));
		footerPanel.add(authorLabel, BorderLayout.WEST);
		
		// Right side - Status
		JLabel statusLabel = new JLabel("✅ Status: Online • 🗄️ Database: Connected");
		statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		statusLabel.setForeground(SUCCESS_COLOR);
		statusLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		statusLabel.setBorder(new EmptyBorder(10, 10, 10, 15));
		footerPanel.add(statusLabel, BorderLayout.EAST);
		
		return footerPanel;
	}
	
	/**
	 * Shows the about dialog with application information.
	 */
	private void showAboutDialog() {
		String message = 
			"╔════════════════════════════════════════════════════╗\n" +
			"║         GESTION COMMERCIALE - v1.0.0              ║\n" +
			"╚════════════════════════════════════════════════════╝\n\n" +
			"👨‍💻 Développeur: Abdellah Bouskri\n" +
			"   Software Engineer & Java Developer\n\n" +
			"🎓 Formation: ILISI 2ème année\n" +
			"   Module: JEE / Framework Hibernate\n" +
			"   Enseignant: Pr. Omar EL BEGGAR\n\n" +
			"🛠️ Technologies:\n" +
			"   • Java 11+\n" +
			"   • Hibernate 6.2.22 (ORM)\n" +
			"   • MySQL 8.0.33\n" +
			"   • Java Swing (GUI)\n" +
			"   • Maven (Build Tool)\n\n" +
			"📊 Architecture:\n" +
			"   • Business Objects (BO)\n" +
			"   • Data Access Objects (DAO)\n" +
			"   • Data Transfer Objects (DTO)\n" +
			"   • Service Layer\n" +
			"   • Controller Layer\n" +
			"   • View Layer (Swing)\n\n" +
			"📄 Licence: Propriétaire ILISI\n" +
			"© 2024/2025 - Tous droits réservés";
		
		javax.swing.JOptionPane.showMessageDialog(
			this, 
			message, 
			"À Propos - Gestion Commerciale",
			javax.swing.JOptionPane.INFORMATION_MESSAGE
		);
	}
}
