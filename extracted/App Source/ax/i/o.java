// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i;

import androidx.activity.OnBackPressedDispatcher;
import ax.wp.l;
import ax.xp.k;

public final class o extends k implements l {

    public final OnBackPressedDispatcher q;

    public o(OnBackPressedDispatcher p0) {
        this.q = p0;
        new k(1);
        return;
    }

    public final Object invoke(Object p0) {
        Class var1 = p0.getClass();
        if (this.q.c != null && this.q.c != 0) {
            // jump to target [offset 35]
        }
        int var5 = this.q.b.g();
        ListIterator var6 = this.q.b.listIterator(var5);
        boolean var7 = var6.hasPrevious();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 16]
        }
        Object var11 = var6.previous();
        boolean var12 = var11.g();
        if (var12 == null || var12 == 0) {
            // jump to target [offset -17]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.e(p0);
        return m.a;
    }
}
