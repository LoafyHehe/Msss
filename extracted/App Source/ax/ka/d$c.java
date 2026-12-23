// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ka.d$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ka;

public class d$c {

    private final String a;
    private final g b;

    public d$c(String p0, g p1) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        return;
    }

    public String a() {
        return this.a;
    }

    public g b() {
        return this.b;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Class var9 = this.getClass();
        Class var10 = p0.getClass();
        if (var9 == var10) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var15 = this.a.equals(p0.a);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        boolean var19 = this.b.equals(p0.b);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = l.b(31, 31, this.a);
        int var2 = this.b.hashCode();
        return var2;
    }
}
