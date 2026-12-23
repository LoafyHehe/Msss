// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.c5.l0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.c5;

import android.view.MotionEvent;
import java.util.List;

final class l0 {

    private final List a;
    private final Object b;

    public l0(Object p0) {
        super();
        new Object[5][0] = 0;
        new Object[5][1] = 0;
        new Object[5][2] = 0;
        new Object[5][3] = 0;
        new Object[5][4] = 0;
        List var7 = Arrays.asList(new Object[5]);
        this.a = var7;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        t0.b(1);
        this.b = p0;
        return;
    }

    public Object a(MotionEvent p0) {
        int var1 = p0.getToolType(0);
        Object var2 = this.a.get(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        return var2;
        return this.b;
    }

    public void b(int p0, Object p1) {
        if (p0 < 0) {
            // jump to target [offset 7]
        }
        if (p0 > 4) {
            // jump to target [offset 4]
        }
        t0.b(0);
        Object var8 = this.a.get(p0);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        t0.f(0, 1);
        Object var13 = this.a.set(p0, p1);
        return;
    }
}
