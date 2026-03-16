import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RiskAnalysisParallel {
    public static void main(String[] args) {
        List<Investment> investments = new ArrayList<>();
        for (int i = 0; i < 1_000_000; i++) {
            investments.add(new Investment(Math.random() * 10000));
        }

        long start = System.currentTimeMillis();

        List<Double> riskResults = investments.parallelStream()
                .map(inv -> performComplexRiskAnalysis(inv))
                .collect(Collectors.toList());

        System.out.println("Analysis complete for: " + riskResults.size() + " items in " + (System.currentTimeMillis()-start) + "ms." );
    }

    private static double performComplexRiskAnalysis(Investment inv) {
        double result = inv.getValue();
        for (int i = 0; i < 1000; i++) {
            result = Math.sqrt(Math.pow(result, 1.2) / 0.99) + Math.sin(i);
        }
        return result;
    }
}
