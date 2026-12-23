// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.u0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

class u0 extends x0 {

    protected final boolean c;
    protected final boolean d;
    protected final boolean e;

    public u0(String p0, String p1) {
        new u0(p0, p1, 0, 0, 0);
        return;
    }

    public u0(String p0, String p1, boolean p2, boolean p3, boolean p4) {
        new x0(p0, p1);
        new x0(p0, p1).c = p2;
        new x0(p0, p1).d = p3;
        new x0(p0, p1).e = p4;
        return;
    }

    public String a() {
        String var1 = u0$a.b.j(this, 1);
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
            // jump to target [offset 47]
        }
        if (this.a == p0.a) {
            // jump to target [offset 8]
        }
        boolean var18 = this.a.equals(p0.a);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 33]
        }
        if (this.b == p0.b) {
            // jump to target [offset 8]
        }
        boolean var25 = this.b.equals(p0.b);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 21]
        }
        if (this.c != p0.c) {
            // jump to target [offset 15]
        }
        if (this.d != p0.d) {
            // jump to target [offset 9]
        }
        if (this.e != p0.e) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        Boolean var1 = Boolean.valueOf(this.c);
        Boolean var2 = Boolean.valueOf(this.d);
        Boolean var3 = Boolean.valueOf(this.e);
        array[idx] = var1;
        array[idx] = var2;
        array[idx] = var3;
        int var7 = Arrays.hashCode(new Object[3]);
        int var8 = super.hashCode();
        return var8;
    }

    public String toString() {
        String var1 = u0$a.b.j(this, 0);
        return var1;
    }
}
