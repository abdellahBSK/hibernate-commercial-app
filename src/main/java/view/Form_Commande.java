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
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;

import controller.ClientController;
import controller.CommandeController;
import controller.Ligne_commandeController;
import controller.ProduitController;
import dto.ClientDTO;
import dto.CommandeDTO;
import dto.ProduitDTO;
import dto.Ligne_CommandeDTO;
import exception.ClientNotFoundException;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.*;

import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.beans.PropertyChangeListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.beans.PropertyChangeEvent;
import java.awt.event.ItemListener;
import java.awt.event.ItemEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.DateFormatter;
import javax.swing.text.MaskFormatter;
import javax.swing.JFormattedTextField;

/**
 * ╔═══════════════════════════════════════════╗
 * ║   ORDER MANAGEMENT FORM - v1.0.0         ║
 * ║  Software Engineer: Abdellah Bouskri     ║
 * ╚═══════════════════════════════════════════╝
 */
public class Form_Commande extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JTextField textField_5;
	private JTextField textField_6;
	private JTextField textField_7;
	private JComboBox comboBox;
	private JTable table_1;
	private JTextField textField_8;
	private JFormattedTextField formattedTextField;
	
	// Color Palette
	private static final Color PRIMARY_COLOR = new Color(41, 128, 185);      // Blue
	private static final Color SECONDARY_COLOR = new Color(52, 73, 94);      // Dark Blue
	private static final Color ACCENT_COLOR = new Color(230, 126, 34);       // Orange
	private static final Color SUCCESS_COLOR = new Color(46, 204, 113);      // Green
	private static final Color DANGER_COLOR = new Color(231, 76, 60);        // Red
	private static final Color LIGHT_BG = new Color(236, 240, 241);          // Light Gray
	private static final Color TEXT_COLOR = new Color(255, 255, 255);        // White
	private static final Color DARK_TEXT = new Color(52, 73, 94);            // Dark text
	
	private void remplircombo() {
		comboBox.removeAllItems();
		comboBox.addItem("📦 Sélectionner un produit");
		for (ProduitDTO p: new ProduitController().getAllProduit())
			comboBox.addItem(p);
	}
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Form_Commande frame = new Form_Commande();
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
	public Form_Commande() {
		setResizable(false);
		setTitle("📦 Gestion des Commandes - v1.0.0");
		setBounds(50, 50, 900, 750);
		setLocationRelativeTo(null);
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent e) {
				CommandeDTO dto = new CommandeController().createCommande();	
				remplircombo();
			}
		});
		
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
	 * Creates the header panel.
	 */
	private JPanel createHeaderPanel() {
		JPanel headerPanel = new JPanel();
		headerPanel.setBackground(PRIMARY_COLOR);
		headerPanel.setLayout(new BorderLayout());
		headerPanel.setPreferredSize(new Dimension(0, 70));
		headerPanel.setBorder(new LineBorder(SECONDARY_COLOR, 2));
		
		JLabel titleLabel = new JLabel("📦 GESTION DES COMMANDES");
		titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
		titleLabel.setForeground(TEXT_COLOR);
		titleLabel.setBorder(new EmptyBorder(15, 20, 15, 20));
		headerPanel.add(titleLabel, BorderLayout.WEST);
		
		JLabel subtitleLabel = new JLabel("Créer • Gérer • Enregistrer");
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
		mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
		mainPanel.setLayout(null);
		
		// ===== CLIENT SELECTION PANEL =====
		JPanel clientPanel = new JPanel();
		clientPanel.setBounds(0, 0, 850, 140);
		clientPanel.setBackground(Color.WHITE);
		clientPanel.setBorder(new LineBorder(PRIMARY_COLOR, 2));
		clientPanel.setLayout(null);
		mainPanel.add(clientPanel);
		
		JLabel clientTitle = new JLabel("👤 Sélectionner le Client");
		clientTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
		clientTitle.setForeground(PRIMARY_COLOR);
		clientTitle.setBounds(15, 10, 200, 25);
		clientPanel.add(clientTitle);
		
		JSeparator separator1 = new JSeparator();
		separator1.setBounds(15, 38, 820, 2);
		clientPanel.add(separator1);
		
		// Client ID
		JLabel idClientLabel = new JLabel("ID Client:");
		idClientLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
		idClientLabel.setForeground(DARK_TEXT);
		idClientLabel.setBounds(15, 55, 70, 13);
		clientPanel.add(idClientLabel);
		
		textField_1 = createStyledTextField();
		textField_1.setBounds(100, 52, 80, 25);
		clientPanel.add(textField_1);
		
		JButton searchBtn = createStyledButton("🔍 Chercher", ACCENT_COLOR);
		searchBtn.setBounds(190, 52, 110, 25);
		clientPanel.add(searchBtn);
		
		// Client Name
		JLabel nomClientLabel = new JLabel("Nom:");
		nomClientLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
		nomClientLabel.setForeground(DARK_TEXT);
		nomClientLabel.setBounds(15, 95, 40, 13);
		clientPanel.add(nomClientLabel);
		
		textField_2 = createStyledTextField();
		textField_2.setEnabled(false);
		textField_2.setBounds(100, 92, 200, 25);
		clientPanel.add(textField_2);
		
		// Client Capital
		JLabel capitalLabel = new JLabel("Capital:");
		capitalLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
		capitalLabel.setForeground(DARK_TEXT);
		capitalLabel.setBounds(320, 95, 50, 13);
		clientPanel.add(capitalLabel);
		
		textField_3 = createStyledTextField();
		textField_3.setEnabled(false);
		textField_3.setBounds(385, 92, 120, 25);
		clientPanel.add(textField_3);
		
		// Client Address
		JLabel adresseLabel = new JLabel("Adresse:");
		adresseLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
		adresseLabel.setForeground(DARK_TEXT);
		adresseLabel.setBounds(525, 95, 60, 13);
		clientPanel.add(adresseLabel);
		
		textField_4 = createStyledTextField();
		textField_4.setEnabled(false);
		textField_4.setBounds(600, 92, 235, 25);
		clientPanel.add(textField_4);
		
		// Search action
		searchBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(!textField_1.getText().equals("")) {
					try {
						ClientDTO dto = new ClientController().getClientDTO(Integer.valueOf(textField_1.getText()));
						textField_2.setText(dto.getNom());
						textField_3.setText(String.valueOf(dto.getCapital()));
						textField_4.setText(dto.getAdresse());
						new CommandeController().associerClient(dto);
					}
					catch(ClientNotFoundException ex) {
						JOptionPane.showMessageDialog(null, "❌ " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
					}
				}
				else {
					JOptionPane.showMessageDialog(null, "⚠️ Veuillez entrer un ID valide!", "Validation", JOptionPane.WARNING_MESSAGE);
				}
			}
		});
		
		// ===== ORDER DATE PANEL =====
		JPanel datePanel = new JPanel();
		datePanel.setBounds(0, 155, 850, 60);
		datePanel.setBackground(Color.WHITE);
		datePanel.setBorder(new LineBorder(SECONDARY_COLOR, 1));
		datePanel.setLayout(null);
		mainPanel.add(datePanel);
		
		JLabel dateLabel = new JLabel("📅 Date de la Commande (YYYY-MM-DD):");
		dateLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
		dateLabel.setForeground(DARK_TEXT);
		dateLabel.setBounds(15, 15, 250, 13);
		datePanel.add(dateLabel);
		
		MaskFormatter mask = null;
		try {
			mask = new MaskFormatter("####-##-##");
			mask.setPlaceholderCharacter('_');
		} catch (ParseException e) {
			e.printStackTrace();
		}
		
		formattedTextField = new JFormattedTextField(mask);
		formattedTextField.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		formattedTextField.setBounds(280, 12, 150, 25);
		datePanel.add(formattedTextField);
		
		// ===== PRODUCTS PANEL =====
		JPanel productsPanel = new JPanel();
		productsPanel.setBounds(0, 220, 850, 120);
		productsPanel.setBackground(Color.WHITE);
		productsPanel.setBorder(new LineBorder(PRIMARY_COLOR, 2));
		productsPanel.setLayout(null);
		mainPanel.add(productsPanel);
		
		JLabel productsTitle = new JLabel("📦 Articles de la Commande");
		productsTitle.setFont(new Font("Segoe UI", Font.BOLD, 14));
		productsTitle.setForeground(PRIMARY_COLOR);
		productsTitle.setBounds(15, 10, 200, 25);
		productsPanel.add(productsTitle);
		
		JSeparator separator2 = new JSeparator();
		separator2.setBounds(15, 38, 820, 2);
		productsPanel.add(separator2);
		
		// Product Selection
		JLabel prodLabel = new JLabel("Produits:");
		prodLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
		prodLabel.setForeground(DARK_TEXT);
		prodLabel.setBounds(15, 55, 70, 13);
		productsPanel.add(prodLabel);
		
		comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"📦 Sélectionner un produit"}));
		comboBox.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		comboBox.setBounds(100, 52, 350, 25);
		productsPanel.add(comboBox);
		
		comboBox.addItemListener(new ItemListener() {
			public void itemStateChanged(ItemEvent e) {
				if (comboBox.getSelectedItem() != comboBox.getItemAt(0)) {
					ProduitDTO dto = (ProduitDTO) comboBox.getSelectedItem();
					textField_6.setText(dto.getLibelle());
					textField_7.setText(String.valueOf(dto.getPrix()));
				}
				else {
					textField_6.setText("");
					textField_7.setText("");
				}
			}
		});
		
		// Designation
		JLabel designLabel = new JLabel("Désignation:");
		designLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
		designLabel.setForeground(DARK_TEXT);
		designLabel.setBounds(15, 85, 80, 13);
		productsPanel.add(designLabel);
		
		textField_6 = createStyledTextField();
		textField_6.setEnabled(false);
		textField_6.setBounds(100, 82, 200, 25);
		productsPanel.add(textField_6);
		
		// Price
		JLabel priceLabel = new JLabel("Prix:");
		priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
		priceLabel.setForeground(DARK_TEXT);
		priceLabel.setBounds(320, 85, 40, 13);
		productsPanel.add(priceLabel);
		
		textField_7 = createStyledTextField();
		textField_7.setEnabled(false);
		textField_7.setBounds(370, 82, 80, 25);
		productsPanel.add(textField_7);
		
		// Quantity
		JLabel qtyLabel = new JLabel("Quantité:");
		qtyLabel.setFont(new Font("Segoe UI", Font.BOLD, 11));
		qtyLabel.setForeground(DARK_TEXT);
		qtyLabel.setBounds(475, 85, 70, 13);
		productsPanel.add(qtyLabel);
		
		textField_5 = createStyledTextField();
		textField_5.setText("1");
		textField_5.setHorizontalAlignment(SwingConstants.CENTER);
		textField_5.setBounds(555, 82, 50, 25);
		productsPanel.add(textField_5);
		
		JButton addBtn = createStyledButton("➕ Ajouter", SUCCESS_COLOR);
		addBtn.setBounds(620, 52, 110, 25);
		productsPanel.add(addBtn);
		
		// ===== ORDER LINES TABLE =====
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(0, 350, 850, 200);
		mainPanel.add(scrollPane);
		
		table_1 = new JTable();
		Vector<Vector<Object>> data = new Vector<Vector<Object>>();
		Vector<String> titles = new Vector<String>();
		List<String> liste = List.of("Référence", "Désignation", "QTE", "Prix", "Sous Total");
		titles.addAll(liste);
		table_1.setModel(new DefaultTableModel(data, titles));
		table_1.setFont(new Font("Segoe UI", Font.PLAIN, 11));
		table_1.getTableHeader().setBackground(PRIMARY_COLOR);
		table_1.getTableHeader().setForeground(Color.WHITE);
		scrollPane.setViewportView(table_1);
		
		// ===== TOTAL PANEL =====
		JPanel totalPanel = new JPanel();
		totalPanel.setBounds(0, 560, 850, 50);
		totalPanel.setBackground(Color.WHITE);
		totalPanel.setBorder(new LineBorder(SECONDARY_COLOR, 1));
		totalPanel.setLayout(null);
		mainPanel.add(totalPanel);
		
		JLabel totalLabel = new JLabel("💰 Total de la Commande:");
		totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
		totalLabel.setForeground(PRIMARY_COLOR);
		totalLabel.setBounds(600, 12, 150, 25);
		totalPanel.add(totalLabel);
		
		textField_8 = new JTextField();
		textField_8.setEditable(false);
		textField_8.setFont(new Font("Segoe UI", Font.BOLD, 14));
		textField_8.setForeground(SUCCESS_COLOR);
		textField_8.setBackground(new Color(236, 240, 241));
		textField_8.setBounds(760, 12, 75, 25);
		totalPanel.add(textField_8);
		textField_8.setColumns(10);
		
		// Action Buttons
		JButton saveBtn = createStyledButton("💾 Enregistrer", SUCCESS_COLOR);
		saveBtn.setBounds(620, 620, 120, 30);
		mainPanel.add(saveBtn);
		
		JButton resetBtn = createStyledButton("🔄 Réinitialiser", DANGER_COLOR);
		resetBtn.setBounds(750, 620, 100, 30);
		mainPanel.add(resetBtn);
		
		// Add product action
		addBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DefaultTableModel model = (DefaultTableModel) table_1.getModel();
				if(comboBox.getSelectedIndex() != 0) {
					ProduitDTO pdto = (ProduitDTO) comboBox.getSelectedItem();
					if(new Ligne_commandeController().exists(pdto)) {
						JOptionPane.showMessageDialog(null, "⚠️ Produit déjà ajouté à la commande!", "Attention", JOptionPane.WARNING_MESSAGE);
					}
					else {
						int qt = Integer.valueOf(textField_5.getText());
						Ligne_CommandeDTO ligne = new Ligne_commandeController().newLigne(qt, pdto);
						if(ligne != null) {
							Vector<Object> row = new Vector<Object>();
							row.add(ligne.getProduit().getId());
							row.add(ligne.getProduit().getLibelle());
							row.add(ligne.getQuantite()); 
							row.add(ligne.getProduit().getPrix()); 
							row.add(ligne.getSous_total());
							model.addRow(row);
							new CommandeController().ajouterLigne(ligne);
							textField_8.setText(String.valueOf(new CommandeController().getCommande().getTotal()));
						}
						else {
							JOptionPane.showMessageDialog(null, "❌ Quantité insuffisante en stock!", "Erreur", JOptionPane.ERROR_MESSAGE);
						}
					}
				}
				else {
					JOptionPane.showMessageDialog(null, "⚠️ Veuillez sélectionner un produit!", "Validation", JOptionPane.WARNING_MESSAGE);
				}
			}
		});
		
		// Save order action
		saveBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CommandeController ctr = new CommandeController();
				if(formattedTextField.getText().equals("____-__-__") || textField_2.getText().equals("") || table_1.getModel().getRowCount() == 0) {
					JOptionPane.showMessageDialog(null, "⚠️ Veuillez compléter tous les champs!", "Validation", JOptionPane.WARNING_MESSAGE);
				}
				else {
					SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
					java.util.Date date = null;
					try {
						date = formatter.parse(formattedTextField.getText());
						new CommandeController().getCommande().setDatecmd(date);
						ctr.saveCommande(ctr.getCommande());
						JOptionPane.showMessageDialog(null, "✅ Commande enregistrée avec succès!", "Succès", JOptionPane.INFORMATION_MESSAGE);
						new ProduitController().decrease_stock();
						remplircombo();
						new CommandeController().initialiserCommande();
						resetForm();
					} 
					catch (ParseException e1) {
						e1.printStackTrace();
					}
				}
			}
		});
		
		// Reset form action
		resetBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resetForm();
			}
		});
		
		return mainPanel;
	}
	
	/**
	 * Resets the form to initial state.
	 */
	private void resetForm() {
		formattedTextField.setValue(null);
		textField_1.setText("");
		textField_2.setText("");
		textField_3.setText("");
		textField_4.setText("");
		textField_5.setText("1");
		textField_6.setText("");
		textField_7.setText("");
		textField_8.setText("");
		comboBox.setSelectedIndex(0);
		DefaultTableModel model = (DefaultTableModel) table_1.getModel();
		model.setRowCount(0);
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
		
		JLabel infoLabel = new JLabel("💡 Astuce: Utilisez le format YYYY-MM-DD pour la date");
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
