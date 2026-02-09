package view;

import java.awt.EventQueue;
import java.awt.TextField;
import java.awt.Font;
import java.awt.Color;
import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;

import controller.ClientController;
import dto.ClientDTO;
import exception.ClientNotFoundException;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

/**
 * ╔═══════════════════════════════════════════╗
 * ║    CLIENT MANAGEMENT FORM - v1.0.0       ║
 * ║  Software Engineer: Abdellah Bouskri     ║
 * ╚═══════════════════════════════════════════╝
 */
public class Form_Client extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JButton btnNewButton;
	private JButton btnNewButton_1;
	private JButton btnNewButton_2;
	private JButton btnNewButton_3;
	private JButton btnNewButton_4;
	private JPanel panel;
	private JPanel panel_1;
	
	// Color Palette
	private static final Color PRIMARY_COLOR = new Color(41, 128, 185);      // Blue
	private static final Color SECONDARY_COLOR = new Color(52, 73, 94);      // Dark Blue
	private static final Color ACCENT_COLOR = new Color(230, 126, 34);       // Orange
	private static final Color SUCCESS_COLOR = new Color(46, 204, 113);      // Green
	private static final Color DANGER_COLOR = new Color(231, 76, 60);        // Red
	private static final Color LIGHT_BG = new Color(236, 240, 241);          // Light Gray
	private static final Color TEXT_COLOR = new Color(255, 255, 255);        // White
	private static final Color DARK_TEXT = new Color(52, 73, 94);            // Dark text

	public void effacerText() {
		textField_3.setText("");
		textField.setText("");
		textField_1.setText("");
		textField_2.setText("");
	}
	
	public void activerText() {
		textField.setEnabled(true);
		textField_1.setEnabled(true);
		textField_2.setEnabled(true);
	}
	
	public boolean isInteger(String s) {
		try {
			Integer.parseInt(s);
			return true;
		}
		catch(NumberFormatException e) {
			return false;
		}
	}
	
	public boolean isDouble(String s) {
		try {
			Double.parseDouble(s);
			return true;
		}
		catch(NumberFormatException e) {
			return false;
		}
	}
	
	public void desactiverText() {
		textField.setEnabled(false);
		textField_1.setEnabled(false);
		textField_2.setEnabled(false);
	}
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Form_Client frame = new Form_Client();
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
	public Form_Client() {
		setTitle("👥 Gestion des Clients - v1.0.0");
		setBounds(50, 50, 750, 550);
		setResizable(false);
		setLocationRelativeTo(null);
		
		contentPane = new JPanel();
		contentPane.setBackground(LIGHT_BG);
		contentPane.setBorder(new EmptyBorder(0, 0, 0, 0));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout());
		
		// ===== HEADER PANEL =====
		JPanel headerPanel = createHeaderPanel();
		contentPane.add(headerPanel, BorderLayout.NORTH);
		
		// ===== MAIN CONTENT PANEL =====
		JPanel mainPanel = createMainContentPanel();
		contentPane.add(mainPanel, BorderLayout.CENTER);
		
		// ===== FOOTER PANEL =====
		JPanel footerPanel = createFooterPanel();
		contentPane.add(footerPanel, BorderLayout.SOUTH);
	}
	
	/**
	 * Creates the header panel with title.
	 */
	private JPanel createHeaderPanel() {
		JPanel headerPanel = new JPanel();
		headerPanel.setBackground(PRIMARY_COLOR);
		headerPanel.setLayout(new BorderLayout());
		headerPanel.setPreferredSize(new Dimension(0, 70));
		headerPanel.setBorder(new LineBorder(SECONDARY_COLOR, 2));
		
		JLabel titleLabel = new JLabel("👥 GESTION DES CLIENTS");
		titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
		titleLabel.setForeground(TEXT_COLOR);
		titleLabel.setBorder(new EmptyBorder(15, 20, 15, 20));
		headerPanel.add(titleLabel, BorderLayout.WEST);
		
		JLabel subtitleLabel = new JLabel("Ajouter • Modifier • Supprimer • Rechercher");
		subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
		subtitleLabel.setForeground(new Color(189, 195, 199));
		subtitleLabel.setBorder(new EmptyBorder(15, 20, 15, 20));
		headerPanel.add(subtitleLabel, BorderLayout.EAST);
		
		return headerPanel;
	}
	
	/**
	 * Creates the main content panel.
	 */
	private JPanel createMainContentPanel() {
		JPanel mainPanel = new JPanel();
		mainPanel.setBackground(LIGHT_BG);
		mainPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
		mainPanel.setLayout(null);
		
		// ===== SEARCH PANEL =====
		JPanel searchPanel = new JPanel();
		searchPanel.setBounds(0, 0, 700, 100);
		searchPanel.setBackground(Color.WHITE);
		searchPanel.setBorder(new LineBorder(PRIMARY_COLOR, 2));
		searchPanel.setLayout(null);
		mainPanel.add(searchPanel);
		
		JLabel searchTitle = new JLabel("🔍 Rechercher un Client");
		searchTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
		searchTitle.setForeground(PRIMARY_COLOR);
		searchTitle.setBounds(15, 10, 200, 25);
		searchPanel.add(searchTitle);
		
		JLabel idLabel = new JLabel("ID Client:");
		idLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		idLabel.setForeground(DARK_TEXT);
		idLabel.setBounds(15, 45, 60, 13);
		searchPanel.add(idLabel);
		
		textField_3 = new JTextField();
		textField_3.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		textField_3.setBounds(85, 42, 100, 25);
		searchPanel.add(textField_3);
		textField_3.setColumns(10);
		
		btnNewButton_3 = createStyledButton("🔍 Chercher", ACCENT_COLOR);
		btnNewButton_3.setBounds(195, 42, 110, 25);
		searchPanel.add(btnNewButton_3);
		
		btnNewButton_4 = createStyledButton("➕ Nouveau", SUCCESS_COLOR);
		btnNewButton_4.setBounds(315, 42, 110, 25);
		searchPanel.add(btnNewButton_4);
		
		// ===== FORM PANEL =====
		JPanel formPanel = new JPanel();
		formPanel.setBounds(0, 120, 700, 250);
		formPanel.setBackground(Color.WHITE);
		formPanel.setBorder(new LineBorder(SECONDARY_COLOR, 2));
		formPanel.setLayout(null);
		mainPanel.add(formPanel);
		
		JLabel formTitle = new JLabel("📝 Détails du Client");
		formTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
		formTitle.setForeground(PRIMARY_COLOR);
		formTitle.setBounds(15, 10, 200, 25);
		formPanel.add(formTitle);
		
		JSeparator separator = new JSeparator();
		separator.setBounds(15, 40, 670, 2);
		formPanel.add(separator);
		
		// Nom
		JLabel nomLabel = new JLabel("Nom:");
		nomLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
		nomLabel.setForeground(DARK_TEXT);
		nomLabel.setBounds(15, 60, 45, 13);
		formPanel.add(nomLabel);
		
		textField = createStyledTextField();
		textField.setBounds(85, 57, 300, 25);
		formPanel.add(textField);
		
		// Capital
		JLabel capitalLabel = new JLabel("Capital:");
		capitalLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
		capitalLabel.setForeground(DARK_TEXT);
		capitalLabel.setBounds(415, 60, 45, 13);
		formPanel.add(capitalLabel);
		
		textField_1 = createStyledTextField();
		textField_1.setBounds(485, 57, 200, 25);
		formPanel.add(textField_1);
		
		// Adresse
		JLabel adresseLabel = new JLabel("Adresse:");
		adresseLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
		adresseLabel.setForeground(DARK_TEXT);
		adresseLabel.setBounds(15, 110, 60, 13);
		formPanel.add(adresseLabel);
		
		textField_2 = createStyledTextField();
		textField_2.setBounds(85, 107, 600, 25);
		formPanel.add(textField_2);
		
		// Action Buttons
		btnNewButton = createStyledButton("💾 Ajouter", SUCCESS_COLOR);
		btnNewButton.setBounds(85, 180, 100, 30);
		formPanel.add(btnNewButton);
		btnNewButton.setEnabled(false);
		
		btnNewButton_1 = createStyledButton("✏️ Modifier", ACCENT_COLOR);
		btnNewButton_1.setBounds(195, 180, 100, 30);
		formPanel.add(btnNewButton_1);
		btnNewButton_1.setEnabled(false);
		
		btnNewButton_2 = createStyledButton("🗑️ Supprimer", DANGER_COLOR);
		btnNewButton_2.setBounds(305, 180, 110, 30);
		formPanel.add(btnNewButton_2);
		btnNewButton_2.setEnabled(false);
		
		// ===== ACTION LISTENERS =====
		btnNewButton_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				activerText();
				btnNewButton.setEnabled(true);
				textField_3.setText("");
				textField_3.setEnabled(false);
				btnNewButton_3.setEnabled(false);
			}
		});
		
		btnNewButton_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(isInteger(textField_3.getText())) {
					activerText();
					btnNewButton.setEnabled(false);
					try {
						ClientDTO dto = new ClientController().getClientDTO(Integer.valueOf(textField_3.getText()));
						textField.setText(dto.getNom());
						textField_1.setText(String.valueOf(dto.getCapital()));
						textField_2.setText(dto.getAdresse());
						btnNewButton_1.setEnabled(true);
						btnNewButton_2.setEnabled(true);
					}
					catch(ClientNotFoundException ex) {
						textField.setText("");
						textField_1.setText("");
						textField_2.setText("");
						desactiverText();
						btnNewButton_1.setEnabled(false);
						btnNewButton_2.setEnabled(false);
						JOptionPane.showMessageDialog(null, ex.getMessage(), "❌ Erreur", JOptionPane.ERROR_MESSAGE);
					}
				}
				else {
					JOptionPane.showMessageDialog(null, "Veuillez entrer un ID de client valide!", "⚠️ Validation", JOptionPane.WARNING_MESSAGE);
				}
			}
		});
		
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(isDouble(textField_1.getText())) {
					new ClientController().ajouterClient(new ClientDTO(textField.getText(), Double.valueOf(textField_1.getText()), textField_2.getText()));
					JOptionPane.showMessageDialog(null, "✅ Client ajouté avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
					effacerText();
					textField_3.setEnabled(true);
					btnNewButton_3.setEnabled(true);
					desactiverText();
					btnNewButton.setEnabled(false);
				}
				else {
					JOptionPane.showMessageDialog(null, "❌ Erreur: Le capital doit être un nombre réel!", "Validation", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(isDouble(textField_1.getText())) {
					new ClientController().modifierClient(
						new ClientDTO(textField.getText(), Double.valueOf(textField_1.getText()), textField_2.getText()),
						Integer.valueOf(textField_3.getText())
					);
					JOptionPane.showMessageDialog(null, "✅ Client modifié avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
					effacerText();
					btnNewButton_1.setEnabled(false);
					btnNewButton_2.setEnabled(false);
					desactiverText();
				}
				else {
					JOptionPane.showMessageDialog(null, "❌ Erreur: Le capital doit être un nombre réel!", "Validation", JOptionPane.ERROR_MESSAGE);
				}
			}
		});
		
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int choice = JOptionPane.showConfirmDialog(null, "⚠️ Êtes-vous sûr de vouloir supprimer ce client?", "Confirmation", JOptionPane.YES_NO_OPTION);
				if(choice == JOptionPane.YES_OPTION) {
					boolean res = new ClientController().supprimerClient(Integer.valueOf(textField_3.getText()));
					if(res) {
						JOptionPane.showMessageDialog(null, "✅ Client supprimé avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
						effacerText();
						btnNewButton_1.setEnabled(false);
						btnNewButton_2.setEnabled(false);
						desactiverText();
					}
					else {
						JOptionPane.showMessageDialog(null, "❌ Impossible: Ce client a déjà passé des commandes!", "Erreur", JOptionPane.ERROR_MESSAGE);
					}
				}
			}
		});
		
		return mainPanel;
	}
	
	/**
	 * Creates the footer panel.
	 */
	private JPanel createFooterPanel() {
		JPanel footerPanel = new JPanel();
		footerPanel.setBackground(SECONDARY_COLOR);
		footerPanel.setLayout(new BorderLayout());
		footerPanel.setBorder(new LineBorder(PRIMARY_COLOR, 1));
		footerPanel.setPreferredSize(new Dimension(0, 40));
		
		JLabel infoLabel = new JLabel("💡 Tip: Utilisez l'ID pour rechercher un client existant");
		infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 10));
		infoLabel.setForeground(new Color(189, 195, 199));
		infoLabel.setBorder(new EmptyBorder(10, 15, 10, 10));
		footerPanel.add(infoLabel, BorderLayout.WEST);
		
		JLabel statusLabel = new JLabel("👨‍💻 Abdellah Bouskri - Software Engineer");
		statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 10));
		statusLabel.setForeground(TEXT_COLOR);
		statusLabel.setHorizontalAlignment(SwingConstants.RIGHT);
		statusLabel.setBorder(new EmptyBorder(10, 10, 10, 15));
		footerPanel.add(statusLabel, BorderLayout.EAST);
		
		return footerPanel;
	}
	
	/**
	 * Helper method to create styled text fields.
	 */
	private JTextField createStyledTextField() {
		JTextField tf = new JTextField();
		tf.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		tf.setBorder(new LineBorder(new Color(189, 195, 199), 1));
		tf.setEnabled(false);
		return tf;
	}
	
	/**
	 * Helper method to create styled buttons.
	 */
	private JButton createStyledButton(String text, Color bgColor) {
		JButton btn = new JButton(text);
		btn.setFont(new Font("Segoe UI", Font.BOLD, 11));
		btn.setBackground(bgColor);
		btn.setForeground(Color.WHITE);
		btn.setBorder(new LineBorder(bgColor, 1));
		btn.setFocusPainted(false);
		btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
		return btn;
	}
}
