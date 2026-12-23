// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.g2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class g2 {

    protected final long a;

    public g2(long p0) {
        super();
        this.a = p0;
        return;
    }

    public long a() {
        return this.a;
    }

    public String b() {
        String var1 = g2$a.b.j(this, true);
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
            if (Long.compare(this.a, p0.a) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Long var1 = Long.valueOf(this.a);
        new Object[1][0] = var1;
        int var2 = Arrays.hashCode(new Object[1]);
        return var2;
    }

    public String toString() {
        String var1 = g2$a.b.j(this, false);
        return var1;
    }
}
