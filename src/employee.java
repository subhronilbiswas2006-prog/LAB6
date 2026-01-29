package General;

public class employee {
    protected int empid;
    private String ename;
    protected double basic;

    public employee(int id, String name, double b) {
        empid = id;
        ename = name;
        basic = b;
    }

    public double earnings() {
        double da = 0.80 * basic;
        double hra = 0.15 * basic;
        return basic + da + hra;
    }
}
