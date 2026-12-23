// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.aa.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.aa;

public class d {

    protected final String a;
    protected final String b;

    public d(String p0, String p1) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 15]
        }
        new Object().a = p0;
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        new Object().b = p1;
        return;
        g.l("Required value for 'value' is null");
        throw 0;
        g.l("Required value for 'name' is null");
        throw 0;
    }

    public String a() {
        String var1 = d$a.b.j(this, 1);
        return var1;
    }

    public boolean equals(Object p0) {
        if (p0 != this) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Class var9 = p0.getClass();
        Class var10 = this.getClass();
        boolean var11 = var9.equals(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 31]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 15]
        }
        if (this.b == p0.b) {
            // jump to target [offset 10]
        }
        boolean var25 = this.b.equals(p0.b);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public int hashCode() {
        array[idx] = this.a;
        array[idx] = this.b;
        int var3 = Arrays.hashCode(new Object[2]);
        return var3;
    }

    public String toString() {
        String var1 = d$a.b.j(this, 0);
        return var1;
    }
}
