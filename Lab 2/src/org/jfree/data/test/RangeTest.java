package org.jfree.data.test;

import static org.junit.Assert.*;
import junit.framework.TestCase;
import org.jfree.data.Range;
import org.junit.*;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class RangeTest {

	private Range rangeObjectUnderTest;// if this is used multiple times, it should go in the setup phase

	@Before
	public void setUp() throws Exception {
		rangeObjectUnderTest = new Range(-1, 1);
	}

	@After
	public void tearDown() throws Exception {

		rangeObjectUnderTest = null;
	}

	// getCentralValue
	@Test
	public void testCentralValueShouldBeZero() {
		assertEquals("The central value of -1 and 1 should be 0", 0, rangeObjectUnderTest.getCentralValue(),
				0.000000001d); // the delta(0....1) is the allowable flat difference which is needed for
								// doubles. We discussed why in our previous writeup
	}	

	// ============================================= getLowerBound =============================================

	// TC1 Negative Lower Bound

	@Test
	public void testGetLowerBoundNegative() {

		rangeObjectUnderTest = new Range(-10.0, 5.0);
		assertEquals("getLowerBound: negative lower bound should return -10.0", -10.0,
				rangeObjectUnderTest.getLowerBound(), 0.000000001d);

	}

	// TC2 Zero Lower Bound
	@Test
	public void testGetLowerBoundZero() {

		rangeObjectUnderTest = new Range(0.0, 5.0);
		assertEquals("getLowerBound: zero lower bound should return 0.0", 0.0, rangeObjectUnderTest.getLowerBound(),
				0.000000001d);

	}

	// TC3 Positive Lower Bound
	@Test
	public void testGetLowerBoundPositive() {

		rangeObjectUnderTest = new Range(5.0, 10.0);
		assertEquals("getLowerBound: positive lower bound should return 5.0", 5.0, rangeObjectUnderTest.getLowerBound(),
				0.000000001d);

	}

	// TC4 Equal Lower Bound
	@Test
	public void testGetLowerBoundEqualToUpper() {

		rangeObjectUnderTest = new Range(5.0, 5.0);
		assertEquals("getLowerBound: equal lower bound should return 5.0", 5.0, rangeObjectUnderTest.getLowerBound(),
				0.000000001d);

	}

	// ============================================= intersects =============================================

	// TC1
	@Test
	public void testIntersectsFullyBelowRange() {

		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("intersects: fully below range should return false", false,
				rangeObjectUnderTest.intersects(5.0, 5.0));
	}

	// TC2
	@Test
	public void testIntersectsTouchesLowerBoundary() {

		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("intersects: touching lower boundary should return true", true,
				rangeObjectUnderTest.intersects(5.0, 10.0));

	}

	// TC3
	@Test
	public void testIntersectsOverlapsFromValueBelowAndValueInRange() {

		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("intersects: overlapping from left should return true", true,
				rangeObjectUnderTest.intersects(5.0, 15.0));

	}

	// TC4
	@Test
	public void testIntersectsFullyCoveringRange() {

		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("intersects: fully covering range should return true", true,
				rangeObjectUnderTest.intersects(5.0, 25.0));

	}

	// TC5
	@Test
	public void testIntersectsExactlyLowerBoundary() {

		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("intersects: at exactly the lower boundary should return true", true,
				rangeObjectUnderTest.intersects(10.0, 10.0));

	}

	// TC6
	@Test
	public void testIntersectsExactlyMatchesRange() {

		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("intersects: exactly matching the range should return true", true,
				rangeObjectUnderTest.intersects(10.0, 20.0));

	}

	// TC7
	@Test
	public void testIntersectsFullyInsideRange() {

		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("intersects: fully inside range should return true", true,
				rangeObjectUnderTest.intersects(15.0, 15.0));

	}

	// TC8
	@Test
	public void testIntersectsExactlyUpperBoundary() {

		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("intersects: Exactly at UpperBoundary should return true", true,
				rangeObjectUnderTest.intersects(20.0, 20.0));

	}

	// TC9
	@Test
	public void testIntersectsStartsAtUpperBoundaryAndExtendsAbove() {

		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("intersects: starting at upper boundary should return true", true,
				rangeObjectUnderTest.intersects(20.0, 25.0));

	}

	// TC10
	@Test
	public void testIntersectsFullyAboveRange() {

		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("intersects: not in range should return false", false,
				rangeObjectUnderTest.intersects(25.0, 30.0));

	}

	// ============================================= getUpperBound =============================================

	// TC1 Negative Upper Bound

	@Test
	public void testGetUpperBoundNegative() {

		rangeObjectUnderTest = new Range(-10.0, -5.0);
		assertEquals("getLowerBound: negative upper bound should return -5.0", -5.0,
				rangeObjectUnderTest.getUpperBound(), 0.000000001d);

	}

	// TC2 Zero Upper Bound
	@Test
	public void testGetUpperBoundZero() {

		rangeObjectUnderTest = new Range(-5.0, 0.0);
		assertEquals("getLowerBound: zero upper bound should return 0.0", 0.0, rangeObjectUnderTest.getUpperBound(),
				0.000000001d);

	}

	// TC3 Positive Upper Bound
	@Test
	public void testGetUpperBoundPositive() {

		rangeObjectUnderTest = new Range(5.0, 10.0);
		assertEquals("getLowerBound: positive upper bound should return 10.0", 10.0,
				rangeObjectUnderTest.getUpperBound(), 0.000000001d);

	}

	// TC4 Equal Upper Bound
	@Test
	public void testGetUpperBoundEqualToLower() {

		rangeObjectUnderTest = new Range(5.0, 5.0);
		assertEquals("getLowerBound: equal upper bound should return 5.0", 5.0, rangeObjectUnderTest.getUpperBound(),
				0.000000001d);

	}

	// ============================================= contains =============================================

	// TC1 Value Below Range
	@Test
	public void testContainsValueBelowRange() {

		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("contains: value below range should return false", false, rangeObjectUnderTest.contains(5.0));

	}

	// TC2 Value At lower boundary
	@Test
	public void testContainsValueAtLowerBoundary() {

		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("contains: value at lower boundary should return true", true, rangeObjectUnderTest.contains(10.0));

	}
	
	// TC3 Value Inside Range
	@Test
	public void testContainsValueInsideRange() {
				
		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("contains: value inside range should return true", true, rangeObjectUnderTest.contains(15.0));
				
	}
	
	// TC4 Value at upper boundary
	@Test
	public void testContainsValueAtUpperBoundary() {
				
		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("contains: value at upper boundary should return true", true, rangeObjectUnderTest.contains(20.0));
				
	}
	
	// TC5 Value above range
	@Test
	public void testContainsValueAboveRange() {
					
		rangeObjectUnderTest = new Range(10.0, 20.0);
		assertEquals("contains: value above range should return false", false, rangeObjectUnderTest.contains(25.0));
					
	}
	
	
	// ============================================= constrain =============================================
	
	// TC1 Value below range
	@Test
	public void testConstrainValueBelowRange() {
		
		assertEquals("constrain: value below range should return lower bound -1.0", 
				-1.0, rangeObjectUnderTest.constrain(-2.0), 0.000000001d);
						
	}
	
	// TC2 Value inside range
	@Test
	public void testConstrainValueInsideRange() {
			
		assertEquals("constrain: value inside range should return itself 0.0", 
				0.0, rangeObjectUnderTest.constrain(0.0), 0.000000001d);
							
	}
	
	// TC3 Value above range
	@Test
	public void testConstrainValueAboveRange() {
			
		assertEquals("constrain: value above range should return upper bound 1.0", 
				1.0, rangeObjectUnderTest.constrain(2.0), 0.000000001d);
							
	}
	
	// TC4 Value on lower bound
	@Test
	public void testConstrainValueOnLowerBound() {
				
		assertEquals("constrain: value on lower bound should return itself -1.0", 
				-1.0, rangeObjectUnderTest.constrain(-1.0), 0.000000001d);
								
	}
		
	// TC5 Value on upper bound
	@Test
	public void testConstrainValueOnUpperBound() {
					
		assertEquals("constrain: value on upper bound should return itself 1.0", 
				1.0, rangeObjectUnderTest.constrain(1.0), 0.000000001d);
									
	}	

}
