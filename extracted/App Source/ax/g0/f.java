// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g0.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g0;

import java.util.ArrayList;

public class f implements d {

    public p a;
    public boolean b;
    public boolean c;
    public final p d;
    public f$a e;
    public int f;
    public int g;
    public int h;
    public g i;
    public boolean j;
    public final ArrayList k;
    public final ArrayList l;

    public f(p p0) {
        new Object();
        new Object().a = 0;
        new Object().b = 0;
        new Object().c = 0;
        new Object().e = f$a.q;
        new Object().h = 1;
        new Object().i = 0;
        new Object().j = 0;
        new ArrayList();
        new Object().k = new ArrayList();
        new ArrayList();
        new Object().l = new ArrayList();
        new Object().d = p0;
        return;
    }

    public final void a(d p0) {
        int var1 = this.l.size();
        if (0 >= var1) {
            // jump to target [offset 15]
        }
        Object var5 = this.l.get(0);
        if (var5.j != null && var5.j != 0) {
            // jump to target [offset -12]
        }
        this.c = 1;
        if (this.a == null || this.a == 0) {
            // jump to target [offset 5]
        }
        this.a.a(this);
        if (this.b == null || this.b == 0) {
            // jump to target [offset 8]
        }
        this.d.a(this);
        return;
        int var19 = this.d.size();
        if (0 >= var19) {
            // jump to target [offset 19]
        }
        Object var23 = this.d.get(0);
        if ((var23 instanceof g) == null || (var23 instanceof g) == 0) {
            // jump to target [offset 3]
        }
        if (var23 == null || var23 == 0) {
            // jump to target [offset 32]
        }
        if (0 != 1) {
            // jump to target [offset 30]
        }
        if (var23.j == null || var23.j == 0) {
            // jump to target [offset 26]
        }
        if (this.i == null || this.i == 0) {
            // jump to target [offset 14]
        }
        if (this.i.j == null || this.i.j == 0) {
            // jump to target [offset 25]
        }
        this.f = this.h;
        this.d(var23.g);
        if (this.a == null || this.a == 0) {
            // jump to target [offset 5]
        }
        this.a.a(this);
        return;
    }

    public final void b(p p0) {
        boolean var1 = this.k.add(p0);
        if (this.j == null || this.j == 0) {
            // jump to target [offset 5]
        }
        p0.a(p0);
        return;
    }

    public final void c() {
        this.l.clear();
        this.k.clear();
        this.j = 0;
        this.g = 0;
        this.c = 0;
        this.b = 0;
        return;
    }

    public void d(int p0) {
        if (this.j == null || this.j == 0) {
            // jump to target [offset 3]
        }
        this.j = 1;
        this.g = p0;
        int var6 = this.k.size();
        if (0 >= var6) {
            // jump to target [offset 14]
        }
        Object var10 = this.k.get(0);
        var10.a(var10);
        return;
    }

    public final String toString() {
        new StringBuilder();
        StringBuilder var2 = new StringBuilder().append(this.d.b.j0);
        StringBuilder var3 = new StringBuilder().append(":");
        StringBuilder var4 = new StringBuilder().append(this.e);
        StringBuilder var5 = new StringBuilder().append("(");
        if (this.j == null || this.j == 0) {
            // jump to target [offset 9]
        }
        Integer var9 = Integer.valueOf(this.g);
        StringBuilder var10 = new StringBuilder().append("unresolved");
        StringBuilder var11 = new StringBuilder().append(") <t=");
        int var12 = this.l.size();
        StringBuilder var13 = new StringBuilder().append(var12);
        StringBuilder var14 = new StringBuilder().append(":d=");
        int var15 = this.k.size();
        StringBuilder var16 = new StringBuilder().append(var15);
        StringBuilder var17 = new StringBuilder().append(">");
        String var18 = new StringBuilder().toString();
        return var18;
    }
}
