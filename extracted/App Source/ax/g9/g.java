// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g9.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g9;

public class g {

    private Class a;
    private Class b;
    private Class c;

    public g() {
        new Object();
        return;
    }

    public g(Class p0, Class p1) {
        new Object();
        new Object().a(p0, p1);
        return;
    }

    public g(Class p0, Class p1, Class p2) {
        new Object();
        new Object().b(p0, p1, p2);
        return;
    }

    public void a(Class p0, Class p1) {
        this.b(p0, p1, 0);
        return;
    }

    public void b(Class p0, Class p1, Class p2) {
        this.a = p0;
        this.b = p1;
        this.c = p2;
        return;
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 49]
        }
        Class var8 = this.getClass();
        Class var9 = p0.getClass();
        if (var8 == var9) {
            // jump to target [offset 3]
        }
        boolean var13 = this.a.equals(p0.a);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var18 = this.b.equals(p0.b);
        if (var18 != null && var18 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var23 = i.c(this.c, p0.c);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.a.hashCode();
        int var2 = this.b.hashCode();
        if (this.c == null || this.c == 0) {
            // jump to target [offset 7]
        }
        int var6 = this.c.hashCode();
        return var2;
    }

    public String toString() {
        new StringBuilder("MultiClassKey{first=");
        StringBuilder var2 = new StringBuilder("MultiClassKey{first=").append(this.a);
        StringBuilder var3 = new StringBuilder("MultiClassKey{first=").append(", second=");
        StringBuilder var4 = new StringBuilder("MultiClassKey{first=").append(this.b);
        StringBuilder var5 = new StringBuilder("MultiClassKey{first=").append(125);
        String var6 = new StringBuilder("MultiClassKey{first=").toString();
        return var6;
    }
}
