/* -*- c-basic-offset: 3 -*-
 * @(#)Splash.java		ARIANE		2001-07-09
 *
 * PANTHEON Project
 *
 * GREYC IMAGE
 * 6 Boulevard Mar�chal Juin
 * F-14050 Caen Cedex France
 *
 * This file is free software. You can use it, distribute it
 * and/or modify it. However, the entire risk to the quality
 * and performance of this program is with you.
 *
 * Please email any bugs, comments, and/or additions to this file to:
 * Regis.Clouard@greyc.ismra.fr
 * http://www.greyc.ismra.fr/~regis
 */
/*
 * (C)Regis Clouard  - 2001-10-16
 */
package k5keditor.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JWindow;
import javax.swing.border.EtchedBorder;

public class SplashScreen extends JWindow {
	static final long serialVersionUID = 1;
	protected ProgressBar progressBar = new ProgressBar();
	protected final ClassLoader classLoader;

	/**
	 * Construit la fenetre du Splash.
	 * 
	 * @param iconName
	 *            le nom de l'image affich�e au centre.
	 */
	public SplashScreen(String iconName) {
		classLoader = this.getClass().getClassLoader();
		final ImageIcon splashImage = new ImageIcon(classLoader.getResource(iconName));
		final JLabel splashButton = new JLabel("");

		if (splashImage != null) {
			final int imgWidth = splashImage.getIconWidth();
			final int imgHeight = splashImage.getIconHeight();
			final Dimension scrSize = Toolkit.getDefaultToolkit().getScreenSize();
			setLocation(scrSize.width / 2 - imgWidth / 2, scrSize.height / 2 - imgHeight / 2);
			splashButton.setIcon(splashImage);
		}

		setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
		getContentPane().setLayout(new BorderLayout(0, 0));
		getContentPane().add(splashButton, BorderLayout.CENTER);
		getContentPane().add(progressBar, BorderLayout.SOUTH);
		pack();
	}

	/**
	 * Affiche un texte dans la progressBar. et le niveau de remplissage de la
	 * jauge.
	 * 
	 * @param s
	 *            une chaine de caractere courte.
	 * @param percent
	 *            le pourcentage de remplissage.
	 */
	public void showProgress(String s, int percent) {
		progressBar.showStatus(s);
		progressBar.showProgress(percent);
	}

	/**
	 * Affiche ou efface la fenetre supportant le Splash screen de l'ecran.
	 * 
	 * @param b
	 *            true affiche, false efface.
	 */
	@Override
	public void setVisible(boolean b) {
		super.setVisible(b);
	}

	/**
	 * Classe permettant l'affichage d'une StatusBar avec une jauge de
	 * progression.
	 */
	protected class ProgressBar extends JPanel {
		static final long serialVersionUID = 1;
		protected JLabel msg = new JLabel();
		protected JProgressBar progress = new JProgressBar();

		/**
		 * Construit une barre de progression.
		 */
		public ProgressBar() {
			progress.setMinimum(0);
			progress.setMaximum(100);
			progress.setMinimumSize(new Dimension(100, 20));
			progress.setSize(new Dimension(100, 20));
			msg.setMinimumSize(new Dimension(326, 20));
			msg.setSize(new Dimension(326, 20));
			msg.setFont(new Font("Dialog", Font.PLAIN, 10));
			msg.setForeground(Color.black);
			setLayout(new BorderLayout());
			setBorder(new EtchedBorder(EtchedBorder.LOWERED));
			add(msg, BorderLayout.CENTER);
			add(progress, BorderLayout.EAST);
		}

		/**
		 * Affiche un texte dans la progressBar.
		 * 
		 * @param s
		 *            une chaine de caractere courte.
		 */
		public void showStatus(String s) {
			msg.setText(s);
			paintImmediately(getBounds());
		}

		/**
		 * Affiche la jauge en fonction de la valeur de remplissage donn�e.
		 * 
		 * @param percent
		 *            le pourcentage de remplissage.
		 */
		public void showProgress(int percent) {
			progress.setValue(percent);
		}

	}
}
