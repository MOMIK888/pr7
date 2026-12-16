package ru.edu.pr03;

public class ApprovalRouter {
    // Вариант 7: порог = 40
    public static final long FINANCE_LIMIT = 40L;

    public ApprovalRoute route(long amount, boolean urgent, RiskLevel risk, boolean containsPersonalData) {
        // 1. Самое строгое правило
        if (containsPersonalData) {
            return ApprovalRoute.SECURITY_REVIEW;
        }
        
        // 2. Высокий риск
        if (risk == RiskLevel.HIGH) {
            return ApprovalRoute.DIRECTOR_REVIEW;
        }
        
        // 3. Финансовое согласование
        if (amount >= FINANCE_LIMIT) {
            return ApprovalRoute.FINANCE_REVIEW;
        }
        
        // 4. Срочная заявка
        if (urgent) {
            return ApprovalRoute.FAST_TRACK;
        }
        
        return ApprovalRoute.STANDARD;
    }
}