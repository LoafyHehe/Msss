// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.t1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.IntConsumer;

final class t1 extends BaseAdapter {

    private final List X;
    private final BiConsumer Y;
    private int Z;
    private boolean n0;
    private int o0;
    private boolean p0;
    private final Context q;
    private boolean q0;
    private final IntConsumer r0;
    private String s0;
    private long t0;

    public t1(Context p0, List p1, BiConsumer p2, IntConsumer p3) {
        new BaseAdapter();
        new BaseAdapter().Z = -1;
        new BaseAdapter().o0 = -1;
        new BaseAdapter().q0 = 1;
        new BaseAdapter().q = p0;
        new ArrayList(p1);
        new BaseAdapter().X = new ArrayList(p1);
        new BaseAdapter().Y = p2;
        new BaseAdapter().r0 = p3;
        return;
    }

    public static IntConsumer b(t1 p0) {
        return p0.r0;
    }

    public static BiConsumer c(t1 p0) {
        return p0.Y;
    }

    private void e(t1$c p0) {
        boolean var1 = p0.a.e();
        String var2 = p0.a.f.toString();
        d.w(this.q, var1, var2, p0.a.g, p0.k, 2131231132);
        return;
    }

    private void l(t1$c p0) {
        int var1 = p0.g.getVisibility();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 38]
        }
        if (this.p0 != null && this.p0 != 0) {
            // jump to target [offset 34]
        }
        if (p0.a == null || p0.a == 0) {
            // jump to target [offset 32]
        }
        if (this.p0 <= 0) {
            // jump to target [offset 24]
        }
        if (this.p0 <= 0) {
            // jump to target [offset 18]
        }
        String var17 = p0.a.f.toString();
        boolean var18 = var17.equals(this.s0);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        p0.f.setVisibility(8);
        if (0 == null || 0 == 0) {
            // jump to target [offset 29]
        }
        long var29 = Math.min(this.t0, 0, p0.a.c, 8);
        p0.f.setProgress(p0.a);
        return;
        p0.f.f.setProgress(0);
        return;
    }

    private void m(t1$c p0) {
        if (p0.a == null || p0.a == 0) {
            // jump to target [offset 18]
        }
        String var4 = p0.a.f.toString();
        boolean var5 = var4.equals(this.s0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        if (p0.b == 0) {
            // jump to target [offset 18]
        }
        p0.b = 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 6]
        }
        p0.c.setBackgroundResource(2131230861);
        this.l(p0);
        return;
    }

    public x d(int p0) {
        Object var1 = this.X.get(p0);
        return var1;
    }

    public void f(ListView p0, String p1) {
        ListAdapter var1 = p0.getAdapter();
        if (var1 == this) {
            // jump to target [offset 3]
        }
        int var5 = p0.getChildCount();
        if (0 >= var5) {
            // jump to target [offset 38]
        }
        View var9 = p0.getChildAt(0);
        Object var10 = var9.getTag();
        if ((var10 instanceof t1$c) == null || (var10 instanceof t1$c) == 0) {
            // jump to target [offset 23]
        }
        if (var10.a == null || var10.a == 0) {
            // jump to target [offset 17]
        }
        String var17 = var10.a.f.toString();
        boolean var18 = p1.equals(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 5]
        }
        this.e(var10);
        return;
    }

    public boolean g(int p0, boolean p1) {
        if (this.Z != p0) {
            // jump to target [offset 8]
        }
        if (this.n0 != p1) {
            // jump to target [offset 4]
        }
        return 0;
        this.Z = 0;
        this.n0 = p1;
        return 1;
    }

    public int getCount() {
        int var1 = this.X.size();
        return var1;
    }

    public Object getItem(int p0) {
        x var1 = this.d(p0);
        return var1;
    }

    public long getItemId(int p0) {
        return r0;
    }

    public View getView(int p0, View p1, ViewGroup p2) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 24]
        }
        LayoutInflater var4 = LayoutInflater.from(this.q);
        View var5 = var4.inflate(2131558580, p2, 0);
        new t1$c(var5);
        var5.setTag(new t1$c(var5));
        Object var8 = var5.getTag();
        x var9 = this.d(p0);
        var8.a = var9;
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 8]
        }
        if (p0 != this.o0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        var8.g.setVisibility(8);
        if (p0 != this.Z) {
            // jump to target [offset 4]
        }
        var8.f.setActivated(0);
        this.m(var8);
        if (0 == null || 0 == 0) {
            // jump to target [offset 68]
        }
        var8.g.setEnabled(this.q0);
        if (p0 != this.Z) {
            // jump to target [offset 4]
        }
        var8.g.setActivated(0);
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 6]
        }
        var8.g.setIconResource(2131231209);
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 6]
        }
        String var41 = this.q.getString(2131952522);
        var8.g.setContentDescription(var41);
        new t1$a(this, p0);
        var8.g.setOnClickListener(new t1$a(this, p0));
        var8.g.setOnClickListener(0);
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 6]
        }
        if (0 != null && 0 != 0) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        var8.e.setVisibility(8);
        if (0 != null && 0 != 0) {
            // jump to target [offset 7]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        var8.d.setVisibility(0);
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 3]
        }
        new t1$b(this, var9);
        var8.e.setOnClickListener(new t1$b(this, var9));
        var8.h.setText(var9.b);
        if (p0 != this.Z) {
            // jump to target [offset 4]
        }
        var8.h.setActivated(0);
        if (p0 != this.Z) {
            // jump to target [offset 7]
        }
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        var8.i.setVisibility(8);
        Boolean var83 = Boolean.valueOf(0);
        var8.i.setTag(var83);
        Drawable var85 = var8.i.getDrawable();
        if (0 == null || 0 == 0) {
            // jump to target [offset 14]
        }
        boolean var89 = var8.i.isAttachedToWindow();
        if (var89 == null || var89 == 0) {
            // jump to target [offset 6]
        }
        var85.start();
        var85.stop();
        if (0 >= 0) {
            // jump to target [offset 5]
        }
        String var98 = DateUtils.formatElapsedTime("", 0);
        var8.j.setText(var98);
        if (0 >= 0) {
            // jump to target [offset 4]
        }
        var8.j.setVisibility(8);
        this.e(var8);
        return var5;
    }

    public void h(List p0) {
        boolean var1 = this.X.equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return;
        this.X.clear();
        boolean var7 = this.X.addAll(p0);
        this.notifyDataSetChanged();
        return;
    }

    public boolean i(int p0, boolean p1) {
        if (this.o0 != p0) {
            // jump to target [offset 8]
        }
        if (this.p0 != p1) {
            // jump to target [offset 4]
        }
        return 0;
        this.o0 = 0;
        this.p0 = p1;
        return 1;
    }

    public void j(boolean p0) {
        if (this.q0 != p0) {
            // jump to target [offset 3]
        }
        return;
        this.q0 = p0;
        this.notifyDataSetChanged();
        return;
    }

    public void k(ListView p0, String p1, long p2) {
        boolean var1 = Objects.equals(this.s0, p1);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        if (r2 != null && r2 != 0) {
            // jump to target [offset 3]
        }
        this.s0 = p1;
        this.t0 = p2;
        int var10 = p0.getChildCount();
        if (0 >= var10) {
            // jump to target [offset 22]
        }
        View var14 = p0.getChildAt(0);
        Object var15 = var14.getTag();
        if ((var15 instanceof t1$c) == null || (var15 instanceof t1$c) == 0) {
            // jump to target [offset 7]
        }
        this.m(var15);
        return;
    }
}
