package org.jfree.data.test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.jfree.data.DataUtilities;
import org.jfree.data.DefaultKeyedValues;
import org.jfree.data.DefaultKeyedValues2D;
import org.jfree.data.KeyedValues;
import org.jfree.data.Values2D;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class DataUtilitiesTest {

	private Values2D values2D;

	@Before
	public void setUp() {
		values2D = null;
		//Values2D are set to null to guarantee a clean state before each test
		//No single data config is shared across all test methods in the class, so cannot initiallise here globally
	}

	@After
	public void tearDown() {
		values2D = null;
	}

	// calculateColumnTotal(data, column)

	@Test
	// TC1
	public void testCalculateColumnTotalNullDataAndValidColumn() {
		try {
			DataUtilities.calculateColumnTotal(null, 0);
			fail("No exception thrown. Expected IllegalArgumentException for null data.");
		} catch (Exception e) {
			assertTrue("Incorrect exception type thrown", e.getClass().equals(IllegalArgumentException.class));
		}
	}

	@Test
	// TC2
	public void testCalculateColumnTotalNullDataAndInvalidLowerBoundaryColumn() {
		try {
			DataUtilities.calculateColumnTotal(null, -1);
			fail("No exception thrown. Expected IllegalArgumentException for null data.");
		} catch (Exception e) {
			assertTrue("Incorrect exception type thrown", e.getClass().equals(IllegalArgumentException.class));
		}
	}

	@Test
	// TC3
	public void testCalculateColumnTotalNullDataAndInvalidUpperBoundaryColumn() {
		try {
			DataUtilities.calculateColumnTotal(null, 2);
			fail("No exception thrown. Expected IllegalArgumentException for null data.");
		} catch (Exception e) {
			assertTrue("Incorrect exception type thrown", e.getClass().equals(IllegalArgumentException.class));
		}
	}

	@Test
	// TC4
	public void testCalculateColumnTotalValidDataAndValidColumn() {
		DefaultKeyedValues2D testValues = new DefaultKeyedValues2D();
		testValues.addValue(-2.0, 0, 0);
		testValues.addValue(7.0, 0, 1);
		testValues.addValue(5.0, 1, 0);
		testValues.addValue(1.0, 1, 1);
		testValues.addValue(-1.0, 2, 0);
		testValues.addValue(9.0, 2, 1);
		values2D = testValues;

		assertEquals("Wrong sum returned for column 0. It should be 2.0", 2.0,
				DataUtilities.calculateColumnTotal(values2D, 0), 0.0000001d);

	}

	@Test
	// TC5
	public void testCalculateColumnTotalValidDataAndInvalidLowerBoundaryColumn() {
		DefaultKeyedValues2D testValues = new DefaultKeyedValues2D();
		testValues.addValue(-2.0, 0, 0);
		testValues.addValue(7.0, 0, 1);
		testValues.addValue(5.0, 1, 0);
		testValues.addValue(1.0, 1, 1);
		testValues.addValue(-1.0, 2, 0);
		testValues.addValue(9.0, 2, 1);
		values2D = testValues;

		try {
			assertEquals("Invalid column should return 0.0", 0.0, DataUtilities.calculateColumnTotal(values2D, -1),
					0.0000001d);

		} catch (Exception e) {
			fail("Exception should not be thrown. Invalid column should return 0");
		}
	}

	@Test
	// TC6
	public void testCalculateColumnTotalValidDataAndInvalidUpperBoundaryColumn() {
		DefaultKeyedValues2D testValues = new DefaultKeyedValues2D();
		testValues.addValue(-2.0, 0, 0);
		testValues.addValue(7.0, 0, 1);
		testValues.addValue(5.0, 1, 0);
		testValues.addValue(1.0, 1, 1);
		testValues.addValue(-1.0, 2, 0);
		testValues.addValue(9.0, 2, 1);
		values2D = testValues;

		try {
			assertEquals("Invalid out of upper bounds column should return 0.0", 0.0,
					DataUtilities.calculateColumnTotal(values2D, 2), 0.0000001d);

		} catch (Exception e) {
			fail("Exception should not be thrown. Invalid column should return 0");
		}
	}

	
	@Test
	// TC7
	public void testCalculateColumnTotalValidDataWithMissingCellAtRowZeroColumnOneAndValidColumnIndex() {
		DefaultKeyedValues2D testValues = new DefaultKeyedValues2D();
		testValues.addValue(5.0, 0, 0);
		testValues.addValue(null, 0, 1);
		testValues.addValue(5.0, 1, 0);
		testValues.addValue(1.0, 1, 1);
		testValues.addValue(-1.0, 2, 0);
		testValues.addValue(9.0, 2, 1);
		values2D = testValues;

		assertEquals("Incorrect Sum returned for column 0. Should be 9.0", 9.0,
				DataUtilities.calculateColumnTotal(values2D, 0), 0.0000001d);

	}

	@Test
	// TC8
	public void testCalculateColumnTotalValidDataWithMissingCellAtRowZeroColumnOneAndLowerInvalidColumnIndex() {
		DefaultKeyedValues2D testValues = new DefaultKeyedValues2D();
		testValues.addValue(5.0, 0, 0);
		testValues.addValue(null, 0, 1);
		testValues.addValue(5.0, 1, 0);
		testValues.addValue(1.0, 1, 1);
		testValues.addValue(-1.0, 2, 0);
		testValues.addValue(9.0, 2, 1);
		values2D = testValues;

		try {
			assertEquals("Invalid negative column should return 0.0", 0.0,
					DataUtilities.calculateColumnTotal(values2D, -1), 0.0000001d);
		} catch (Exception e) {
			fail("Exception should not be thrown. Invalid column should return 0");
		}

	}

	@Test
	// TC9
	public void testCalculateColumnTotalValidDDataWithMissingCellAtRowZeroColumnOneAndUpperInvalidColumnIndex() {
		DefaultKeyedValues2D testValues = new DefaultKeyedValues2D();
		testValues.addValue(5.0, 0, 0);
		testValues.addValue(null, 0, 1);
		testValues.addValue(5.0, 1, 0);
		testValues.addValue(1.0, 1, 1);
		testValues.addValue(-1.0, 2, 0);
		testValues.addValue(9.0, 2, 1);
		values2D = testValues;

		try {
			assertEquals("Invalid Upper out of bounds column should return 0.0", 0.0,
					DataUtilities.calculateColumnTotal(values2D, 2), 0.0000001d);
		} catch (Exception e) {
			fail("Exception should not be thrown. Invalid column should return 0");
		}

	}

	// calculateRowTotal(data, column)

	@Test
	// TC1
	public void testCalculateRowTotalNullDataAndValidRow() {
		try {
			DataUtilities.calculateRowTotal(null, 0);
			fail("No exception thrown. Expected IllegalArgumentException for null data.");
		} catch (Exception e) {
			assertTrue("Incorrect exception type thrown", e.getClass().equals(IllegalArgumentException.class));
		}
	}

	@Test
	// TC2
	public void testCalculateRowTotalNullDataAndInvalidLowerBoundaryRow() {
		try {
			DataUtilities.calculateRowTotal(null, -1);
			fail("No exception thrown. Expected IllegalArgumentException for null data.");
		} catch (Exception e) {
			assertTrue("Incorrect exception type thrown", e.getClass().equals(IllegalArgumentException.class));
		}
	}

	@Test
	// TC3
	public void testCalculateRowTotalNullDataAndInvalidUpperBoundaryRow() {
		try {
			DataUtilities.calculateRowTotal(null, 3);
			fail("No exception thrown. Expected IllegalArgumentException for null data.");
		} catch (Exception e) {
			assertTrue("Incorrect exception type thrown", e.getClass().equals(IllegalArgumentException.class));
		}
	}

	@Test
	// TC4
	public void testCalculateRowTotalValidDataAndValidRow() {
		DefaultKeyedValues2D testValues = new DefaultKeyedValues2D();
		testValues.addValue(-2.0, 0, 0);
		testValues.addValue(7.0, 0, 1);
		testValues.addValue(5.0, 1, 0);
		testValues.addValue(1.0, 1, 1);
		testValues.addValue(-1.0, 2, 0);
		testValues.addValue(9.0, 2, 1);
		values2D = testValues;

		assertEquals("Wrong sum returned for row 0. It should be 5.0", 5.0,
				DataUtilities.calculateRowTotal(values2D, 0), 0.0000001d);
	}

	@Test
	// TC5
	public void testCalculateRowTotalValidDataAndInvalidLowerBoundaryRow() {
		DefaultKeyedValues2D testValues = new DefaultKeyedValues2D();
		testValues.addValue(-2.0, 0, 0);
		testValues.addValue(7.0, 0, 1);
		testValues.addValue(5.0, 1, 0);
		testValues.addValue(1.0, 1, 1);
		testValues.addValue(-1.0, 2, 0);
		testValues.addValue(9.0, 2, 1);
		values2D = testValues;

		try {
			assertEquals("Invalid negative row should return 0.0", 0.0, DataUtilities.calculateRowTotal(values2D, -1),
					0.0000001d);
		} catch (Exception e) {
			fail("Exception should not be thrown. Invalid row should return 0");
		}
	}

	@Test
	// TC6
	public void testCalculateRowTotalValidDataAndInvalidUpperBoundaryRow() {
		DefaultKeyedValues2D testValues = new DefaultKeyedValues2D();
		testValues.addValue(-2.0, 0, 0);
		testValues.addValue(7.0, 0, 1);
		testValues.addValue(5.0, 1, 0);
		testValues.addValue(1.0, 1, 1);
		testValues.addValue(-1.0, 2, 0);
		testValues.addValue(9.0, 2, 1);
		values2D = testValues;

		try {
			assertEquals("Invalid negative row should return 0.0", 0.0, DataUtilities.calculateRowTotal(values2D, 3),
					0.0000001d);
		} catch (Exception e) {
			fail("Exception should not be thrown. Invalid row should return 0");
		}
	}

	
	@Test
	// TC7
	public void testCalculateRowTotalValidDataWithEmptyRowZeroAndValidRow() {
		DefaultKeyedValues2D testValues = new DefaultKeyedValues2D();
		testValues.addValue(null, 0, 0);
		testValues.addValue(null, 0, 1);
		testValues.addValue(5.0, 1, 0);
		testValues.addValue(1.0, 1, 1);
		testValues.addValue(-1.0, 2, 0);
		testValues.addValue(9.0, 2, 1);
		values2D = testValues;

		assertEquals("Incorrect sum returned for empty row 0. Should be 0.0", 0.0,
				DataUtilities.calculateRowTotal(values2D, 0), 0.0000001d);

	}

	@Test
	// TC8
	public void testCalculateRowTotalValidDataWithEmptyRowZeroAndInvalidLowerBoundaryRow() {
		DefaultKeyedValues2D testValues = new DefaultKeyedValues2D();
		testValues.addValue(null, 0, 0);
		testValues.addValue(null, 0, 1);
		testValues.addValue(5.0, 1, 0);
		testValues.addValue(1.0, 1, 1);
		testValues.addValue(-1.0, 2, 0);
		testValues.addValue(9.0, 2, 1);
		values2D = testValues;

		try {
			assertEquals("Invalid Lower bound row should return 0.0", 0.0,
					DataUtilities.calculateRowTotal(values2D, -1), 0.0000001d);
		} catch (Exception e) {
			fail("Exception should not be thrown. Invalid row should return 0");
		}

	}

	@Test
	// TC9
	public void testCalculateRowTotalValidDataWithEmptyRowZeroAndInvalidUpperBoundaryRow() {
		DefaultKeyedValues2D testValues = new DefaultKeyedValues2D();
		testValues.addValue(null, 0, 0);
		testValues.addValue(null, 0, 1);
		testValues.addValue(5.0, 1, 0);
		testValues.addValue(1.0, 1, 1);
		testValues.addValue(-1.0, 2, 0);
		testValues.addValue(9.0, 2, 1);
		values2D = testValues;

		try {
			assertEquals("Invalid out of range upper bound row should return 0.0", 0.0,
					DataUtilities.calculateRowTotal(values2D, 3), 0.0000001d);
		} catch (Exception e) {
			fail("Exception should not be thrown. Invalid row should return 0");
		}

	}
	

	// createNumberArray(data)

	// TC1
	@Test
	public void testCreateNumberArrayNullData() {
		try {
			DataUtilities.createNumberArray(null);
			fail("No exception thrown. Expected IllegalArgumentException for null data.");
		} catch (Exception e) {
			assertTrue("Incorrect exception type thrown", e.getClass().equals(IllegalArgumentException.class));
		}
	}

	// TC2
	@Test
	public void testCreateNumberArrayValidMixedData() {
		double[] data = { -2.0, 7.0, 3.0 };
		Number[] result = DataUtilities.createNumberArray(data);

		assertEquals("Returned array length should be 3", 3, result.length);

		assertEquals("Wrong value at index 0. Should be -2.0", Double.valueOf(-2.0), result[0]); // we need a double
																									// object not a
																									// primative double
																									// and so we used
																									// Double.valeOf
		assertEquals("Wrong value at index 1. Should be 7.0", Double.valueOf(7.0), result[1]);
		assertEquals("Wrong value at index 2. Should be 3.0", Double.valueOf(3.0), result[2]);
	}

	@Test
	// TC3
	public void testCreateNumberArrayEmptyData() {
		double[] data = {};
		Number[] result = DataUtilities.createNumberArray(data);

		assertEquals("Returned array length for empty input should be 0", 0, result.length);
	}

	// createNumberArray2D(data)

	// TC1
	@Test
	public void testCreateNumberArray2DNullData() {
		try {
			DataUtilities.createNumberArray2D(null);
			fail("No exception thrown. Expected IllegalArgumentException for null data.");
		} catch (Exception e) {
			assertTrue("Incorrect exception type thrown", e.getClass().equals(IllegalArgumentException.class));
		}
	}

	// TC2
	@Test
	public void testCreateNumberArray2DValidMixedData() {
		double[][] data = { { -2.0, 7.0, 3.0 }, { 2.0, -4.0, -5.0 } };

		Number[][] result = DataUtilities.createNumberArray2D(data);

		assertEquals("Returned outer array length should be 2", 2, result.length);

		assertEquals("Returned inner array length at row 0 should be 3", 3, result[0].length);
		assertEquals("Returned inner array length at row 1 should be 3", 3, result[1].length);

		assertEquals("Wrong value at [0][0]. Should be -2.0", Double.valueOf(-2.0), result[0][0]);
		assertEquals("Wrong value at [0][1]. Should be 7.0", Double.valueOf(7.0), result[0][1]);
		assertEquals("Wrong value at [0][2]. Should be 3.0", Double.valueOf(3.0), result[0][2]);

		assertEquals("Wrong value at [1][0]. Should be 2.0", Double.valueOf(2.0), result[1][0]);
		assertEquals("Wrong value at [1][1]. Should be -4.0", Double.valueOf(-4.0), result[1][1]);
		assertEquals("Wrong value at [1][2]. Should be -5.0", Double.valueOf(-5.0), result[1][2]);
	}

	// TC3
	@Test
	public void testCreateNumberArray2DEmptyOuterArray() {
		double[][] data = {};

		Number[][] result = DataUtilities.createNumberArray2D(data);

		assertEquals("Returned outer array length for empty input should be 0", 0, result.length);
	}

	// TC4
	@Test
	public void testCreateNumberArray2DValidDataWithEmptyInnerArray() {
		double[][] data = { {}, { 1.0, 2.0, 3.0 } };

		Number[][] result = DataUtilities.createNumberArray2D(data);

		assertEquals("Returned outer array length should be 2", 2, result.length);
		assertEquals("Returned inner array length at row 0 should be 0", 0, result[0].length);
		assertEquals("Returned inner array length at row 1 should be 3", 3, result[1].length);

		assertEquals("Wrong value at [1][0]. Should be 1.0", Double.valueOf(1.0), result[1][0]);
		assertEquals("Wrong value at [1][1]. Should be 2.0", Double.valueOf(2.0), result[1][1]);
		assertEquals("Wrong value at [1][2]. Should be 3.0", Double.valueOf(3.0), result[1][2]);
	}

	// getCumulativePercentages(data)

	@Test
	// TC1
	public void testGetCumulativePercentagesNullData() {
		try {
			DataUtilities.getCumulativePercentages(null);
			fail("No exception thrown. Expected IllegalArgumentException for null data.");
		} catch (Exception e) {
			assertTrue("Incorrect exception type thrown", e.getClass().equals(IllegalArgumentException.class));
		}
	}

	@Test
	// TC2
	public void testGetCumulativePercentagesValidPositiveData() {
		DefaultKeyedValues data = new DefaultKeyedValues();
		data.addValue("0", 5.0);
		data.addValue("1", 9.0);
		data.addValue("2", 2.0);

		KeyedValues result = DataUtilities.getCumulativePercentages(data);

		assertEquals("Returned result should contain 3 items", 3, result.getItemCount());
		assertEquals("Wrong cumulative percentage at key 0. Should be 0.3125", 0.3125, result.getValue(0).doubleValue(),
				0.0000001d);
		assertEquals("Wrong cumulative percentage at key 1. Should be 0.875", 0.875, result.getValue(1).doubleValue(),
				0.0000001d);
		assertEquals("Wrong cumulative percentage at key 2. Should be 1.0", 1.0, result.getValue(2).doubleValue(),
				0.0000001d);
	}

	@Test
	// TC3
	public void testGetCumulativePercentagesValidMixedData() {
		DefaultKeyedValues data = new DefaultKeyedValues();
		data.addValue("0", -5.0);
		data.addValue("1", 9.0);
		data.addValue("2", -2.0);

		KeyedValues result = DataUtilities.getCumulativePercentages(data);

		assertEquals("Returned result should contain 3 items", 3, result.getItemCount());
		assertEquals("Wrong cumulative percentage at key 0. Should be -2.5", -2.5, result.getValue(0).doubleValue(),
				0.0000001d);
		assertEquals("Wrong cumulative percentage at key 1. Should be 2.0", 2.0, result.getValue(1).doubleValue(),
				0.0000001d);
		assertEquals("Wrong cumulative percentage at key 2. Should be 1.0", 1.0, result.getValue(2).doubleValue(),
				0.0000001d);
	}

	@Test
	// TC4
	public void testGetCumulativePercentagesEmptyData() {
		DefaultKeyedValues data = new DefaultKeyedValues();

		KeyedValues result = DataUtilities.getCumulativePercentages(data);

		assertEquals("Returned result for empty input should contain 0 items", 0, result.getItemCount());
	}

}