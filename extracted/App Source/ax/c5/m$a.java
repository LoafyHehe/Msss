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
        super();
        if (p0 == null) {
        }
        t0.b(false);
        this.a = p0;
        return;
    }

    public static boolean b(int p0, int p1, int p2, MotionEvent p3, int p4) {
        if (p4 == 0) {
            float var1 = p3.getX();
            if (Float.compare(var1, ((float) p2)) > 0) {
                float var2 = p3.getY();
                if (Float.compare(var2, ((float) p0)) > 0) {
                    return true;
                }
            }
            return false;
        }
        float var3 = p3.getX();
        if (Float.compare(var3, ((float) p1)) < 0) {
            float var4 = p3.getY();
            if (Float.compare(var4, ((float) p0)) > 0) {
                return true;
            }
        }
        return false;
    }

    public int a(MotionEvent p0) {
        RecyclerView$o var1 = this.a.getLayoutManager();
        RecyclerView$o var2 = this.a.getLayoutManager();
        int var3 = var2.x();
        View var4 = var1.w((var3 + -1));
        int var5 = this.a.getLayoutDirection();
        int var6 = var4.getTop();
        int var7 = var4.getLeft();
        int var8 = var4.getRight();
        boolean var9 = m$a.b(var6, var7, var8, p0, var5);
        int var10 = this.a.getHeight();
        float var11 = p0.getY();
        float var12 = m.h(((float) var10), var11);
        if (var9) {
            RecyclerView$f var13 = this.a.getAdapter();
            int var14 = var13.i();
            return (var14 + -1);
        }
        float var15 = p0.getX();
        View var16 = this.a.E(var15, var12);
        RecyclerView$e0 var17 = RecyclerView.O(var16);
        if (var17 != null) {
            int var18 = var17.j();
            return var18;
        }
        return -1;
    }
}
