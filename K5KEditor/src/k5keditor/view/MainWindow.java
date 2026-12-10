package k5keditor.view;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JSeparator;
import javax.swing.JToolBar;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import k5keditor.K5KEditor;
import k5keditor.utils.Constant;
import k5keditor.view.contrib.generator.SignalWindow;
//import k5keditor.view.contrib.leiter.LeiterWindow;
import k5keditor.view.dca.DcaWindow;
import k5keditor.view.dcf.DcfWindow;
import k5keditor.view.dco.DcoWindow;
import k5keditor.view.eq.EqWindow;
import k5keditor.view.formantFilter.FormantFilterWindow;
import k5keditor.view.harmonic.HarmonicWindow;
import k5keditor.view.lfo.LfoWindow;
import k5keditor.view.library.LibraryWindow;
import k5keditor.view.menu.CopySourceListener;
import k5keditor.view.menu.ExportKa1ToSyxListener;
import k5keditor.view.menu.NewSourceListener;
import k5keditor.view.menu.NewToneListener;
import k5keditor.view.menu.OpenSourceListener;
import k5keditor.view.menu.OpenToneListener;
import k5keditor.view.menu.PasteSourceListener;
import k5keditor.view.menu.SaveSourceListener;
import k5keditor.view.menu.SaveToneListener;
import k5keditor.view.preference.SettingsWindow;
import k5keditor.view.source.SourceWindow;
import k5keditor.view.toneCommon.ToneCommonWindow;
import k5keditor.view.toolbar.Infobar;
import k5keditor.view.toolbar.SourceSelectorToolbar;

//import org.pushingpixels.substance.api.skin.SubstanceGraphiteGlassLookAndFeel;

//import xc.utils.XcLogger;

/**
 * This code was generated using CloudGarden's Jigloo SWT/Swing GUI Builder,
 * which is free for non-commercial use. If Jigloo is being used commercially
 * (ie, by a corporation, company or business for any purpose whatever) then you
 * should purchase a license for each developer using Jigloo. Please visit
 * www.cloudgarden.com for details. Use of Jigloo implies acceptance of these
 * licensing terms. ************************************* A COMMERCIAL LICENSE
 * HAS NOT BEEN PURCHASED for this machine, so Jigloo or this code cannot be
 * used legally for any corporate or commercial purpose.
 * *************************************
 */
public class MainWindow extends javax.swing.JFrame {

	public static final int WINDOW_WIDTH = 1024;
	public static final int WINDOW_HEIGHT = 700;
	public static final int TOOLBAR_HEIGHT = 25;

	private static final long serialVersionUID = 1;
	private JInternalFrame library;
	private JInternalFrame addTools;
	// private JInternalFrame analogSynth;
	private JInternalFrame fmSynth;
	private JInternalFrame formantSynth;
	private JInternalFrame organSynth;
	private JInternalFrame toneCommon;
	private JInternalFrame sourceControl;
	private JInternalFrame sourceDco;
	private JInternalFrame sourceDcf;
	private JInternalFrame preference;
	private JInternalFrame sourceDca;
	private JInternalFrame sourceLfo;
	private JInternalFrame sourceHarmonic;
	private JInternalFrame sourceFormant;
	private JInternalFrame eq;
	//private JInternalFrame leiterFormula;
	private JInternalFrame signalCalculator;

	public static JDesktopPane desktopPane;

	private JToolBar infoBar;
	private SourceSelectorToolbar toolBar;

	private JMenuBar jMenuBar1;

	/**
	 * Auto-generated main method to display this JFrame
	 */
	public static void main(String[] args) {

		JFrame.setDefaultLookAndFeelDecorated(true);
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				/*
				try {
					UIManager.setLookAndFeel(new SubstanceGraphiteGlassLookAndFeel());
				} catch (final Exception e) {
					XcLogger.fatal(MainWindow.class, e, "Substance L&F failed to initialize");
				}
*/
				final MainWindow inst = new MainWindow();

				inst.setVisible(true);
				inst.addWindowListener(new WindowAdapter() {
					@Override
					public void windowClosing(WindowEvent evt) {
						K5KEditor.exit();
					}
				});
			}
		});
	}

	public MainWindow() {
		super();
		initGUI();
	}

	public void initGUI() {
		this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
		this.setTitle(Constant.getI18n("k5KEditorTitle"));
		toolBar = SourceSelectorToolbar.getInstance();
		this.getContentPane().add(toolBar, BorderLayout.NORTH);
		toolBar.setPreferredSize(new java.awt.Dimension(WINDOW_WIDTH, TOOLBAR_HEIGHT));
		toolBar.setFloatable(false);

		infoBar = Infobar.getInstance();
		this.getContentPane().add(infoBar, BorderLayout.SOUTH);
		infoBar.setPreferredSize(new java.awt.Dimension(WINDOW_WIDTH, TOOLBAR_HEIGHT));
		infoBar.setFloatable(false);

		jMenuBar1 = new JMenuBar();
		setJMenuBar(jMenuBar1);
		setFileMenu();
		setEditMenu();
		setWindowMenu();
		setContribMenu();
		setHelpMenu();

		library = new LibraryWindow();
		addTools = new AddToolsWindow();
		// analogSynth = new AnalogSynthWindow();
		fmSynth = new FMSynthWindow();
		formantSynth = new FormantSynthWindow();
		organSynth = new OrganSynthWindow();
		toneCommon = new ToneCommonWindow();
		sourceControl = new SourceWindow();
		sourceDco = new DcoWindow();
		sourceDcf = new DcfWindow();
		sourceDca = new DcaWindow();
		preference = new SettingsWindow();
		sourceLfo = new LfoWindow();
		sourceHarmonic = new HarmonicWindow();
		sourceFormant = new FormantFilterWindow();
		eq = new EqWindow();
		//leiterFormula = new LeiterWindow();
		signalCalculator = new SignalWindow();

		desktopPane = new JDesktopPane();
		this.getContentPane().add(desktopPane, BorderLayout.CENTER);
		desktopPane.setPreferredSize(new java.awt.Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
		desktopPane.add(library);
		// desktopPane.add(analogSynth);
		desktopPane.add(addTools);
		desktopPane.add(fmSynth);
		desktopPane.add(formantSynth);
		desktopPane.add(organSynth);
		desktopPane.add(toneCommon);
		desktopPane.add(sourceControl);
		desktopPane.add(sourceDco);
		desktopPane.add(sourceDcf);
		desktopPane.add(sourceDca);
		desktopPane.add(preference);
		desktopPane.add(sourceLfo);
		desktopPane.add(sourceHarmonic);
		desktopPane.add(sourceFormant);
		desktopPane.add(eq);
		//desktopPane.add(leiterFormula);
		desktopPane.add(signalCalculator);

		for (final JInternalFrame frame : desktopPane.getAllFrames()) {
			frame.setVisible(false);
		}
	}

	private void setFileMenu() {
		{
			final JMenu fileMenu = new JMenu();
			jMenuBar1.add(fileMenu);
			fileMenu.setText(Constant.getI18n("fileMenu"));
			{
				final JMenuItem newToneMenuItem = new JMenuItem();
				fileMenu.add(newToneMenuItem);
				newToneMenuItem.setText(Constant.getI18n("newToneMenuItem"));
				newToneMenuItem.addActionListener(new NewToneListener());
			}
			{
				final JMenuItem openToneMenuItem = new JMenuItem();
				fileMenu.add(openToneMenuItem);
				openToneMenuItem.setText(Constant.getI18n("openToneMenuItem"));
				openToneMenuItem.addActionListener(new OpenToneListener());
			}
			{
				final JMenuItem saveToneMenuItem = new JMenuItem();
				fileMenu.add(saveToneMenuItem);
				saveToneMenuItem.setText(Constant.getI18n("saveToneMenuItem"));
				saveToneMenuItem.addActionListener(new SaveToneListener());
			}
			{
				final JMenuItem exportKa1SyxMenuItem = new JMenuItem();
				fileMenu.add(exportKa1SyxMenuItem);
				exportKa1SyxMenuItem.setText(Constant.getI18n("exportKa1SyxMenuItem"));
				exportKa1SyxMenuItem.addActionListener(new ExportKa1ToSyxListener());
			}
			{
				final JSeparator jSeparator3 = new JSeparator();
				fileMenu.add(jSeparator3);
			}
			{
				final JMenuItem newSourceMenuItem = new JMenuItem();
				fileMenu.add(newSourceMenuItem);
				newSourceMenuItem.setText(Constant.getI18n("newSourceMenuItem"));
				newSourceMenuItem.addActionListener(new NewSourceListener());
			}
			{
				final JMenuItem openSourceMenuItem = new JMenuItem();
				fileMenu.add(openSourceMenuItem);
				openSourceMenuItem.setText(Constant.getI18n("openSourceMenuItem"));
				openSourceMenuItem.addActionListener(new OpenSourceListener());
			}
			{
				final JMenuItem saveSourceMenuItem = new JMenuItem();
				fileMenu.add(saveSourceMenuItem);
				saveSourceMenuItem.setText(Constant.getI18n("saveSourceMenuItem"));
				saveSourceMenuItem.addActionListener(new SaveSourceListener());
			}
			{
				final JSeparator jSeparator2 = new JSeparator();
				fileMenu.add(jSeparator2);
			}
			{
				final JMenuItem exitMenuItem = new JMenuItem();
				fileMenu.add(exitMenuItem);
				exitMenuItem.setText(Constant.getI18n("exitMenuItem"));
				exitMenuItem.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent evt) {
						K5KEditor.exit();
					}
				});
			}
		}
	}

	private void setEditMenu() {
		{
			final JMenu editMenu = new JMenu();
			jMenuBar1.add(editMenu);
			editMenu.setText(Constant.getI18n("editMenu"));
			// {
			// JMenuItem undoMenuItem = new JMenuItem();
			// editMenu.add(undoMenuItem);
			// undoMenuItem.setText(Constant.getI18n("undoMenuItem"));
			// }
			// {
			// JMenuItem redoMenuItem = new JMenuItem();
			// editMenu.add(redoMenuItem);
			// redoMenuItem.setText(Constant.getI18n("redoMenuItem"));
			// }
			// {
			// JSeparator jSeparator4 = new JSeparator();
			// editMenu.add(jSeparator4);
			// }
			{
				final JMenuItem copySourceMenuItem = new JMenuItem();
				editMenu.add(copySourceMenuItem);
				copySourceMenuItem.setText(Constant.getI18n("copySourceMenuItem"));
				copySourceMenuItem.addActionListener(new CopySourceListener());
			}
			{
				final JMenuItem pastesourceMenuItem = new JMenuItem();
				editMenu.add(pastesourceMenuItem);
				pastesourceMenuItem.setText(Constant.getI18n("pasteSourceMenuItem"));
				pastesourceMenuItem.addActionListener(new PasteSourceListener());
			}
			{
				final JSeparator jSeparator1 = new JSeparator();
				editMenu.add(jSeparator1);
			}
			{
				final JMenuItem preferencesMenuItem = new JMenuItem();
				editMenu.add(preferencesMenuItem);
				preferencesMenuItem.setText(Constant.getI18n("preferencesMenuItem"));
				preferencesMenuItem.addActionListener(new ActionListener() {
					@Override
					public void actionPerformed(ActionEvent evt) {
						desktopPane.setSelectedFrame(preference);
						preference.setVisible(true);
					}
				});
			}
		}
	}

	private void setWindowMenu() {
		{
			final JMenu addSynthMenu = new JMenu();
			jMenuBar1.add(addSynthMenu);
			addSynthMenu.setText(Constant.getI18n("addSynthMenu"));

			// {
			// JMenuItem libraryMenuItem = new JMenuItem();
			// windowsMenu.add(libraryMenuItem);
			// libraryMenuItem.setText(Constant.getI18n("libraryMenuItem"));
			// libraryMenuItem.addActionListener(new ActionListener() {
			// public void actionPerformed(ActionEvent evt) {
			// desktopPane.setSelectedFrame(library);
			// library.setVisible(true);
			// }
			// });
			// }
			// {
			// JMenuItem addToolsMenuItem = new JMenuItem();
			// windowsMenu.add(addToolsMenuItem);
			// addToolsMenuItem.setText(Constant.getI18n("addToolsMenuItem"));
			// addToolsMenuItem.addActionListener(new ActionListener() {
			// public void actionPerformed(ActionEvent evt) {
			// desktopPane.setSelectedFrame(addTools);
			// addTools.setVisible(true);
			// }
			// });
			// }
			// {
			// JSeparator jSeparator5 = new JSeparator();
			// windowsMenu.add(jSeparator5);
			// }
			{

				{
					final JMenuItem toneCommonMenuItem = new JMenuItem();
					addSynthMenu.add(toneCommonMenuItem);
					toneCommonMenuItem.setText(Constant.getI18n("toneCommonMenuItem"));
					toneCommonMenuItem.addActionListener(new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent evt) {
							desktopPane.setSelectedFrame(toneCommon);
							toneCommon.setVisible(true);
						}
					});
				}
				{
					final JMenuItem eqMenuItem = new JMenuItem();
					addSynthMenu.add(eqMenuItem);
					eqMenuItem.setText(Constant.getI18n("eqMenuItem"));
					eqMenuItem.addActionListener(new ActionListener() {

						@Override
						public void actionPerformed(ActionEvent evt) {
							desktopPane.setSelectedFrame(eq);
							eq.setVisible(true);
						}
					});
				}
				{
					final JMenuItem sourceMenuItem = new JMenuItem();
					addSynthMenu.add(sourceMenuItem);
					sourceMenuItem.setText(Constant.getI18n("sourceMenuItem"));
					sourceMenuItem.addActionListener(new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent evt) {
							desktopPane.setSelectedFrame(sourceControl);
							sourceControl.setVisible(true);
						}
					});
				}
				{
					final JMenuItem dcaMenuItem = new JMenuItem();
					addSynthMenu.add(dcaMenuItem);
					dcaMenuItem.setText(Constant.getI18n("dcaMenuItem"));
					dcaMenuItem.addActionListener(new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent evt) {
							desktopPane.setSelectedFrame(sourceDca);
							sourceDca.setVisible(true);
						}
					});
				}
				{
					final JMenuItem dcoMenuItem = new JMenuItem();
					addSynthMenu.add(dcoMenuItem);
					dcoMenuItem.setText(Constant.getI18n("dcoMenuItem"));
					dcoMenuItem.addActionListener(new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent evt) {
							desktopPane.setSelectedFrame(sourceDco);
							sourceDco.setVisible(true);
						}
					});
				}
				{
					final JMenuItem dcfMenuItem = new JMenuItem();
					addSynthMenu.add(dcfMenuItem);
					dcfMenuItem.setText(Constant.getI18n("dcfMenuItem"));
					dcfMenuItem.addActionListener(new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent evt) {
							desktopPane.setSelectedFrame(sourceDcf);
							sourceDcf.setVisible(true);
						}
					});
				}
				{
					final JMenuItem lfoMenuItem = new JMenuItem();
					addSynthMenu.add(lfoMenuItem);
					lfoMenuItem.setText(Constant.getI18n("lfoMenuItem"));
					lfoMenuItem.addActionListener(new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent evt) {
							desktopPane.setSelectedFrame(sourceLfo);
							sourceLfo.setVisible(true);
						}
					});
				}
				// {
				// JMenuItem controlerMenuItem = new JMenuItem();
				// addSynthMenu.add(controlerMenuItem);
				// controlerMenuItem.setText(Constant.getI18n("controlerMenuItem"));
				// }
				{
					final JMenuItem harmonicMenuItem = new JMenuItem();
					addSynthMenu.add(harmonicMenuItem);
					harmonicMenuItem.setText(Constant.getI18n("harmonicMenuItem"));
					harmonicMenuItem.addActionListener(new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent evt) {
							desktopPane.setSelectedFrame(sourceHarmonic);
							sourceHarmonic.setVisible(true);
						}
					});
				}
				{
					final JMenuItem formantMenuItem = new JMenuItem();
					addSynthMenu.add(formantMenuItem);
					formantMenuItem.setText(Constant.getI18n("formantMenuItem"));
					formantMenuItem.addActionListener(new ActionListener() {
						@Override
						public void actionPerformed(ActionEvent evt) {
							desktopPane.setSelectedFrame(sourceFormant);
							sourceFormant.setVisible(true);
						}
					});
				}
			}

		}
	}

	// private void setSpecialSynth() {
	// JMenu windowsMenu = new JMenu();
	// jMenuBar1.add(windowsMenu);
	// windowsMenu.setText(Constant.getI18n("windowsMenu"));
	// {
	// JMenuItem susSynthMenu = new JMenuItem();
	// windowsMenu.add(susSynthMenu);
	// susSynthMenu.setText(Constant.getI18n("analogSynthMenu"));
	// susSynthMenu.addActionListener(new ActionListener() {
	// public void actionPerformed(ActionEvent evt) {
	// desktopPane.setSelectedFrame(analogSynth);
	// analogSynth.setVisible(true);
	// }
	// });
	// }
	// {
	// JMenuItem fmSynthMenu = new JMenuItem();
	// windowsMenu.add(fmSynthMenu);
	// fmSynthMenu.setText(Constant.getI18n("fmSynthMenu"));
	// fmSynthMenu.addActionListener(new ActionListener() {
	// public void actionPerformed(ActionEvent evt) {
	// desktopPane.setSelectedFrame(fmSynth);
	// fmSynth.setVisible(true);
	// }
	// });
	// }
	// {
	// JMenuItem formantSynthMenu = new JMenuItem();
	// windowsMenu.add(formantSynthMenu);
	// formantSynthMenu.setText(Constant.getI18n("formantSynthMenu"));
	// formantSynthMenu.addActionListener(new ActionListener() {
	// public void actionPerformed(ActionEvent evt) {
	// desktopPane.setSelectedFrame(formantSynth);
	// formantSynth.setVisible(true);
	// }
	// });
	// }
	// {
	// JMenuItem organSynthMenu = new JMenuItem();
	// windowsMenu.add(organSynthMenu);
	// organSynthMenu.setText(Constant.getI18n("organSynthMenu"));
	// organSynthMenu.addActionListener(new ActionListener() {
	// public void actionPerformed(ActionEvent evt) {
	// desktopPane.setSelectedFrame(organSynth);
	// organSynth.setVisible(true);
	// }
	// });
	// }
	// }

	private void setContribMenu() {
		final JMenu topMenu = new JMenu();
		jMenuBar1.add(topMenu);
		topMenu.setText(Constant.getI18n("contribMenu"));

		// final JMenuItem leiter = new JMenuItem();
		// topMenu.add(leiter);
		// leiter.setText(Constant.getI18n("leiterMenuItem"));
		// leiter.addActionListener(new ActionListener() {
		// @Override
		// public void actionPerformed(ActionEvent evt) {
		// desktopPane.setSelectedFrame(leiterFormula);
		// leiterFormula.setVisible(true);
		// }
		// });

		final JMenuItem signal = new JMenuItem();
		topMenu.add(signal);
		signal.setText(Constant.getI18n("signalMenuItem"));
		signal.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent evt) {
				desktopPane.setSelectedFrame(signalCalculator);
				signalCalculator.setVisible(true);
			}
		});
	}

	private void setHelpMenu() {
		{
			final JMenu helpMenu = new JMenu();
			jMenuBar1.add(helpMenu);
			helpMenu.setText(Constant.getI18n("helpMenu"));
			{
				final JMenuItem helpMenuItem = new JMenuItem();
				helpMenu.add(helpMenuItem);
				helpMenuItem.setText(Constant.getI18n("helpMenuItem"));
			}
			{
				final JMenuItem aboutMenuItem = new JMenuItem();
				helpMenu.add(aboutMenuItem);
				aboutMenuItem.setText(Constant.getI18n("aboutMenuItem"));
			}
		}
	}
}
