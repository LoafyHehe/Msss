// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j7.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j7;

import android.content.Context;
import ax.c7.h;
import ax.q7.c;
import ax.x6.o0;

public class a implements c {

    Context a;
    o0 b;
    boolean c;
    private h d;

    public a(Context p0, o0 p1, h p2) {
        new Object();
        new Object().a = p0;
        new Object().b = p1;
        new Object().d = p2;
        return;
    }

    public boolean a() {
        this.c = 1;
        return 1;
        throw 1;
    }

    public void b(String p0, String p1, boolean p2) {
        k var1 = z.e(this.b);
        var1.n0();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 8]
        }
        String var6 = this.b.e();
        this.c = 0;
        j var8 = var1.A(var6);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 106]
        }
        i var12 = this.b.d();
        int var13 = this.b.b();
        String var14 = var8.v();
        boolean var15 = e.h(this.a, var12, var13, var14, 0);
        boolean var16 = var8.isDirectory();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 29]
        }
        var1.o(var8, p1, var15, p2, this.d, this);
        boolean var21 = this.isCancelled();
        if (var21 == null || var21 == 0) {
            // jump to target [offset 11]
        }
        this.d.s();
        var1.k0(0);
        return;
        b var28 = c.h();
        b var29 = var28.c("SEARCH NOT DIRECTORY");
        new StringBuilder();
        String var31 = this.b.toString();
        StringBuilder var32 = new StringBuilder().append(var31);
        StringBuilder var33 = new StringBuilder().append(":");
        StringBuilder var34 = new StringBuilder().append(var16);
        String var35 = new StringBuilder().toString();
        b var36 = var29.g(var35);
        var36.h();
        new j();
        throw new j();
        new j();
        throw new j();
        this.d.k();
        var1.k0(0);
        return;
        var1.k0(0);
        throw this.d;
    }

    public boolean isCancelled() {
        return this.c;
        throw this.c;
    }
}
