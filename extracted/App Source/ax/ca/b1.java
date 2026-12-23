// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.b1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class b1 {

    protected final boolean a;

    public b1() {
        this(false);
        return;
    }

    public b1(boolean p0) {
        super();
        this.a = p0;
        return;
    }

    public String a() {
        String var1 = b1$a.b.j(this, true);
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
            if (this.a == p0.a) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.a);
        new Object[1][0] = var1;
        int var2 = Arrays.hashCode(new Object[1]);
        return var2;
    }

    public String toString() {
        String var1 = b1$a.b.j(this, false);
        return var1;
    }
}
