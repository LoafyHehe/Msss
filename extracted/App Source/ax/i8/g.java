// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i8.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i8;

import ax.m8.b;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

public final class g {

    public static int a(List p0, InputStream p1, b p2) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        return -1;
        boolean var5 = p1.markSupported();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 8]
        }
        new l(p1, p2);
        new l(p1, p2).mark(5242880);
        Iterator var11 = p0.iterator();
        boolean var12 = var11.hasNext();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 27]
        }
        Object var16 = var11.next();
        int var17 = var16.c(new l(p1, p2), p2);
        if (var17 == -1) {
            // jump to target [offset 6]
        }
        new l(p1, p2).reset();
        return var17;
        new l(p1, p2).reset();
        new l(p1, p2).reset();
        throw var11;
        return -1;
    }

    public static f$a b(List p0, InputStream p1, b p2) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        return f$a.r0;
        boolean var5 = p1.markSupported();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 8]
        }
        new l(p1, p2);
        new l(p1, p2).mark(5242880);
        Iterator var11 = f$a.r0.iterator();
        boolean var12 = var11.hasNext();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 29]
        }
        Object var16 = var11.next();
        f$a var17 = var16.b(new l(p1, p2));
        if (var17 == f$a.r0) {
            // jump to target [offset 6]
        }
        new l(p1, p2).reset();
        return var17;
        new l(p1, p2).reset();
        new l(p1, p2).reset();
        throw var11;
        return f$a.r0;
    }

    public static f$a c(List p0, ByteBuffer p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 5]
        }
        return f$a.r0;
        Iterator var5 = f$a.r0.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 17]
        }
        Object var10 = var5.next();
        f$a var11 = var10.a(p1);
        if (var11 == f$a.r0) {
            // jump to target [offset -18]
        }
        return var11;
        return f$a.r0;
    }
}
