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

package xc.sound.midi.test;

import javax.sound.midi.MidiDevice;
import javax.sound.midi.MidiMessage;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.ShortMessage;

import xc.sound.midi.virtualmididevice.VirtualReceiver;

import junit.framework.TestCase;


public class VirtualReceiverTestCase
extends TestCase
{
	public VirtualReceiverTestCase( String name )
	{
		super( name );
	}
	
	
	public void testIsOpenByDefault()
	{
		assertTrue( virtualReceiver.isOpen() );
	}
	
	
	public void testClose()
	{
		virtualReceiver.close();
		assertFalse( virtualReceiver.isOpen() );
	}
	
	
	public void testSend()
	{
		virtualReceiver.send( new ShortMessage(), 1 );
		
		assertEquals( 1, virtualReceiver.getMessages() );
	}
	
	
	public void testTake()
	{
		virtualReceiver.send( new ShortMessage(), 1 );
		
		try
		{
			MidiMessage message = virtualReceiver.take();
			assertTrue( message instanceof ShortMessage );
		}
		catch( InterruptedException e )
		{
			fail(e.getLocalizedMessage());
		}
	}
	
	
	public void testInitializeMessageBuffer()
	{
		virtualReceiver.send( new ShortMessage(), 1 );
		
		virtualReceiver.clearMessageBuffer();
		assertEquals( 0, virtualReceiver.getMessages() );
	}
	
	
	MidiDevice virtualDevice = null;
	VirtualReceiver virtualReceiver = null;
	
	protected void setUp()
	{
		if( virtualDevice != null )
		{
			virtualReceiver.clearMessageBuffer();
			return;
		}
		
		try
		{
			MidiDevice.Info[] infos = MidiSystem.getMidiDeviceInfo();
			
			for( MidiDevice.Info anInfo: infos )
			{
				if( anInfo.getName().equalsIgnoreCase("Virtual Midi Device") )
				{
					virtualDevice = MidiSystem.getMidiDevice( anInfo );
					virtualReceiver = (VirtualReceiver)virtualDevice.getReceiver();
					break;
				}
			}
			assertNotNull( virtualDevice );
			virtualReceiver.clearMessageBuffer();
		}
		catch( Exception e )
		{
			fail(e.getLocalizedMessage());
		}
	}
}