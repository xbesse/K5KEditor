/*
 * -------------------------------------------------------------------------
 * $Id: Complex.java,v 1.1 2005/11/13 19:54:42 xaza Exp $
 * -------------------------------------------------------------------------
 * Copyright (c) 1997 - 1998 by Visual Numerics, Inc. All rights reserved.
 * 
 * Permission to use, copy, modify, and distribute this software is freely
 * granted by Visual Numerics, Inc., provided that the copyright notice above
 * and the following warranty disclaimer are preserved in human readable form.
 * 
 * Because this software is licenses free of charge, it is provided "AS IS",
 * with NO WARRANTY. TO THE EXTENT PERMITTED BY LAW, VNI DISCLAIMS ALL
 * WARRANTIES, EXPRESS OR IMPLIED, INCLUDING BUT NOT LIMITED TO ITS PERFORMANCE,
 * MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE. VNI WILL NOT BE LIABLE
 * FOR ANY DAMAGES WHATSOEVER ARISING OUT OF THE USE OF OR INABILITY TO USE THIS
 * SOFTWARE, INCLUDING BUT NOT LIMITED TO DIRECT, INDIRECT, SPECIAL,
 * CONSEQUENTIAL, PUNITIVE, AND EXEMPLARY DAMAGES, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGES.
 * 
 * -------------------------------------------------------------------------
 */
package xc.math;

/**
 * This class implements complex numbers. It provides the basic operations
 * (addition, subtraction, multiplication, division) as well as a set of complex
 * functions.
 * 
 * The binary operations have the form, where op is <code>plus</code>,
 * <code>minus</code>,<code>times</code> or <code>over</code>.
 * 
 * <pre>
 * 
 * 	public static Complex op(Complex x, Complex y)   // x op y
 * 	public static Complex op(Complex x, double y)    // x op y
 * 	public static Complex op(double x, Complex y)    // x op y
 * 	public Complex op(Complex y)                     // this op y
 * 	public Complex op(double y)                      // this op y
 * 	public Complex opReverse(double x)               // x op this
 *  
 * </pre>
 * 
 * The functions in this class follow the rules for complex arithmetic as
 * defined C9x Annex G:"IEC 559-compatible complex arithmetic." The API is not
 * the same, but handling of infinities, NaNs, and positive and negative zeros
 * is intended to follow the same rules.
 * 
 * This class depends on the standard java.lang.Math class following certain
 * rules, as defined in the C9x Annex F, for the handling of infinities, NaNs,
 * and positive and negative zeros. Sun's specification is that java.lang.Math
 * should reproduce the results in the Sun's fdlibm C library. This library
 * appears to follow the Annex F specification. At least on Windows, Sun's JDK
 * 1.0 and 1.1 do NOT follow this specification. Sun's JDK 1.2(RC2) does follow
 * the Annex F specification. Thesefore, this class will not give the expected
 * results for edge cases with JDK 1.0 and 1.1.
 */

public final class Complex
{
	/**
	 * @serial Real part of the Complex.
	 */
	private double re;

	/**
	 * @serial Imaginary part of the Complex.
	 */
	private double im;


	/**
	 * Constructs a Complex with real and imaginary parts given by the input
	 * arguments.
	 * 
	 * @param re
	 *            A double value equal to the real part of the Complex object.
	 * @param im
	 *            A double value equal to the imaginary part of the Complex
	 *            object.
	 */
	public Complex( double re, double im )
	{
		this.re = re;
		this.im = im;
	}
	
	
	public Complex( Complex complex )
	{
		re = complex.re;
		im = complex.im;
	}
	

	/**
	 * Returns the real part of a Complex object.
	 * 
	 * @return The real part of z.
	 */
	public double real()
	{
		return re;
	}


	/**
	 * Returns the imaginary part of a Complex object.
	 * 
	 * @param z
	 *            A Complex object.
	 * @return The imaginary part of z.
	 */
	public double imag()
	{
		return im;
	}


	/**
	 * Returns the sum of this Complex and another Complex, this+y.
	 * 
	 * @param y
	 *            A Complex object.
	 * @return A newly constructed Complex initialized to this+y.
	 */
	public void plus( Complex y )
	{
		re += y.re;
		im += y.im;
	}

	/**
	 * Returns the product of two Complex objects, x*y.
	 * 
	 * @param x
	 *            A Complex object.
	 * @param y
	 *            A Complex object.
	 * @return A newly constructed Complex initialized to x*y.
	 */

	private static Complex t = new Complex( 0., 0. );


	public void mul( Complex y )
	{

		t.re = re * y.re - im * y.im;
		t.im = re * y.im + im * y.re;

		re = t.re;
		im = t.im;

	}

	
	/**
	 * Returns the product of this Complex object and another Complex object,
	 * this*y.
	 * 
	 * @param y
	 *            A Complex object.
	 * @return A newly constructed Complex initialized to this*y.
	 * 
	 * public Complex times(Complex y) { return times(this,y); }
	 */

	/**
	 * Returns the absolute value (modulus) of a Complex, |z|.
	 * 
	 * @param z
	 *            A Complex object.
	 * @return A double value equal to the absolute value of the argument.
	 */
	public static double abs( Complex z )
	{
		double x = Math.abs( z.re );
		double y = Math.abs( z.im );

		if( Double.isInfinite( x ) || Double.isInfinite( y ) ) return Double.POSITIVE_INFINITY;

		if( x + y == 0.0 )
		{
			return 0.0;
		}
		else if( x > y )
		{
			y /= x;
			return x * Math.sqrt( 1.0 + y * y );
		}
		else
		{
			x /= y;
			return y * Math.sqrt( x * x + 1.0 );
		}
	}
}
