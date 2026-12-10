/* This program is free software; you can redistribute it and/or
* modify it under the terms of the GNU General Public License
* as published by the Free Software Foundation; either version 2
* of the License, or any later version.
*
* This program is distributed in the hope that it will be useful,
* but WITHOUT ANY WARRANTY; without even the implied warranty of
* MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
* GNU General Public License for more details.
*
* You should have received a copy of the GNU General Public License
* along with this program; if not, write to the Free Software
* Foundation, Inc., 59 Temple Place - Suite 330, Boston, MA  02111-1307, USA.
*/
package xc.widget.demo;

import javax.swing.WindowConstants;


/**
* This code was generated using CloudGarden's Jigloo
* SWT/Swing GUI Builder, which is free for non-commercial
* use. If Jigloo is being used commercially (ie, by a corporation,
* company or business for any purpose whatever) then you
* should purchase a license for each developer using Jigloo.
* Please visit www.cloudgarden.com for details.
* Use of Jigloo implies acceptance of these licensing terms.
* *************************************
* A COMMERCIAL LICENSE HAS NOT BEEN PURCHASED
* for this machine, so Jigloo or this code cannot be used legally
* for any corporate or commercial purpose.
* *************************************
*/
import javax.swing.JPanel;
import java.awt.BorderLayout;

import xc.widget.Spectrogram;
import xc.widget.model.Envelope;
import xc.widget.model.GradientPalette;
import xc.widget.model.Model;
import xc.widget.model.SpectrogramModel;


public class SpectrogramDemo extends javax.swing.JFrame {
	private static final long serialVersionUID = 1;
	private JPanel jPanel1;
	

	/**
	* Auto-generated main method to display this JFrame
	*/
	public static void main(String[] args) {
		SpectrogramDemo inst = new SpectrogramDemo();
		inst.setVisible(true);
	}
	
	public SpectrogramDemo() {
		super();
		initGUI();
	}
	
	private void initGUI() 
	{
		try 
		{
			int width = 200;
			int height = 150;
			this.setSize(width, height);
			setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
			{
				jPanel1 = new JPanel();
				this.getContentPane().add(jPanel1, BorderLayout.CENTER);
				jPanel1.setLayout(null);
				jPanel1.setPreferredSize(new java.awt.Dimension(74, 244));
				
				Envelope[] envelope = new Envelope[10];
				
				for( int i = 0; i < envelope.length; i++ )
				{
					int maxLevel = 64;
					int maxTime = 128;
					int[] levels = new int[6];
					levels[1] = 63;
					levels[3] = 40;
					levels[5] = 30;
					int[] times = new int[5];
					times[0] = 10;
					times[1] = 40;
					times[2] = 20;
					times[3] = 70;
					times[4] = 40;
					
					envelope[i] = new Envelope( maxLevel, maxTime, levels, times  );
					
				}
				
				Model<Envelope> model = new SpectrogramModel(envelope);
				
				Spectrogram spectrogram = new Spectrogram( model, GradientPalette.DEFAULT_GRADIENT );
				jPanel1.add(spectrogram);
			}
		}
		catch (Exception e) 
		{
			e.printStackTrace();
		}
	}
}
