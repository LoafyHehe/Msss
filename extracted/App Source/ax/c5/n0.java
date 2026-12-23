// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.n0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.graphics.Point;
import androidx.recyclerview.widget.RecyclerView;

final class n0 extends a {

    private final float a;
    private final n0$c b;
    private final Runnable c;
    private Point d;
    private Point e;
    private boolean f;

    public n0(n0$c p0) {
        new n0(p0, 1040187392);
        return;
    }

    public n0(n0$c p0, float p1) {
        new a();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        new a().b = p0;
        new a().a = p1;
        new n0$a(new a());
        new a().c = new n0$a(new a());
        return;
    }

    private boolean c(Point p0) {
        int var1 = this.b.a();
        int var2 = Math.abs(this.d.y);
        if (var2 < var1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public static n0$c e(RecyclerView p0) {
        new n0$b(p0);
        return new n0$b(p0);
    }

    private float g(float p0) {
        double var1 = Math.pow(r0, r1, 4621819117588971520L, r3);
        return p0;
    }

    public void a() {
        this.b.b(this.c);
        this.d = 0;
        this.e = 0;
        this.f = 0;
        return;
    }

    public void b(Point p0) {
        this.e = p0;
        if (this.d != null && this.d != 0) {
            // jump to target [offset 4]
        }
        this.d = p0;
        this.b.c(this.c);
        return;
    }

    public int d(int p0) {
        int var1 = this.b.a();
        float var2 = Math.signum(this.a);
        int var3 = Math.abs(p0);
        float var4 = Math.min(1065353216, var3);
        float var5 = this.g(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return var5;
        return var2;
    }

    public void f() {
        int var1 = this.b.a();
        if (this.e.y > var1) {
            // jump to target [offset 4]
        }
        int var5 = this.b.a();
        if (this.e.y < var5) {
            // jump to target [offset 15]
        }
        int var9 = this.b.a();
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        if (this.f != null && this.f != 0) {
            // jump to target [offset 11]
        }
        boolean var16 = this.c(this.e);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.f = 1;
        if (0 <= var1) {
            // jump to target [offset 3]
        }
        int var25 = this.d(0);
        this.b.d(var25);
        this.b.b(this.c);
        this.b.c(this.c);
        return;
    }
}
