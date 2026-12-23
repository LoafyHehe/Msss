// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import java.nio.ByteBuffer;
import java.util.List;

public final class a {

    private h$e a;

    public a() {
        new Object();
        return;
    }

    private boolean a(h$d p0, boolean p1) {
        if (p0.a == 2) {
            // jump to target [offset 37]
        }
        if (p0.a != 15) {
            // jump to target [offset 3]
        }
        if (p0.a != 3) {
            // jump to target [offset 5]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0.a == 6) {
            // jump to target [offset 4]
        }
        if (p0.a != 3) {
            // jump to target [offset 19]
        }
        if (this.a == null || this.a == 0) {
            // jump to target [offset 15]
        }
        h$b var23 = h$b.b(this.a, p0);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 9]
        }
        boolean var27 = var23.a();
        if (var27 != null && var27 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
        return 1;
    }

    private void e(List p0) {
        int var1 = p0.size();
        if (0 >= var1) {
            // jump to target [offset 28]
        }
        Object var5 = p0.get(0);
        if (var5.a != 1) {
            // jump to target [offset 14]
        }
        Object var9 = p0.get(0);
        h$e var10 = h$e.a(var9);
        this.a = var10;
        return;
    }

    public void b(ByteBuffer p0) {
        List var1 = h.e(p0);
        this.e(var1);
        return;
    }

    public void c() {
        this.a = 0;
        return;
    }

    public int d(ByteBuffer p0, boolean p1) {
        List var1 = h.e(p0);
        this.e(var1);
        int var3 = var1.size();
        if (var3 < 0) {
            // jump to target [offset 41]
        }
        Object var7 = var1.get(var3);
        boolean var8 = this.a(var7, p1);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 29]
        }
        Object var12 = var1.get(var3);
        if (var12.a == 6) {
            // jump to target [offset 13]
        }
        Object var16 = var1.get(var3);
        if (var16.a != 3) {
            // jump to target [offset 4]
        }
        if (0 > 1) {
            // jump to target [offset 29]
        }
        if (p1 < 8) {
            // jump to target [offset 3]
        }
        if (var3 < 0) {
            // jump to target [offset 15]
        }
        Object var29 = var1.get(var3);
        int var30 = var29.b.limit();
        return var30;
        int var32 = var30.position();
        return var32;
        int var34 = var32.limit();
        return var34;
    }
}
