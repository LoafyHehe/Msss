// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;

final class d extends n$b {

    private static final Rect e;
    private final RecyclerView a;
    private final Drawable b;
    private final p c;
    private final i0$c d;

    static {
        Rect var1 = new Rect(0, 0, 0, 0);
        d.e = var1;
        return;
    }

    public d(RecyclerView p0, int p1, p p2, i0$c p3) {
        super();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        this.a = p0;
        Context var7 = p0.getContext();
        Drawable var8 = b$a.b(var7, p1);
        this.b = var8;
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 3]
        }
        t0.b(1);
        this.c = p2;
        this.d = p3;
        d$a var24 = new d$a(this);
        p0.i(var24);
        return;
    }

    public void a(RecyclerView$t p0) {
        this.a.j(p0);
        return;
    }

    public n b() {
        n var1 = new n(this, this.c, this.d);
        return var1;
    }

    public void c() {
        this.b.setBounds(d.e);
        this.a.invalidate();
        return;
    }

    public void d(Rect p0) {
        this.b.setBounds(p0);
        this.a.invalidate();
        return;
    }

    public Point e(Point p0) {
        int var1 = this.a.computeHorizontalScrollOffset();
        int var2 = this.a.computeVerticalScrollOffset();
        Point var3 = new Point(var1, var2);
        return var3;
    }

    public Rect f(int p0) {
        View var1 = this.a.getChildAt(p0);
        Rect var2 = new Rect();
        var1.getHitRect(var2);
        int var4 = this.a.computeHorizontalScrollOffset();
        var2.left = var4;
        int var6 = this.a.computeHorizontalScrollOffset();
        var2.right = var6;
        int var8 = this.a.computeVerticalScrollOffset();
        var2.top = var8;
        int var10 = this.a.computeVerticalScrollOffset();
        var2.bottom = var10;
        return var2;
    }

    public int g(int p0) {
        View var1 = this.a.getChildAt(p0);
        RecyclerView$e0 var2 = RecyclerView.O(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 7]
        }
        int var6 = var2.j();
        return var6;
        return -1;
    }

    public int h() {
        RecyclerView$o var1 = this.a.getLayoutManager();
        if ((var1 instanceof GridLayoutManager) == null || (var1 instanceof GridLayoutManager) == 0) {
            // jump to target [offset 7]
        }
        return var1.F;
        return 1;
    }

    public int i() {
        int var1 = this.a.getChildCount();
        return var1;
    }

    public boolean j(int p0) {
        RecyclerView$e0 var1 = this.a.J(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void k(RecyclerView$t p0) {
        if (this.a.t1 == null || this.a.t1 == 0) {
            // jump to target [offset 5]
        }
        boolean var4 = this.a.t1.remove(p0);
        return;
    }

    public void l(Canvas p0) {
        this.b.draw(p0);
        return;
    }
}
