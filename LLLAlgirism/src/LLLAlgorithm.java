import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.lang.Math;

/**
 * Helper class for vector operations needed in LLL.
 */
class VectorUtils {

    /**
     * Calculates the dot product of two vectors.
     * Assumes vectors have the same dimension.
     */
    public static double dotProduct(List<Double> v1, List<Double> v2) {
        double sum = 0;
        for (int i = 0; i < v1.size(); i++) {
            sum += v1.get(i) * v2.get(i);
        }
        return sum;
    }

    /**
     * Calculates the squared Euclidean norm (||v||^2) of a vector.
     */
    public static double normSquared(List<Double> v) {
        return dotProduct(v, v);
    }

    /**
     * Subtracts vector v2 from vector v1 (v1 - v2).
     * Assumes vectors have the same dimension.
     */
    public static ArrayList<Double> subtract(List<Double> v1, List<Double> v2) {
        ArrayList<Double> result = new ArrayList<>(v1.size());
        for (int i = 0; i < v1.size(); i++) {
            result.add(v1.get(i) - v2.get(i));
        }
        return result;
    }

    /**
     * Adds vector v2 to vector v1 (v1 + v2).
     * Assumes vectors have the same dimension.
     */
    public static ArrayList<Double> add(List<Double> v1, List<Double> v2) {
        ArrayList<Double> result = new ArrayList<>(v1.size());
        for (int i = 0; i < v1.size(); i++) {
            result.add(v1.get(i) + v2.get(i));
        }
        return result;
    }

    /**
     * Multiplies a vector by a scalar.
     */
    public static ArrayList<Double> scalarMultiply(double scalar, List<Double> v) {
        ArrayList<Double> result = new ArrayList<>(v.size());
        for (Double component : v) {
            result.add(scalar * component);
        }
        return result;
    }

    /**
     * Creates a deep copy of a vector.
     */
    public static ArrayList<Double> copy(List<Double> v) {
        return new ArrayList<>(v);
    }
}

/**
 * Holds the result of Gram-Schmidt Orthogonalization.
 */
class GsoResult {
    // Orthogonal vectors b_i*
    ArrayList<ArrayList<Double>> bStar;
    // Projection coefficients mu[j][i] = u_{j+1, i+1} from paper (b_i . b_j*) / ||b_j*||^2
    double[][] mu;
    // Squared norms of orthogonal vectors ||b_i*||^2
    double[] normSquaredBStar;

    GsoResult(int n, int dim) {
        bStar = new ArrayList<>(n);
        mu = new double[n][n];
        normSquaredBStar = new double[n];
    }
}

/**
 * Implements the Lenstra-Lenstra-Lovasz (LLL) Lattice Basis Reduction Algorithm.
 */
public class LLLAlgorithm {

    // The delta factor for the Lovasz condition. Paper uses 3/4.
    // Must be in (1/4, 1).
    private final double delta;
    private static final double EPSILON = 1e-12; // For floating point comparisons

    public LLLAlgorithm(double delta) {
        if (delta <= 0.25 || delta >= 1.0) {
            throw new IllegalArgumentException("Delta must be between 0.25 and 1.0");
        }
        this.delta = delta;
    }

    public LLLAlgorithm() {
        this(0.75); // Default delta = 3/4 as per paper's example
    }

    /**
     * Performs Gram-Schmidt Orthogonalization on the given basis.
     * Calculates b_i* and mu_ji = (b_i . b_j*) / ||b_j*||^2
     *
     * @param basis The current basis {b_1, ..., b_n}.
     * @return GsoResult containing b*, mu, and squared norms of b*.
     */
    private GsoResult gramSchmidt(ArrayList<ArrayList<Double>> basis) {
        int n = basis.size();
        if (n == 0) {
            return new GsoResult(0, 0);
        }
        int dim = basis.get(0).size();
        GsoResult gso = new GsoResult(n, dim);

        for (int i = 0; i < n; i++) {
            ArrayList<Double> b_i = basis.get(i);
            ArrayList<Double> b_i_star = VectorUtils.copy(b_i); // Start with b_i

            // Subtract projections onto previous b_j*
            for (int j = 0; j < i; j++) {
                ArrayList<Double> b_j_star = gso.bStar.get(j);
                double normSq_b_j_star = gso.normSquaredBStar[j];

                // Handle potential linear dependency / zero vector
                if (normSq_b_j_star < EPSILON) {
                    gso.mu[j][i] = 0.0; // Or handle as error depending on requirements
                } else {
                    gso.mu[j][i] = VectorUtils.dotProduct(b_i, b_j_star) / normSq_b_j_star;
                }
                b_i_star = VectorUtils.subtract(b_i_star, VectorUtils.scalarMultiply(gso.mu[j][i], b_j_star));
            }

            gso.bStar.add(b_i_star);
            gso.normSquaredBStar[i] = VectorUtils.normSquared(b_i_star);
            // Set mu[i][i] = 1 (as per paper B = B* U, U diagonal is 1)
            gso.mu[i][i] = 1.0;
        }
        return gso;
    }


    /**
     * Reduces the given lattice basis using the LLL algorithm.
     *
     * @param basisInput An ArrayList where each inner ArrayList represents a column vector b_i.
     *                   The input list will be modified in place.
     * @return The LLL-reduced basis (the modified input list).
     */
    public ArrayList<ArrayList<Double>> reduceBasis(ArrayList<ArrayList<Double>> basisInput) {
        // Work on a copy if you don't want to modify the original list outside this method
        ArrayList<ArrayList<Double>> basis = basisInput; // Modify in place

        int n = basis.size();
        if (n == 0) {
            return basis; // Nothing to reduce
        }
        // int dim = basis.get(0).size(); // Dimension of the space

        // Initialize k (index corresponding to b_{k+1} in paper's 1-based indexing)
        int k = 1; // Start checking condition between b_1 and b_2 (indices 0 and 1)

        // Initial Gram-Schmidt
        GsoResult gso = gramSchmidt(basis);

        while (k < n) {
            // --- Step 1: Size Reduction ---
            // Reduce b_k using b_j for j = k-1 down to 0
            // Corresponds to ensuring |u_{j,k}| <= 1/2 for j < k
            // In paper's Algorithm 1, this is the inner loop of Step 1
            for (int j = k - 1; j >= 0; j--) {
                double mu_jk = gso.mu[j][k]; // mu for b_k projected on b_j*
                long m = Math.round(mu_jk); // Nearest integer

                if (Math.abs(m) > 0) { // Only modify if rounding is non-zero
                    // b_k = b_k - m * b_j
                    basis.set(k, VectorUtils.subtract(basis.get(k), VectorUtils.scalarMultiply(m, basis.get(j))));

                    // Basis vector b_k changed, GSO is invalid. Recompute.
                    // Optimization note: Only parts of GSO truly change, but full recompute is safest/simplest.
                    gso = gramSchmidt(basis);
                }
            }

            // --- Step 2: Lovasz Condition Check & Swap ---
            // Corresponds to checking Condition 2: || b_k* + mu_{k-1,k} b_{k-1}* ||^2 >= delta * || b_{k-1}* ||^2
            // If condition fails (swap condition): || b_k* + mu_{k-1,k} b_{k-1}* ||^2 < delta * || b_{k-1}* ||^2
            // The paper uses `i` where we use `k-1`. It checks between b_i and b_{i+1}.
            // Here we check between b_{k-1} and b_k (indices k-1 and k).

            double normSq_bk_star = gso.normSquaredBStar[k];
            double normSq_bk_1_star = gso.normSquaredBStar[k - 1];
            double mu_k_1_k = gso.mu[k - 1][k]; // mu for b_k projected on b_{k-1}*

            // Check the swap condition:
            // ||b_k*||^2 + (mu_{k-1,k}^2 * ||b_{k-1}*||^2) < delta * ||b_{k-1}*||^2
            // This uses the property that b_k* and b_{k-1}* are orthogonal.
            // Avoid recalculating normSq_bk_1_star if it's near zero.
            if (normSq_bk_1_star < EPSILON) {
                // Handle linearly dependent basis case if necessary.
                // If ||b_{k-1}*|| is zero, the condition technically involves 0 < delta * 0.
                // Often implies vectors k-1 and k should be swapped or handled.
                // For simplicity, let's proceed, potentially swapping if ||b_k*|| isn't also zero.
                // If ||b_k*|| is also zero, advancing k might be appropriate.
                // Let's assume the condition fails if ||b_{k-1}*|| is zero and ||b_k*|| > 0.
                if (normSq_bk_star > EPSILON) {
                    // Swap condition met because LHS > 0 and RHS = 0 (or very small)
                    // Perform swap
                    Collections.swap(basis, k, k - 1);

                    // GSO is now invalid due to swap. Recompute.
                    gso = gramSchmidt(basis);

                    // Go back to check the previous pair: k = max(1, k-1)
                    k = Math.max(1, k - 1);
                } else {
                    // Both ||b_{k-1}*|| and ||b_k*|| are zero/small. Advance k.
                    k++;
                }

            } else if (normSq_bk_star + mu_k_1_k * mu_k_1_k * normSq_bk_1_star < delta * normSq_bk_1_star) {
                // Lovasz condition failed, perform swap
                // Swap b_k and b_{k-1}
                Collections.swap(basis, k, k - 1);

                // GSO is now invalid due to swap. Recompute.
                gso = gramSchmidt(basis);

                // Go back to check the previous pair: k = max(1, k-1)
                // This corresponds to "go to step 1" in the paper's algorithm description
                k = Math.max(1, k - 1);

            } else {
                // Lovasz condition holds, move to the next vector
                k++;
            }
        } // End while loop

        return basis; // Return the modified basis
    }

    /**
     * Helper to print a basis (list of vectors).
     */
    public static void printBasis(String title, ArrayList<ArrayList<Double>> basis) {
        System.out.println(title);
        if (basis == null || basis.isEmpty()) {
            System.out.println("[]");
            return;
        }
        int n = basis.size();
        int dim = basis.get(0).size();
        for (int i = 0; i < n; i++) {
            System.out.print("  b" + (i + 1) + ": [");
            for (int j = 0; j < dim; j++) {
                System.out.printf("%.4f", basis.get(i).get(j));
                if (j < dim - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
        System.out.println("-".repeat(20));
    }


    // --- Example Usage ---
    public static void main(String[] args) {
        // Example Basis (vectors as columns in the list of lists)
        ArrayList<ArrayList<Double>> basis = new ArrayList<>();
        // Example from Wikipedia LLL page (slightly modified for clarity)
        // b1 = [1, 1, 1]
        // b2 = [-1, 0, 2]
        // b3 = [3, 5, 6]
        ArrayList<Double> b1 = new ArrayList<>(List.of(1.0, 1.0, 1.0, 1.0, 1.0, 1.0));
        ArrayList<Double> b2 = new ArrayList<>(List.of(-1.0, 0.0, 2.0, 3.3, 4.0, 5.0));
        ArrayList<Double> b3 = new ArrayList<>(List.of(3.0, 5.0, 6.0, 2.0, 3.0, 4.0));
        ArrayList<Double> b4 = new ArrayList<>(List.of(7.0, 7.0, 6.0, 8.0, 5.0, 2.0));
        ArrayList<Double> b5 = new ArrayList<>(List.of(8.0, 11.0, 17.0, 70.0, 5.0, 0.0));
        ArrayList<Double> b6 = new ArrayList<>(List.of(9.0, 13.0, 19.0, 5.0, 2.0, 1.0));

        basis.add(b1);
        basis.add(b2);
        basis.add(b3);
        basis.add(b4);
        basis.add(b5);
        basis.add(b6);

        printBasis("Original Basis:", basis);

        LLLAlgorithm lll = new LLLAlgorithm(0.75); // Use delta = 3/4
        ArrayList<ArrayList<Double>> reducedBasis = lll.reduceBasis(basis); // Modifies basis in place

        printBasis("LLL Reduced Basis (delta=0.75):", reducedBasis);

        // Example 2D basis from Figure 1 (approximated)
        ArrayList<ArrayList<Double>> basis2d = new ArrayList<>();
        // Unreduced: b1 = [1, 5], b2 = [1, 0] (visually similar to left side)
        basis2d.add(new ArrayList<>(List.of(1.0, 5.0)));
        basis2d.add(new ArrayList<>(List.of(1.0, 0.0)));

        // Reduced should be closer to b1' = [1, 0], b2' = [0, 5] or similar orthogonal-like vectors
        printBasis("\nOriginal 2D Basis:", basis2d);
        LLLAlgorithm lll2d = new LLLAlgorithm(0.75);
        ArrayList<ArrayList<Double>> reducedBasis2d = lll2d.reduceBasis(basis2d);
        printBasis("LLL Reduced 2D Basis:", reducedBasis2d);
        // Expected result (or permutation/sign change): b1=[1, 0], b2=[0, 5]
        // Let's trace:
        // Initial: b1=[1,5], b2=[1,0]
        // GSO: b1*=[1,5], ||b1*||^2=26. mu[0][1]=(b2.b1*)/||b1*||^2 = (1*1+0*5)/26 = 1/26.
        //      b2* = b2 - mu[0][1]b1* = [1,0] - (1/26)[1,5] = [25/26, -5/26]. ||b2*||^2 = (625+25)/26^2 = 650/676 = 125/135.2? = 25/26? (1*1+0*0 - (1/26)^2 * 26 = 1 - 1/26 = 25/26) YES
        // k=1. Size reduction: j=0. mu_01=1/26. m=round(1/26)=0. No change.
        // Lovasz check: ||b1*||^2 = 26, ||b2*||^2 = 25/26 ~= 0.96. mu_01=1/26.
        // Check: ||b2*||^2 + mu_01^2 * ||b1*||^2 < delta * ||b1*||^2
        //        (25/26) + (1/26)^2 * 26 < 0.75 * 26
        //        25/26 + 1/26           < 19.5
        //        1                      < 19.5. Condition holds. k++. k=2. Loop ends.
        // Wait, Figure 1 shows a reduction happens. What's different?
        // Maybe the initial basis order? Let b1=[1,0], b2=[1,5]
        ArrayList<ArrayList<Double>> basis2d_rev = new ArrayList<>();
        basis2d_rev.add(new ArrayList<>(List.of(1.0, 0.0)));
        basis2d_rev.add(new ArrayList<>(List.of(1.0, 5.0)));
        printBasis("\nOriginal 2D Basis (Reversed):", basis2d_rev);
        LLLAlgorithm lll2d_rev = new LLLAlgorithm(0.75);
        ArrayList<ArrayList<Double>> reducedBasis2d_rev = lll2d_rev.reduceBasis(basis2d_rev);
        printBasis("LLL Reduced 2D Basis (Reversed):", reducedBasis2d_rev);
        // Trace: b1=[1,0], b2=[1,5].
        // GSO: b1*=[1,0], ||b1*||^2=1. mu[0][1]=(b2.b1*)/||b1*||^2 = (1*1+5*0)/1 = 1.
        //      b2* = b2 - mu[0][1]b1* = [1,5] - 1*[1,0] = [0,5]. ||b2*||^2 = 25.
        // k=1. Size reduction: j=0. mu_01=1. m=round(1)=1.
        //      b2 = b2 - m*b1 = [1,5] - 1*[1,0] = [0,5]. Basis becomes {[1,0], [0,5]}.
        //      Recompute GSO: b1*=[1,0], ||b1*||^2=1. mu[0][1]=(b2.b1*)/||b1*||^2 = ([0,5].[1,0])/1 = 0.
        //                     b2* = b2 - mu[0][1]b1* = [0,5] - 0*[1,0] = [0,5]. ||b2*||^2=25.
        // Lovasz check: ||b1*||^2=1, ||b2*||^2=25, mu_01=0.
        // Check: ||b2*||^2 + mu_01^2 * ||b1*||^2 < delta * ||b1*||^2
        //        25 + 0 < 0.75 * 1
        //        25 < 0.75. FALSE. Condition holds. k++. k=2. Loop ends.
        // Result: {[1,0], [0,5]}. This looks reduced and matches Figure 1 right side.

    }
}
