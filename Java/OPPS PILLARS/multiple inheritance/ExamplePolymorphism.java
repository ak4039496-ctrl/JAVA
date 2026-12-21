// Example of multilevel inheritance.
class Report {
    void print() {
        System.out.println("Printing a general report");
    }
}

class SalesReport extends Report {
    @Override
    void print() {
        System.out.println("Printing sales totals");
    }
}

class MonthlySalesReport extends SalesReport {
    @Override
    void print() {
        System.out.println("Printing this month's sales totals");
    }
}

public class ExamplePolymorphism {
    static void printReport(Report report) {
        report.print();
    }

    public static void main(String[] args) {
        Report report = new MonthlySalesReport();
        printReport(report);
    }
}
