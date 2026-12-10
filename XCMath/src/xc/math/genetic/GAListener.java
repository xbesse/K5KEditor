package xc.math.genetic;

import java.util.EventListener;




public interface GAListener
extends EventListener
{
	void gaEvolved( GAEvent event );
}
