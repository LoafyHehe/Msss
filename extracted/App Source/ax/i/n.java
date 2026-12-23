// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i;

import androidx.activity.OnBackPressedDispatcher;
import ax.wp.l;
import ax.xp.k;

public final class n extends k implements l {

    public final OnBackPressedDispatcher q;

    public n(OnBackPressedDispatcher p0) {
        this.q = p0;
        new k(1);
        return;
    }

    public final Object invoke(Object p0) {
        Class var1 = p0.getClass();
        int var2 = this.q.b.g();
        ListIterator var3 = this.q.b.listIterator(var2);
        boolean var4 = var3.hasPrevious();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 16]
        }
        Object var8 = var3.previous();
        boolean var9 = var8.g();
        if (var9 == null || var9 == 0) {
            // jump to target [offset -17]
        }
        if (this.q.c == null || this.q.c == 0) {
            // jump to target [offset 5]
        }
        this.q.b();
        this.q.c = 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.f(p0);
        return m.a;
    }
}
