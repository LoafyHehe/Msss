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
        super();
        this.l = p0;
        this.m = p1;
        this.n = p2;
        this.q = p3;
        p2.v(p0, this);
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
        this.o = null;
        this.p = null;
        return;
    }

    public final void i(Object p0) {
        super.i(p0);
        if (this.q != null) {
            this.q.w();
            this.q = null;
        }
        return;
    }

    public final c k(boolean p0) {
        boolean var1 = this.n.d();
        this.n.c();
        if (this.p != null) {
            this.h(this.p);
            if (p0) {
                if (this.p.c) {
                    this.p.b.z(this.p.a);
                }
            }
        }
        this.n.B(this);
        if (this.p != null) {
            if (!this.p.c) { break; }
        }
        if (p0) {
            this.n.w();
            return this.q;
        }
        return this.n;
    }

    public final void l() {
        if (this.o != null) {
            if (this.p != null) {
                super.h(this.p);
                this.d(this.o, this.p);
            }
        }
        return;
    }

    public final String toString() {
        StringBuilder var1 = new StringBuilder(64);
        var1.append("LoaderInfo{");
        int var2 = System.identityHashCode(this);
        String var3 = Integer.toHexString(var2);
        var1.append(var3);
        var1.append(" #");
        var1.append(this.l);
        var1.append(" : ");
        Class var4 = this.n.getClass();
        String var5 = var4.getSimpleName();
        var1.append(var5);
        var1.append("{");
        int var6 = System.identityHashCode(var4);
        String var7 = Integer.toHexString(var6);
        var1.append(var7);
        var1.append("}}");
        String var8 = var1.toString();
        return var8;
    }
}
