// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.g0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

class g0 {

    protected final String a;

    public g0(String p0) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 18]
        }
        int var5 = p0.length();
        if (var5 < 1) {
            // jump to target [offset 5]
        }
        new Object().a = p0;
        return;
        g.l("String 'cursor' is shorter than 1");
        throw 0;
        g.l("Required value for 'cursor' is null");
        throw 0;
    }

    public String a() {
        String var1 = g0$a.b.j(this, 1);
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
            // jump to target [offset 19]
        }
        if (this.a == p0.a) {
            // jump to target [offset 10]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public int hashCode() {
        array[idx] = this.a;
        int var2 = Arrays.hashCode(new Object[1]);
        return var2;
    }

    public String toString() {
        String var1 = g0$a.b.j(this, 0);
        return var1;
    }
}
