package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class WeatherAndMathUtilsTest {

	// ====================================================================
	// Identity tests 
	// ====================================================================

	@Test
	public void testStudentIdentity() {
		String studentId = "225188455";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Vansh Sharma"; 
		Assert.assertNotNull("Student name is null", studentName);
	}

	// ====================================================================
	// isEven tests — cover both branches (true and false)
	// ====================================================================

	@Test
	public void testTrueNumberIsEven() {
		Assert.assertTrue("4 should be even", WeatherAndMathUtils.isEven(4));
	}

	@Test
	public void testFalseNumberIsEven() {
		// Was Assert.fail; replaced with a real assertion that exercises
		// the odd path of isEven.
		Assert.assertFalse("7 should not be even", WeatherAndMathUtils.isEven(7));
	}

	@Test
	public void testZeroIsEven() {
		Assert.assertTrue("0 should be even", WeatherAndMathUtils.isEven(0));
	}

	// ====================================================================
	// isPrime tests — cover the n==1 branch, the loop-entered branches
	// ====================================================================

	@Test
	public void testIsPrimeOne() {
		// n == 1 hits the early return
		Assert.assertTrue("1 is treated as prime by this impl", WeatherAndMathUtils.isPrime(1));
	}

	@Test
	public void testIsPrimeOddNumber() {
		// Odd n > 1 enters the loop, isEven returns false each iteration,
		// loop completes and the method returns true.
		Assert.assertTrue("7 should be prime", WeatherAndMathUtils.isPrime(7));
	}

	@Test
	public void testIsPrimeEvenNumber() {
		// Even n > 1 enters the loop, isEven returns true on first iteration,
		// method returns false.
		Assert.assertFalse("8 should not be prime", WeatherAndMathUtils.isPrime(8));
	}

	// ====================================================================
	// weatherAdvice tests — cover every CANCEL / WARN / ALL CLEAR branch
	// ====================================================================

	// --- CANCEL branches ---

	@Test
	public void testCancelWeatherAdvice() {
		// windSpeed > DANGEROUS_WINDSPEED (70.0)
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.1, 0.0));
	}

	@Test
	public void testCancelDangerousRainfall() {
		// precipitation > DANGEROUS_RAINFALL (6.0)
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(0.0, 6.1));
	}

	@Test
	public void testCancelCombinedConcerning() {
		// windSpeed > 45 AND precipitation > 4 (but neither above dangerous)
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(46.0, 4.1));
	}

	// --- WARN branches ---

	@Test
	public void testWarnConcerningWindspeed() {
		// windSpeed > CONCERNING_WINDSPEED (45.0), precipitation low
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(45.1, 0.0));
	}

	@Test
	public void testWarnConcerningRainfall() {
		// precipitation > CONCERNING_RAINFALL (4.0), windspeed low
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(0.0, 4.1));
	}

	// --- ALL CLEAR branch ---

	@Test
	public void testAllClearWeatherAdvice() {
		// Both well below concerning thresholds
		Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(10.0, 1.0));
	}

	@Test
	public void testAllClearAtThresholds() {
		// Boundary check: exactly at concerning thresholds (uses '>' so
		// these should NOT trigger WARN).
		Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(45.0, 4.0));
	}
}
