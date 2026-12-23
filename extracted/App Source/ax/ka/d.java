// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ka.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ka;

import java.io.Reader;
import java.util.Iterator;
import java.util.List;

public class d extends g implements Iterable {

    private final List Z;
    private final List n0;
    private d$b o0;

    public d() {
        new g();
        new ArrayList();
        new g().Z = new ArrayList();
        new ArrayList();
        new g().n0 = new ArrayList();
        new d$b();
        new g().o0 = new d$b();
        return;
    }

    public static d I(Reader p0) {
        g var1 = g.q(p0);
        d var2 = var1.i();
        return var2;
    }

    public static d J(String p0) {
        g var1 = g.s(p0);
        d var2 = var1.i();
        return var2;
    }

    public d B(String p0, g p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 32]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 24]
        }
        int var7 = this.Z.size();
        this.o0.a(p0, var7);
        boolean var9 = this.Z.add(p0);
        boolean var10 = this.n0.add(p1);
        return this;
        g.i("value is null");
        return this.Z;
        g.i("name is null");
        return this.Z;
    }

    public d D(String p0, String p1) {
        g var1 = g.y(p1);
        d var2 = this.B(p0, var1);
        return this;
    }

    public g E(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 19]
        }
        int var4 = this.F(p0);
        if (var4 == -1) {
            // jump to target [offset 11]
        }
        Object var8 = this.n0.get(var4);
        return var8;
        return this.n0;
        g.i("name is null");
        return this.n0;
    }

    public int F(String p0) {
        int var1 = this.o0.b(p0);
        if (var1 == -1) {
            // jump to target [offset 15]
        }
        Object var5 = this.Z.get(var1);
        boolean var6 = p0.equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return var1;
        int var11 = this.Z.lastIndexOf(p0);
        return var11;
    }

    public List G() {
        List var1 = DesugarCollections.unmodifiableList(this.Z);
        return var1;
    }

    public d K(String p0, long p1) {
        g var1 = g.w(p1, r3);
        d var2 = this.L(p0, var1);
        return this;
    }

    public d L(String p0, g p1) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 45]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 37]
        }
        int var7 = this.F(p0);
        if (var7 == -1) {
            // jump to target [offset 8]
        }
        Object var11 = this.n0.set(var7, p1);
        return this;
        int var13 = this.Z.size();
        this.o0.a(this.n0, var13);
        boolean var15 = this.Z.add(this.n0);
        boolean var16 = this.n0.add(p1);
        return this;
        g.i("value is null");
        return this.Z;
        g.i("name is null");
        return this.Z;
    }

    public d M(String p0, String p1) {
        g var1 = g.y(p1);
        d var2 = this.L(p0, var1);
        return this;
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
        boolean var15 = this.Z.equals(p0.Z);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 13]
        }
        boolean var19 = this.n0.equals(p0.n0);
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int hashCode() {
        int var1 = this.Z.hashCode();
        int var2 = this.n0.hashCode();
        return var2;
    }

    public d i() {
        return this;
    }

    public Iterator iterator() {
        Iterator var1 = this.Z.iterator();
        Iterator var2 = this.n0.iterator();
        new d$a(this, var1, var2);
        return new d$a(this, var1, var2);
    }

    public boolean o() {
        return 1;
    }

    public void z(h p0) {
        p0.j(this);
        return;
    }
}
