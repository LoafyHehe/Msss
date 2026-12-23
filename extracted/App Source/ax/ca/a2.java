// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.a2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class a2 {

    protected final String a;
    protected final long b;

    public a2(String p0, long p1) {
        super();
        if (p0 != null) {
            this.a = p0;
            this.b = p1;
            return;
        }
        g.l("Required value for 'sessionId' is null");
        throw 0;
    }

    public String a() {
        String var1 = a2$a.b.j(this, true);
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
                if (!var4) { break; }
            }
            if (Long.compare(this.b, p0.b) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Long var1 = Long.valueOf(this.b);
        new Object[2][0] = this.a;
        new Object[2][1] = var1;
        int var2 = Arrays.hashCode(new Object[2]);
        return var2;
    }

    public String toString() {
        String var1 = a2$a.b.j(this, false);
        return var1;
    }
}
