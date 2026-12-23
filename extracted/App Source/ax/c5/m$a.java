// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.m$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;

final class m$a extends m$b {

    private final RecyclerView a;

    public m$a(RecyclerView p0) {
        new m$b();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        t0.b(0);
        new m$b().a = p0;
        return;
    }

    public static boolean b(int p0, int p1, int p2, MotionEvent p3, int p4) {
        if (p4 != null && p4 != 0) {
            // jump to target [offset 22]
        }
        float var4 = p3.getX();
        if (var4 <= 0) {
            // jump to target [offset 12]
        }
        float var8 = p3.getY();
        if (p0 <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        float var14 = p3.getX();
        if (var8 >= 0) {
            // jump to target [offset 12]
        }
        float var18 = p3.getY();
        if (p0 <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public int a(MotionEvent p0) {
        RecyclerView$o var1 = this.a.getLayoutManager();
        RecyclerView$o var2 = this.a.getLayoutManager();
        int var3 = var2.x();
        View var4 = var1.w(var3);
        int var5 = this.a.getLayoutDirection();
        int var6 = var4.getTop();
        int var7 = var4.getLeft();
        int var8 = var4.getRight();
        boolean var9 = m$a.b(var6, var7, var8, p0, var5);
        int var10 = this.a.getHeight();
        float var11 = p0.getY();
        float var12 = m.h(var10, var11);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 13]
        }
        RecyclerView$f var16 = this.a.getAdapter();
        int var17 = var16.i();
        return var17;
        float var19 = var17.getX();
        View var20 = this.a.E(var19, var12);
        RecyclerView$e0 var21 = RecyclerView.O(var20);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 7]
        }
        int var25 = var21.j();
        return var25;
        return -1;
    }
}
