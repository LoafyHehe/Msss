// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.r$n$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.view.MenuItem;
import android.view.View;
import ax.c7.c;

class r$n$a extends c {

    final g Y;
    final r$n Z;

    public r$n$a(r$n p0, g p1) {
        this.Y = p1;
        this.Z = p0;
        new c();
        return;
    }

    public static boolean b(r$n$a p0, g p1, MenuItem p2) {
        boolean var1 = p0.e(p1, p2);
        return var1;
    }

    public static boolean c(r$n$a p0, g p1, MenuItem p2) {
        boolean var1 = p0.d(p1, p2);
        return var1;
    }

    private boolean d(g p0, MenuItem p1) {
        r$o var1 = r$n.b(this.Z);
        var1.b(p0.a);
        return 1;
    }

    private boolean e(g p0, MenuItem p1) {
        r$o var1 = r$n.b(this.Z);
        var1.a(p0.a);
        return 1;
    }

    public void a(View p0) {
        Context var1 = this.Z.getContext();
        new o0(var1, p0);
        boolean var3 = this.Y.b();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 19]
        }
        MenuItem var7 = new o0(var1, p0).b.add(2131952304);
        new s(this, this.Y);
        MenuItem var9 = var7.setOnMenuItemClickListener(new s(this, this.Y));
        MenuItem var10 = new o0(var1, p0).b.add(2131952303);
        new t(this, this.Y);
        MenuItem var12 = var10.setOnMenuItemClickListener(new t(this, this.Y));
        boolean var13 = new o0(var1, p0).d.b();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        return;
        if (new o0(var1, p0).d.e == null || new o0(var1, p0).d.e == 0) {
            // jump to target [offset 7]
        }
        new o0(var1, p0).d.d(0, 0, 0, 0);
        return;
        d.u("MenuPopupHelper cannot be used without an anchor");
        return;
    }
}
