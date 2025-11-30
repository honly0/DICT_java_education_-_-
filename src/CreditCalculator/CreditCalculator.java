package CreditCalculator;

public class CreditCalculator {

    public static void main(String[] args) {
        // Читаем параметры из системных свойств (-Dtype=... и т.д.)
        String type = System.getProperty("type");          // "diff" или "annuity"
        String principalStr = System.getProperty("principal");
        String paymentStr = System.getProperty("payment");
        String periodsStr = System.getProperty("periods");
        String interestStr = System.getProperty("interest");

        // Минимальная валидация: обязательны type и interest (для всех корректных вариантов)
        if (type == null || interestStr == null ||
                (!type.equals("diff") && !type.equals("annuity"))) {
            System.out.println("Incorrect parameters.");
            return;
        }

        // Парсим общие параметры, если они есть
        Double principal = parsePositiveDouble(principalStr);
        Double payment = parsePositiveDouble(paymentStr);
        Integer periods = parsePositiveInt(periodsStr);
        Double interest = parsePositiveDouble(interestStr);

        if (interest == null) {
            System.out.println("Incorrect parameters.");
            return;
        }

        // Номинальная месячная процентная ставка i
        double i = interest / 100.0 / 12.0;  // i = interest / (12 * 100) :contentReference[oaicite:0]{index=0}

        // -------- TYPE = DIFF (диференційовані платежі) --------
        if ("diff".equals(type)) {
            // Для diff по методичці: principal, periods, interest обязательно; payment быть НЕ должно 
            if (principal == null || periods == null || payment != null) {
                System.out.println("Incorrect parameters.");
                return;
            }

            double totalPaid = 0.0;

            for (int m = 1; m <= periods; m++) {
                // Формула диференційованого платежу:
                // Dm = P/n + i * (P - P*(m-1)/n) 
                double d = principal / periods
                        + i * (principal - principal * (m - 1) / periods);
                int monthlyPayment = (int) Math.ceil(d); // округлення вгору
                totalPaid += monthlyPayment;

                System.out.printf("Month %d: payment is %d%n", m, monthlyPayment);
            }

            int overpayment = (int) Math.round(totalPaid - principal);
            System.out.printf("Overpayment = %d%n", overpayment);
            return;
        }

        // -------- TYPE = ANNUITY --------
        if ("annuity".equals(type)) {
            // Для аннуитетних платежів завжди потрібен interest,
            // а з principal / payment / periods одне з трьох ми НЕ задаємо – саме його і рахуємо 

            int knownCount = 0;
            if (principal != null) knownCount++;
            if (payment != null) knownCount++;
            if (periods != null) knownCount++;

            // Якщо задано не рівно два параметри з трьох – це помилка
            if (knownCount != 2) {
                System.out.println("Incorrect parameters.");
                return;
            }

            // ---- Вариант 1: считаем КОЛИЧЕСТВО ПЛАТЕЖЕЙ n ----
            if (principal != null && payment != null && periods == null) {
                // n = log(A / (A - i*P)) / log(1 + i)
                double A = payment;
                double P = principal;

                int n = (int) Math.ceil(
                        Math.log(A / (A - i * P)) / Math.log(1 + i)
                );

                // Переводим месяцы в годы / месяцы для вывода :contentReference[oaicite:4]{index=4}
                int years = n / 12;
                int months = n % 12;

                StringBuilder sb = new StringBuilder("It will take ");
                if (years > 0) {
                    sb.append(years).append(" year");
                    if (years > 1) sb.append("s");
                    if (months > 0) sb.append(" and ");
                }
                if (months > 0) {
                    sb.append(months).append(" month");
                    if (months > 1) sb.append("s");
                }
                sb.append(" to repay this loan!");
                System.out.println(sb);

                int overpayment = (int) Math.round(A * n - P);
                System.out.printf("Overpayment = %d%n", overpayment);
                return;
            }

            // ---- Вариант 2: считаем ЕЖЕМЕСЯЧНЫЙ ПЛАТЕЖ A ----
            if (principal != null && payment == null && periods != null) {
                double P = principal;
                int n = periods;

                // A = P * [ i * (1 + i)^n / ((1 + i)^n - 1) ]
                double pow = Math.pow(1 + i, n);
                double A = P * (i * pow / (pow - 1));
                int annuityPayment = (int) Math.ceil(A); // округляем вверх :contentReference[oaicite:5]{index=5}

                System.out.printf("Your annuity payment = %d!%n", annuityPayment);

                int overpayment = (int) Math.round(annuityPayment * n - P);
                System.out.printf("Overpayment = %d%n", overpayment);
                return;
            }

            // ---- Вариант 3: считаем ОСНОВНУЮ СУММУ КРЕДИТА P ----
            if (principal == null && payment != null && periods != null) {
                double A = payment;
                int n = periods;

                double pow = Math.pow(1 + i, n);
                // P = A / [ i * (1 + i)^n / ((1 + i)^n - 1) ]
                double P = A / (i * pow / (pow - 1));
                int loanPrincipal = (int) Math.floor(P); // округляем вниз :contentReference[oaicite:6]{index=6}

                System.out.printf("Your loan principal = %d!%n", loanPrincipal);

                int overpayment = (int) Math.round(A * n - loanPrincipal);
                System.out.printf("Overpayment = %d%n", overpayment);
                return;
            }

            // На всякий случай:
            System.out.println("Incorrect parameters.");
        }
    }

    // ----------------- ВСПОМОГАТЕЛЬНЫЕ МЕТОДЫ -----------------

    // Парсим положительное целое (используем для periods)
    private static Integer parsePositiveInt(String value) {
        if (value == null) return null;
        try {
            int v = Integer.parseInt(value);
            return v > 0 ? v : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    // Парсим положительное число с плавающей точкой (principal, payment, interest)
    private static Double parsePositiveDouble(String value) {
        if (value == null) return null;
        try {
            double v = Double.parseDouble(value);
            return v > 0 ? v : null;
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
