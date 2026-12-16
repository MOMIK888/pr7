package ru.edu.pr03;

public class SelfCheck {
    public static void main(String[] args) {
        boolean ok = true;
        ApprovalRouter router = new ApprovalRouter();

        // 1. Персональные данные
        ok &= router.route(10_000, true, RiskLevel.LOW, true) == ApprovalRoute.SECURITY_REVIEW;
        // 2. Высокий риск
        ok &= router.route(100_000, false, RiskLevel.HIGH, false) == ApprovalRoute.DIRECTOR_REVIEW;
        
        // 3. Точная граница (включительно)
        ok &= router.route(40, false, RiskLevel.LOW, false) == ApprovalRoute.FINANCE_REVIEW;
        // 4. Ниже границы (срочная)
        ok &= router.route(39, true, RiskLevel.LOW, false) == ApprovalRoute.FAST_TRACK;
        // 5. Ниже границы (обычная)
        ok &= router.route(39, false, RiskLevel.LOW, false) == ApprovalRoute.STANDARD;
        
        // 6. Из sample.csv
        ok &= router.route(120_000, true, RiskLevel.LOW, false) == ApprovalRoute.FINANCE_REVIEW;
        ok &= router.route(500_000, false, RiskLevel.LOW, false) == ApprovalRoute.FINANCE_REVIEW;
        ok &= router.route(10_000, true, RiskLevel.HIGH, false) == ApprovalRoute.DIRECTOR_REVIEW;
        ok &= router.route(10_000, true, RiskLevel.LOW, true) == ApprovalRoute.SECURITY_REVIEW;

        System.out.println(ok ? "PASS" : "FAIL complete TODO methods");
    }
}