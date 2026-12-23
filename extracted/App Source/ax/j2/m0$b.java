// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.m0$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import android.os.Bundle;

public final class m0$b {

    public static final m0$b d;
    private static final String e;
    private static final String f;
    private static final String g;
    public final int a;
    public final boolean b;
    public final boolean c;

    static {
        new m0$b$a();
        m0$b var2 = new m0$b$a().d();
        m0$b.d = var2;
        String var4 = l0.G0(1);
        m0$b.e = var4;
        String var6 = l0.G0(2);
        m0$b.f = var6;
        String var8 = l0.G0(3);
        m0$b.g = var8;
        return;
    }

    private m0$b(m0$b$a p0) {
        new Object();
        int var2 = m0$b$a.a(p0);
        new Object().a = var2;
        boolean var4 = m0$b$a.b(p0);
        new Object().b = var4;
        boolean var6 = m0$b$a.c(p0);
        new Object().c = var6;
        return;
    }

    public m0$b(m0$b$a p0, m0$a p1) {
        new m0$b(p0);
        return;
    }

    public static m0$b a(Bundle p0) {
        new m0$b$a();
        int var2 = p0.getInt(m0$b.e, m0$b.d.a);
        m0$b$a var3 = new m0$b$a().e(var2);
        boolean var4 = p0.getBoolean(m0$b.f, m0$b.d.b);
        m0$b$a var5 = var3.f(var4);
        boolean var6 = p0.getBoolean(m0$b.g, m0$b.d.c);
        m0$b$a var7 = var5.g(var6);
        m0$b var8 = var7.d();
        return var8;
    }

    public Bundle b() {
        new Bundle();
        new Bundle().putInt(m0$b.e, this.a);
        new Bundle().putBoolean(m0$b.f, this.b);
        new Bundle().putBoolean(m0$b.g, this.c);
        return new Bundle();
    }

    public boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 32]
        }
        Class var8 = p0.getClass();
        if (m0$b.class == var8) {
            // jump to target [offset 3]
        }
        if (this.a != p0.a) {
            // jump to target [offset 15]
        }
        if (this.b != p0.b) {
            // jump to target [offset 9]
        }
        if (this.c != p0.c) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        return this.a;
    }
}
