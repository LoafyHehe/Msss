// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ca.m0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ca;

public final class m0 {

    public static final m0 c;
    public static final m0 d;
    public static final m0 e;
    public static final m0 f;
    public static final m0 g;
    public static final m0 h;
    public static final m0 i;
    private m0$c a;
    private String b;

    static {
        m0 var1 = new m0();
        m0 var2 = var1.g(m0$c.X);
        m0.c = var2;
        m0 var3 = new m0();
        m0 var4 = var3.g(m0$c.Y);
        m0.d = var4;
        m0 var5 = new m0();
        m0 var6 = var5.g(m0$c.Z);
        m0.e = var6;
        m0 var7 = new m0();
        m0 var8 = var7.g(m0$c.n0);
        m0.f = var8;
        m0 var9 = new m0();
        m0 var10 = var9.g(m0$c.o0);
        m0.g = var10;
        m0 var11 = new m0();
        m0 var12 = var11.g(m0$c.p0);
        m0.h = var12;
        m0 var13 = new m0();
        m0 var14 = var13.g(m0$c.q0);
        m0.i = var14;
        return;
    }

    private m0() {
        super();
        return;
    }

    public static String a(m0 p0) {
        return p0.b;
    }

    public static m0 d() {
        m0 var1 = m0.e(null);
        return var1;
    }

    public static m0 e(String p0) {
        m0 var1 = new m0();
        m0 var2 = var1.h(m0$c.q, p0);
        return var2;
    }

    private m0 g(m0$c p0) {
        m0 var1 = new m0();
        var1.a = p0;
        return var1;
    }

    private m0 h(m0$c p0, String p1) {
        m0 var1 = new m0();
        var1.a = p0;
        var1.b = p1;
        return var1;
    }

    public boolean b() {
        if (this.a == m0$c.X) {
            return true;
        }
        return false;
    }

    public boolean c() {
        if (this.a == m0$c.n0) {
            return true;
        }
        return false;
    }

    public boolean equals(Object p0) {
        if (p0 == this) {
            return true;
        }
        if (p0 == null) {
            return false;
        }
        if ((p0 instanceof m0)) {
            if (this.a != p0.a) {
                return false;
            }
            int var1 = this.a.ordinal();
            switch (m0$a.a[var1]) { /* cases omitted */ }
            return false;
            return true;
            if (this.b != p0.b) {
                if (this.b != null) {
                    boolean var2 = this.b.equals(p0.b);
                    if (var2) {
                    } else {
                        return false;
                    }
                }
            }
            return true;
        }
        return false;
    }

    public m0$c f() {
        return this.a;
    }

    public int hashCode() {
        new Object[2][0] = this.a;
        new Object[2][1] = this.b;
        int var1 = Arrays.hashCode(new Object[2]);
        return var1;
    }

    public String toString() {
        String var1 = m0$b.b.j(this, false);
        return var1;
    }
}
