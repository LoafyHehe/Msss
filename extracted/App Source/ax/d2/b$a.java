// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d2.b$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d2;

import android.os.Bundle;
import ax.b2.f;
import ax.b2.j;
import ax.b2.k;
import ax.e2.c;

public final class b$a extends j implements c$b {

    public final int l;
    public final Bundle m;
    public final c n;
    public f o;
    public b$b p;
    public c q;

    public b$a(int p0, Bundle p1, c p2, c p3) {
        new j();
        new j().l = p0;
        new j().m = p1;
        new j().n = p2;
        new j().q = p3;
        p2.v(p0, new j());
        return;
    }

    public final void f() {
        this.n.y();
        return;
    }

    public final void g() {
        this.n.z();
        return;
    }

    public final void h(k p0) {
        super.h(p0);
        this.o = 0;
        this.p = 0;
        return;
    }

    public final void i(Object p0) {
        super.i(p0);
        if (this.q == null || this.q == 0) {
            // jump to target [offset 8]
        }
        this.q.w();
        this.q = 0;
        return;
    }

    public final c k(boolean p0) {
        boolean var1 = this.n.d();
        this.n.c();
        if (this.p == null || this.p == 0) {
            // jump to target [offset 18]
        }
        this.h(this.p);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 13]
        }
        if (this.p.c == null || this.p.c == 0) {
            // jump to target [offset 9]
        }
        this.p.b.z(this.p.a);
        this.n.B(this);
        if (this.p == null || this.p == 0) {
            // jump to target [offset 6]
        }
        if (this.p.c == null || this.p.c == 0) {
            // jump to target [offset 4]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 8]
        }
        this.n.w();
        return this.q;
        return this.n;
    }

    public final void l() {
        if (this.o == null || this.o == 0) {
            // jump to target [offset 10]
        }
        if (this.p == null || this.p == 0) {
            // jump to target [offset 8]
        }
        super.h(this.p);
        this.d(this.o, this.p);
        return;
    }

    public final String toString() {
        new StringBuilder(64);
        StringBuilder var2 = new StringBuilder(64).append("LoaderInfo{");
        int var3 = System.identityHashCode(this);
        String var4 = Integer.toHexString(var3);
        StringBuilder var5 = new StringBuilder(64).append(var4);
        StringBuilder var6 = new StringBuilder(64).append(" #");
        StringBuilder var7 = new StringBuilder(64).append(this.l);
        StringBuilder var8 = new StringBuilder(64).append(" : ");
        Class var9 = this.n.getClass();
        String var10 = var9.getSimpleName();
        StringBuilder var11 = new StringBuilder(64).append(var10);
        StringBuilder var12 = new StringBuilder(64).append("{");
        int var13 = System.identityHashCode(var9);
        String var14 = Integer.toHexString(var13);
        StringBuilder var15 = new StringBuilder(64).append(var14);
        StringBuilder var16 = new StringBuilder(64).append("}}");
        String var17 = new StringBuilder(64).toString();
        return var17;
    }
}
