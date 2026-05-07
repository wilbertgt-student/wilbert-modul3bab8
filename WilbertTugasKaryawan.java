interface Payable {
    public double getPayableAmount();
}

class Invoice implements Payable{
    private String productName;
    private int quantity;
    private int pricePerItem;

    public Invoice(String productName, int quantity, int pricePerItem) {
        this.productName = productName;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    @Override
    public double getPayableAmount() {
        return quantity * pricePerItem;
    }

    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public int getPricePerItem() { return pricePerItem; }
}

class Employee implements Payable {
    private int registrationNumber;
    private String name;
    private int salaryPerMonth;
    private Invoice[] invoices;

    public Employee(int registrationNumber, String name, int salaryPerMonth, Invoice[] invoices) {
        this.registrationNumber = registrationNumber;
        this.name = name;
        this.salaryPerMonth = salaryPerMonth;
        this.invoices = invoices;
    }

    public double getTotalInvoice() {
        double total = 0;
        for (Invoice inv : invoices) {
            total += inv.getPayableAmount();
        }
        return total;
    }

    @Override
    public double getPayableAmount() {
        return salaryPerMonth - getTotalInvoice();
    }

    public int getRegistrationNumber() {return registrationNumber; }
    public String getName() { return name; }
    public int getSalaryPerMonth() { return salaryPerMonth; }
    public Invoice[] getInvoices() {return invoices; }
}

public class WilbertTugasKaryawan {
    public static void main(String[] args) {
        Invoice[] belanjaanKesatu = {
                new Invoice("Beras 5kg", 2, 65000),
                new Invoice("Minyak Goreng", 3, 20000),
                new Invoice("Sabun Mandi", 5, 8000)
        };

        Invoice[] belanjaanKedua = {
                new Invoice("Susu UHT", 4, 15000),
                new Invoice("Deterjen", 2, 25000)
        };

        Employee[] karyawan = {
                new Employee(1001, "Wilbert", 5000000, belanjaanKesatu),
                new Employee(1002, "Tandiboyong", 4500000, belanjaanKedua)
        };

        System.out.println("===  SISTEM KOPERASI KARYAWAN - NV. Meneer  ===");

        for (Employee emp : karyawan) {
            System.out.println("\n=========================================================================\n");
            System.out.println("No. Registrasi  : " + emp.getRegistrationNumber());
            System.out.println("Nama Karyawan   : " + emp.getName());
            System.out.printf("Gaji Pokok      : Rp %,.0f%n", (double) emp.getSalaryPerMonth());

            System.out.println("\n  --- Detail Belanjaan di Koperasi ---");

            for (Payable item : emp.getInvoices()) {
                Invoice inv = (Invoice) item;
                System.out.printf("  %-15s | %2dx Rp %,7d = Rp %,.0f%n",
                        inv.getProductName(),
                        inv.getQuantity(),
                        inv.getPricePerItem(),
                        item.getPayableAmount());
            }

            System.out.printf("\nTotal Belanjaan : Rp %,.0f%n", emp.getTotalInvoice());

            Payable payableEmp = emp;
            System.out.printf("Gaji Diterima : Rp %,.0f%n", payableEmp.getPayableAmount());
        }
    }
}