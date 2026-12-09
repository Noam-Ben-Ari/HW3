package il.ac.tau.cs.software1.polynomial;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		coefficients = new double[]{0.0};
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = coefficients.clone();
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		int deg = 0;
		for (int i = 0; i < coefficients.length; i++) {
			if (coefficients[i] != 0.0) {
				deg = i;
			}
		}
		return deg;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n < coefficients.length) {
			return coefficients[n];
		}
		return 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n < coefficients.length) {
			coefficients[n] = c;
		} else {
			double[] updated_coefficients = new double[n + 1];
			for (int i = 0; i < coefficients.length; i++) {
				updated_coefficients[i] = coefficients[i];
			}
			for (int i = coefficients.length; i < n; i++) {
				updated_coefficients[i] = 0;
			}
			updated_coefficients[n] = c;
			coefficients = updated_coefficients;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		double[] co_sum = new double[Math.max(this.getDegree(), polynomial.getDegree()) + 1];
		for (int i = 0; i < co_sum.length; i++) {
			co_sum[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
		}
		Polynomial poly_sum = new Polynomial(co_sum);
		return poly_sum;
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] co_mul = this.coefficients.clone();
		for (int i = 0; i < co_mul.length; i++) {
			co_mul[i] *= a;
		}
		Polynomial poly_mul = new Polynomial(co_mul);
		return poly_mul;
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double val = 0.0;
		for (int i = 0; i < this.getDegree() + 1; i++) {
			val += this.getCoefficient(i) * Math.pow(x, i);
		}
		return val;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.getDegree() == 0) {
			return new Polynomial();
		}
		double[] derivative = coefficients.clone();
		shiftLeft(derivative);
		for (int i = 0; i < derivative.length; i++) {
			derivative[i] *= (i + 1);
		}
		return new Polynomial(derivative);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial first_derivative = this.getFirstDerivation();
		Polynomial second_derivative = first_derivative.getFirstDerivation();
		return (first_derivative.computePolynomial(x) == 0.0 
		&& second_derivative.computePolynomial(x) != 0);
	}

	// Shifts the elements of the given array one position to the left
	// Sets the last element to 0 (non-circular shift)
	private void shiftLeft(double[] arr) {
		for (int i = 0; i < arr.length - 1; i++) {
			arr[i] = arr[i + 1];
		}
		arr[arr.length - 1] = 0.0;
	}
}
