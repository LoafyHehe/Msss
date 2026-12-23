// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import java.util.Comparator;

public final class u implements Comparator {

    public final Object X;
    public final byte q;

    public u(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public final int compare(Object p0, Object p1) {
        Boolean var1 = Boolean.valueOf(p0.A0);
        Boolean var2 = Boolean.valueOf(p1.A0);
        int var3 = var1.compareTo(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 3]
        }
        boolean var7 = p0.isPressed();
        Boolean var8 = Boolean.valueOf(var7);
        boolean var9 = p1.isPressed();
        Boolean var10 = Boolean.valueOf(var9);
        int var11 = var8.compareTo(var10);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        int var15 = this.X.indexOfChild(p0);
        int var16 = this.X.indexOfChild(p1);
        int var17 = Integer.compare(var15, var16);
        return var17;
        int var19 = w.b(this.X, var15, var16);
        return var19;
    }
}
