// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.d0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class d0 {

    protected final double a;
    protected final double b;

    public d0(double p0, double p1) {
        super();
        this.a = p0;
        this.b = p1;
        return;
    }

    public String a() {
        String var1 = d0$a.b.j(this, true);
        return var1;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        Class var1 = p0.getClass();
        Class var2 = this.getClass();
        boolean var3 = var1.equals(var2);
        if (var3) {
            if (Double.compare(this.a, p0.a) == 0) {
                if (Double.compare(this.b, p0.b) == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Double var1 = Double.valueOf(this.a);
        Double var2 = Double.valueOf(this.b);
        new Object[2][0] = var1;
        new Object[2][1] = var2;
        int var3 = Arrays.hashCode(new Object[2]);
        return var3;
    }

    public String toString() {
        String var1 = d0$a.b.j(this, false);
        return var1;
    }
}
