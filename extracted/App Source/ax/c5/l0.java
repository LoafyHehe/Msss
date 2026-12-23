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
        List var1 = Arrays.asList(new Object[5]);
        this.a = var1;
        if (p0 != null) {
        }
        t0.b(true);
        this.b = p0;
        return;
    }

    public Object a(MotionEvent p0) {
        int var1 = p0.getToolType(0);
        Object var2 = this.a.get(var1);
        if (var2 != null) {
            return var2;
        }
        return this.b;
    }

    public void b(int p0, Object p1) {
        if (p0 >= 0) {
            if (p0 <= 4) {
            } else {
            }
        }
        t0.b(false);
        Object var1 = this.a.get(p0);
        if (var1 == null) {
        }
        t0.f(null, true);
        Object var2 = this.a.set(p0, p1);
        return;
    }
}
