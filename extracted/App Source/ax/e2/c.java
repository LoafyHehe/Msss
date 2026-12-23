// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e2.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e2;

import android.content.Context;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class c {

    private int a;
    private c$b b;
    private Context c;
    private boolean d;
    private boolean e;
    private boolean f;
    private boolean g;
    private boolean h;

    public c(Context p0) {
        new Object();
        new Object().d = 0;
        new Object().e = 0;
        new Object().f = 1;
        new Object().g = 0;
        new Object().h = 0;
        Context var7 = p0.getApplicationContext();
        new Object().c = var7;
        return;
    }

    public boolean A() {
        this.g = 0;
        this.h = this.h;
        return this.g;
    }

    public void B(c$b p0) {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 14]
        }
        if (this.b != p0) {
            // jump to target [offset 6]
        }
        this.b = 0;
        return;
        g.l("Attempting to unregister the wrong listener");
        return;
        d.u("No listener register");
        return;
    }

    public void a() {
        this.r();
        return;
    }

    public void c() {
        this.e = 1;
        this.o();
        return;
    }

    public boolean d() {
        boolean var1 = this.p();
        return var1;
    }

    public void e() {
        this.h = 0;
        return;
    }

    public String f(Object p0) {
        new StringBuilder(64);
        if (p0 != null && p0 != 0) {
            // jump to target [offset 8]
        }
        StringBuilder var5 = new StringBuilder(64).append("null");
        Class var6 = "null".getClass();
        String var7 = var6.getSimpleName();
        StringBuilder var8 = new StringBuilder(64).append(var7);
        StringBuilder var9 = new StringBuilder(64).append("{");
        int var10 = System.identityHashCode(var6);
        String var11 = Integer.toHexString(var10);
        StringBuilder var12 = new StringBuilder(64).append(var11);
        StringBuilder var13 = new StringBuilder(64).append("}");
        String var14 = new StringBuilder(64).toString();
        return var14;
    }

    public void g() {
        return;
    }

    public void h(Object p0) {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 24]
        }
        Class var4 = this.b.getClass();
        Looper var5 = Looper.myLooper();
        Looper var6 = Looper.getMainLooper();
        if (var5 != var6) {
            // jump to target [offset 6]
        }
        this.b.i(p0);
        return;
        this.b.j(p0);
        return;
    }

    @Deprecated
    public void i(String p0, FileDescriptor p1, PrintWriter p2, String[] p3) {
        p2.print(p0);
        p2.print("mId=");
        p2.print(this.a);
        p2.print(" mListener=");
        p2.println(this.b);
        if (this.d != null && this.d != 0) {
            // jump to target [offset 10]
        }
        if (this.g != null && this.g != 0) {
            // jump to target [offset 6]
        }
        if (this.h == null || this.h == 0) {
            // jump to target [offset 35]
        }
        p2.print(p0);
        p2.print("mStarted=");
        p2.print(this.d);
        p2.print(" mContentChanged=");
        p2.print(this.g);
        p2.print(" mProcessingChange=");
        p2.println(this.h);
        if (this.e != null && this.e != 0) {
            // jump to target [offset 8]
        }
        if (this.f == null || this.f == 0) {
            // jump to target [offset 3]
        }
        return;
        p2.print(p0);
        p2.print("mAbandoned=");
        p2.print(this.e);
        p2.print(" mReset=");
        p2.println(this.f);
        return;
    }

    public Context j() {
        return this.c;
    }

    public int k() {
        return this.a;
    }

    public boolean l() {
        return this.e;
    }

    public boolean m() {
        return this.f;
    }

    public boolean n() {
        return this.d;
    }

    public void o() {
        return;
    }

    public boolean p() {
        throw 0;
    }

    public void q() {
        if (this.d == null || this.d == 0) {
            // jump to target [offset 6]
        }
        this.a();
        return;
        this.g = 1;
        return;
    }

    public void r() {
        return;
    }

    public void s() {
        return;
    }

    public void t() {
        throw 0;
    }

    public String toString() {
        new StringBuilder(64);
        Class var2 = this.getClass();
        String var3 = var2.getSimpleName();
        StringBuilder var4 = new StringBuilder(64).append(var3);
        StringBuilder var5 = new StringBuilder(64).append("{");
        int var6 = System.identityHashCode(var2);
        String var7 = Integer.toHexString(var6);
        StringBuilder var8 = new StringBuilder(64).append(var7);
        StringBuilder var9 = new StringBuilder(64).append(" id=");
        String var10 = y5.l(new StringBuilder(64), this.a, "}");
        return var10;
    }

    public void u() {
        return;
    }

    public void v(int p0, c$b p1) {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 7]
        }
        this.b = p1;
        this.a = p0;
        return;
        d.u("There is already a listener registered");
        return;
    }

    public void w() {
        this.s();
        this.f = 1;
        this.d = 0;
        this.e = 0;
        this.g = 0;
        this.h = 0;
        return;
    }

    public void x() {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 5]
        }
        this.q();
        return;
    }

    public final void y() {
        this.d = 1;
        this.f = 0;
        this.e = 0;
        this.t();
        return;
    }

    public void z() {
        this.d = 0;
        this.u();
        return;
    }
}
