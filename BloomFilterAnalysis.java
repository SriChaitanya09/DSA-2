
public class BloomFilterAnalysis {

    public static void main(String[] args) {

        // Given values
        int n = 1000000;      // Number of keys
        int m = 10000000;     // Bit array size
        int k = 7;            // Number of hash functions

        // Calculate False Positive Rate (FPR)
        double fpr = Math.pow((1 - Math.exp(-(double) (k * n) / m)), k);

        // Calculate Optimal k
        double optimalK = ((double) m / n) * Math.log(2);

        // Display Results
        System.out.println("=== Bloom Filter Analysis ===");
        System.out.println("Number of Keys (n): " + n);
        System.out.println("Bit Array Size (m): " + m);
        System.out.println("Hash Functions (k): " + k);

        System.out.printf("\nFalse Positive Rate (FPR): %.4f%%\n", fpr * 100);

        System.out.printf("Optimal Number of Hash Functions: %.2f\n", optimalK);

        System.out.printf("Disk Read Savings: %.2f%%\n", (1 - fpr) * 100);
    }
}