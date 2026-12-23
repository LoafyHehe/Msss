// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e2.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e2;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import ax.u0.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class b extends a {

    private final c$a o;
    private Uri p;
    private String[] q;
    private String r;
    private String[] s;
    private String t;
    private Cursor u;
    private c v;

    public b(Context p0) {
        new a(p0);
        new c$a(new a(p0));
        new a(p0).o = new c$a(new a(p0));
        return;
    }

    public void C() {
        super.C();
        if (this.v == null || this.v == 0) {
            // jump to target [offset 8]
        }
        this.v.a();
        return;
        throw this.v;
    }

    public void J(Object p0) {
        this.N(p0);
        return;
    }

    public void L(Cursor p0) {
        boolean var1 = this.m();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 32]
        }
        p0.close();
        return;
        this.u = p0;
        boolean var11 = this.n();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        super.h(p0);
        if (this.u == null || this.u == 0) {
            // jump to target [offset 13]
        }
        if (this.u == p0) {
            // jump to target [offset 11]
        }
        boolean var22 = this.u.isClosed();
        if (var22 != null && var22 != 0) {
            // jump to target [offset 5]
        }
        this.u.close();
        return;
    }

    public Cursor M() {
        boolean var1 = this.H();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 71]
        }
        new c();
        this.v = new c();
        Context var7 = this.j();
        ContentResolver var8 = var7.getContentResolver();
        Cursor var9 = a.a(var8, this.p, this.q, this.r, this.s, this.t, this.v);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 18]
        }
        int var13 = var9.getCount();
        var9.registerContentObserver(this.o);
        var9.close();
        throw this.o;
        this.v = 0;
        return var9;
        throw this.o;
        this.v = 0;
        throw this.o;
        throw this.o;
        new k();
        throw new k();
        throw new k();
    }

    public void N(Cursor p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = p0.isClosed();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 5]
        }
        p0.close();
        return;
    }

    public void O(String[] p0) {
        this.q = p0;
        return;
    }

    public void P(Uri p0) {
        this.p = p0;
        return;
    }

    public void h(Object p0) {
        this.L(p0);
        return;
    }

    @Deprecated
    public void i(String p0, FileDescriptor p1, PrintWriter p2, String[] p3) {
        super.i(p0, p1, p2, p3);
        p2.print(p0);
        p2.print("mUri=");
        p2.println(this.p);
        p2.print(p0);
        p2.print("mProjection=");
        String var7 = Arrays.toString(this.q);
        p2.println(var7);
        p2.print(p0);
        p2.print("mSelection=");
        p2.println(this.r);
        p2.print(p0);
        p2.print("mSelectionArgs=");
        String var14 = Arrays.toString(this.s);
        p2.println(var14);
        p2.print(p0);
        p2.print("mSortOrder=");
        p2.println(this.t);
        p2.print(p0);
        p2.print("mCursor=");
        p2.println(this.u);
        return;
    }

    public void s() {
        super.s();
        this.u();
        if (this.u == null || this.u == 0) {
            // jump to target [offset 13]
        }
        boolean var6 = this.u.isClosed();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 7]
        }
        this.u.close();
        this.u = 0;
        return;
    }

    public void t() {
        if (this.u == null || this.u == 0) {
            // jump to target [offset 5]
        }
        this.L(this.u);
        boolean var5 = this.A();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 8]
        }
        if (this.u != null && this.u != 0) {
            // jump to target [offset 3]
        }
        return;
        this.a();
        return;
    }

    public void u() {
        boolean var1 = this.d();
        return;
    }
}
