// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.o2 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public class o2 {

    protected final r2 a;
    protected final String b;

    public o2(r2 p0, String p1) {
        super();
        if (p0 != null) {
            this.a = p0;
            if (p1 != null) {
                this.b = p1;
                return;
            }
            g.l("Required value for 'uploadSessionId' is null");
            throw 0;
        }
        g.l("Required value for 'reason' is null");
        throw 0;
    }

    public r2 a() {
        return this.a;
    }

    public String b() {
        String var1 = o2$a.b.j(this, true);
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
            if (this.b != p0.b) {
                boolean var5 = this.b.equals(p0.b);
                if (var5) {
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        new Object[2][0] = this.a;
        new Object[2][1] = this.b;
        int var1 = Arrays.hashCode(new Object[2]);
        return var1;
    }

    public String toString() {
        String var1 = o2$a.b.j(this, false);
        return var1;
    }
}
