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
        this(p0, 1040187392);
        return;
    }

    public n0(n0$c p0, float p1) {
        super();
        if (p0 == null) {
        }
        t0.b(false);
        this.b = p0;
        this.a = p1;
        n0$a var1 = new n0$a(this);
        this.c = var1;
        return;
    }

    private boolean c(Point p0) {
        int var1 = this.b.a();
        int var2 = Math.abs((this.d.y - p0.y));
        if (var2 >= ((int) ((this.a * 1073741824) * (((float) var1) * this.a)))) {
            return true;
        }
        return false;
    }

    public static n0$c e(RecyclerView p0) {
        n0$b var1 = new n0$b(p0);
        return var1;
    }

    private float g(float p0) {
        double var1 = Math.pow(((double) p0), 4621819117588971520L);
        return ((float) var1);
    }

    public void a() {
        this.b.b(this.c);
        this.d = null;
        this.e = null;
        this.f = false;
        return;
    }

    public void b(Point p0) {
        this.e = p0;
        if (this.d == null) {
            this.d = p0;
        }
        this.b.c(this.c);
        return;
    }

    public int d(int p0) {
        int var1 = this.b.a();
        float var2 = Math.signum(((float) p0));
        int var3 = Math.abs(p0);
        float var4 = Math.min(1065353216, (((float) var3) / ((float) ((int) (((float) var1) * this.a)))));
        float var5 = this.g(var4);
        if (((int) (((float) (((int) var2) * 70)) * var5)) != 0) {
            return ((int) (((float) (((int) var2) * 70)) * var5));
        }
        return ((int) var2);
    }

    public void f() {
        int var1 = this.b.a();
        if (this.e.y > ((int) (((float) var1) * this.a))) {
            int var2 = this.b.a();
            if (this.e.y >= (var2 - ((int) (((float) var1) * this.a)))) {
                int var3 = this.b.a();
            }
        }
        if (!(true)) {
            if (this.f) { break; }
            boolean var4 = this.c(this.e);
            if (var4) { break; }
        }
        return;
        this.f = true;
        if (0 <= ((int) (((float) var1) * this.a))) {
        }
        int var5 = this.d(0);
        this.b.d(var5);
        this.b.b(this.c);
        this.b.c(this.c);
        return;
    }
}
