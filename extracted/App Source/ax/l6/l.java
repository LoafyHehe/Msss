// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;

public class l {

    private Context a;
    private Fragment b;
    private long c;
    private int d;
    private long e;

    public l(Fragment p0) {
        new Object();
        Context var2 = p0.a();
        new Object().a = var2;
        new Object().b = p0;
        return;
    }

    public static boolean a(Context p0) {
        Intent var1 = m.a(p0);
        boolean var2 = v.L(p0, var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 15]
        }
        boolean var6 = m.A(p0);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 7]
        }
        boolean var10 = t.g();
        return var10;
        return 1;
        boolean var13 = m.A(1);
        return 0;
    }

    private void d(Context p0, Fragment p1, int p2, String[] p3, int[] p4, l$a p5) {
        boolean var1 = m.g(p4);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 16]
        }
        l.A(p0, 1);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 5]
        }
        p5.b();
        this.f("storage_permission");
        return;
        int var12 = l.g("storage_permission");
        boolean var13 = m.k(p1);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 11]
        }
        l.A("storage_permission", 2);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 58]
        }
        p5.c();
        return;
        if (var12 != 2) {
            // jump to target [offset 12]
        }
        l.A("storage_permission", 3);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 46]
        }
        p5.a(0);
        return;
        if (var12 != 3) {
            // jump to target [offset 8]
        }
        if (p5 == null || p5 == 0) {
            // jump to target [offset 37]
        }
        p5.a(1);
        return;
        long var40 = System.currentTimeMillis();
        if (var12 >= 0) {
            // jump to target [offset 15]
        }
        this.d = this.d;
        if (this.d < 2) {
            // jump to target [offset 8]
        }
        if (p5 == null || p5 == 0) {
            // jump to target [offset 11]
        }
        p5.a(1);
        return;
        if (p5 == null || p5 == 0) {
            // jump to target [offset 5]
        }
        p5.c();
        return;
    }

    private void e(Context p0, Fragment p1, int p2, String[] p3, int[] p4, l$a p5) {
        boolean var1 = m.g(p4);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        l.E(p0, 1);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 74]
        }
        p5.b();
        return;
        int var11 = l.n(p0);
        long var12 = System.currentTimeMillis();
        if (r4 >= 0) {
            // jump to target [offset 11]
        }
        l.E(p0, 3);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 47]
        }
        p5.a(1);
        return;
        boolean var22 = m.l(p1);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 11]
        }
        l.E(p0, 2);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 31]
        }
        p5.c();
        return;
        if (var11 != 2) {
            // jump to target [offset 12]
        }
        l.E(p0, 3);
        if (p5 == null || p5 == 0) {
            // jump to target [offset 20]
        }
        p5.a(0);
        return;
        if (var11 != 3) {
            // jump to target [offset 8]
        }
        if (p5 == null || p5 == 0) {
            // jump to target [offset 11]
        }
        p5.a(1);
        return;
        if (p5 == null || p5 == 0) {
            // jump to target [offset 5]
        }
        p5.c();
        return;
    }

    private void f(String p0) {
        a var1 = a.i();
        a$d var2 = var1.p("storage_permission_granted");
        a$d var3 = var2.b("from", p0);
        var3.c();
        return;
    }

    public void b(Context p0, int p1, int p2, Intent p3, l$a p4, l$a p5) {
        if (p1 != 14013) {
            // jump to target [offset 27]
        }
        boolean var4 = m.h(this.a);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 15]
        }
        l.A(p0, 1);
        p4.b();
        this.f("app_details");
        return;
        p4.c();
        return;
        if (1 != 14012) {
            // jump to target [offset 20]
        }
        boolean var17 = m.c();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 11]
        }
        p5.b();
        this.f("all_files_access");
        return;
        p5.c();
        return;
    }

    public void c(int p0, String[] p1, int[] p2, l$a p3, l$a p4) {
        if (p0 != 14011) {
            // jump to target [offset 15]
        }
        this.d(this.a, this.b, p0, p1, p2, p3);
        return;
        if (p0 != 14030) {
            // jump to target [offset 20]
        }
        boolean var9 = t.d0();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 14]
        }
        this.e(this.a, this.b, p0, p1, p2, p4);
        return;
    }

    public void g() {
        boolean var1 = l.a(this.a);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        Intent var5 = m.a(this.a);
        String var6 = this.a.getPackageName();
        Intent var7 = w.d(var6);
        w.u0(this.b, var7, 14012);
        return;
        b var10 = l.d("all files access security error");
        new StringBuilder("intent:");
        StringBuilder var12 = new StringBuilder("intent:").append(var7);
        String var13 = new StringBuilder("intent:").toString();
        b var14 = var10.g(var13);
        var14.h();
        n var16 = this.b.h0();
        Toast var17 = Toast.makeText(var16, 2131951934, 1);
        var17.show();
        b var19 = l.d("no all files access activity");
        new StringBuilder(var17);
        StringBuilder var21 = new StringBuilder(var17).append(var7);
        String var22 = new StringBuilder(var17).toString();
        b var23 = var19.g(var22);
        var23.h();
        n var25 = this.b.h0();
        Toast var26 = Toast.makeText(var25, 2131951934, 1);
        var26.show();
        return;
    }

    public void h() {
        m.m(this.b, 14013);
        return;
    }

    public void i() {
        long var1 = System.currentTimeMillis();
        this.c = var1;
        m.p(this.b, 14011);
        return;
    }

    public void j() {
        long var1 = System.currentTimeMillis();
        this.e = var1;
        m.q(this.b, 14030);
        return;
    }
}
