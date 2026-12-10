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
import javax.sound.midi.MidiSystem;
import javax.sound.midi.Sequencer;
import javax.sound.midi.Synthesizer;
import javax.sound.midi.SysexMessage;

import xc.sound.midi.sysexmanager.SysexManager;

import junit.framework.TestCase;


public class SysexManagerTestCase
extends TestCase
{
	public SysexManagerTestCase( String name )
	{
		super( name );
	}

	
	
	public void setUp()
	{
		SysexManager sysexManager = SysexManager.getInstance();
		sysexManager.setMidiPacketDelay(SysexManager.DEFAULT_PACKET_DELAY);
		sysexManager.setMidiPacketSize(SysexManager.DEFAULT_PACKET_SIZE);
	}
	
	
	public void testDefaultMidiPacketSize()
	{
		SysexManager sysexManager = SysexManager.getInstance();
		assertEquals("failure - Packet size is wrong", SysexManager.DEFAULT_PACKET_SIZE, sysexManager.getMidiPacketSize());
	}
	
	
	public void testDefaultPacketDelay()
	{
		SysexManager sysexManager = SysexManager.getInstance();
		assertEquals( SysexManager.DEFAULT_PACKET_DELAY, sysexManager.getPacketDelay() );
	}
	
	
	public void testSetMidiPacketSize()
	{
		SysexManager sysexManager = SysexManager.getInstance();
		
		int midiPacketSize = 256;
		sysexManager.setMidiPacketSize( midiPacketSize );
		assertEquals( midiPacketSize, sysexManager.getMidiPacketSize() );
	}
	
	
	public void testSetPacketDelay()
	{
		SysexManager sysexManager = SysexManager.getInstance();
		
		long packetDelay = 50L;
		sysexManager.setMidiPacketDelay( packetDelay );
		assertEquals( packetDelay, sysexManager.getPacketDelay() );
	}
	
	
	public void testGetReceivers()
	{
		SysexManager sysexManager = SysexManager.getInstance();
		MidiDevice.Info[] receivers = sysexManager.getExternalMidiDeviceInfo();
		
		assertTrue( receivers.length > 0 );
	}
	
	
	public void testGetReceiver()
	{
		SysexManager sysexManager = SysexManager.getInstance();
		
		assertNotNull(sysexManager.getReceiver());
	}
	
	
	public void testSetReceiverWithWrongDevice()
	{
		MidiDevice.Info[] info = MidiSystem.getMidiDeviceInfo();
		MidiDevice device;
		
		SysexManager sysexManager = SysexManager.getInstance();
		MidiDevice.Info currentInfo = sysexManager.getReceiver();
		try
		{
			for( MidiDevice.Info anInfo: info )
			{
				device = MidiSystem.getMidiDevice( anInfo );
				if ( (device instanceof Sequencer) || (device instanceof Synthesizer) )
				{
					
					sysexManager.setReceiver( anInfo );
					break;
				}
			}
		}
		catch( Exception e ){}
		
		assertEquals( currentInfo, sysexManager.getReceiver() );
	}
	
	
	public void testAddSysexBufferListener()
	{
		TestSysexBufferListener listener = new TestSysexBufferListener();
		SysexManager sysexManager = SysexManager.getInstance();
		sysexManager.addSysexBufferListener( listener );
	}
	
	
	public void testIsExternalMidiDevice()
	{
		MidiDevice.Info[] info = MidiSystem.getMidiDeviceInfo();
		
		MidiDevice.Info deviceToTest = null;
		MidiDevice device;
		
		try
		{
			for( MidiDevice.Info anInfo: info )
			{
				device = MidiSystem.getMidiDevice( anInfo );
				if ( ! (device instanceof Sequencer) && ! (device instanceof Synthesizer))
				{
					deviceToTest = anInfo;
					break;
				}
			}
		}
		catch( Exception e )
		{
			
		}
		
		assertTrue( SysexManager.isAvailableExternalMidiDevice( deviceToTest ) );
	}
	
	
	public void testIsNotExternalMidiDevice()
	{
		MidiDevice.Info[] info = MidiSystem.getMidiDeviceInfo();
		
		MidiDevice.Info deviceToTest = null;
		for( MidiDevice.Info anInfo: info )
		{
			if( anInfo.getName().equalsIgnoreCase("Java Sound Synthesizer") )
			{
				deviceToTest = anInfo;
				break;
			}
		}
		
		assertFalse( SysexManager.isAvailableExternalMidiDevice( deviceToTest ) );
	}
	
	
	public void testIsNullExternalMidiDevice()
	{
		assertFalse( SysexManager.isAvailableExternalMidiDevice( null ) );
	}
	
		
	public void testsendMessage()
	{
		SysexManager sysexManager = SysexManager.getInstance();
		
		try
		{
			MidiDevice.Info[] receivers = sysexManager.getExternalMidiDeviceInfo();
			sysexManager.setReceiver( receivers[0] );
	
			for( int i = 0; i < 10; i++ )
			{
				SysexMessage aMessage = new SysexMessage();
				byte[] data = {(byte)0xF0, (byte)0x40, (byte)0x10, (byte)0x00, (byte)0x0A, (byte)0xF7 };
				aMessage.setMessage( data, 6 );
				sysexManager.send( aMessage );
			}
		}
		catch( Exception e )
		{
			fail(e);
		}
	}
	
	
	protected void fail( Exception e )
	{
		String message = e.getMessage() + "\n";
		
		for( StackTraceElement element: e.getStackTrace() )
		{
			message += element + "\n";
		}
		
		fail( message );
	}
}