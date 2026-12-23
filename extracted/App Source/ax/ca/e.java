// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class e extends u {

    protected final x a;

    public e(x p0) {
        super();
        if (p0 != null) {
            this.a = p0;
            return;
        }
        g.l("Required value for 'metadata' is null");
        throw 0;
    }

    public x a() {
        return this.a;
    }

    public String b() {
        String var1 = e$a.b.j(this, true);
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
            if (this.a != p0.a) {
                boolean var4 = this.a.equals(p0.a);
                if (var4) {
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        new Object[1][0] = this.a;
        int var1 = Arrays.hashCode(new Object[1]);
        int var2 = super.hashCode();
        return ((var2 * var2) + var1);
    }

    public String toString() {
        String var1 = e$a.b.j(this, false);
        return var1;
    }
}
