// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;

public final class l extends Surface {

    private static int Z;
    private static boolean n0;
    private final l$b X;
    private boolean Y;
    public final boolean q;

    private l(l$b p0, SurfaceTexture p1, boolean p2) {
        new Surface(p1);
        new Surface(p1).X = p0;
        new Surface(p1).q = p2;
        return;
    }

    public l(l$b p0, SurfaceTexture p1, boolean p2, l$a p3) {
        new l(p0, p1, p2);
        return;
    }

    private static int a(Context p0) {
        boolean var1 = n.m(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        boolean var5 = n.n();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 2;
        return 0;
        new StringBuilder("Failed to determine secure mode due to GL error: ");
        String var13 = 2.getMessage();
        StringBuilder var14 = new StringBuilder("Failed to determine secure mode due to GL error: ").append(var13);
        String var15 = new StringBuilder("Failed to determine secure mode due to GL error: ").toString();
        s.c("PlaceholderSurface", var15);
        return 0;
    }

    public static boolean b(Context p0) {
        if (l.n0 != null && l.n0 != 0) {
            // jump to target [offset 13]
        }
        int var4 = l.a(p0);
        l.Z = var4;
        l.n0 = 1;
        if (l.Z == null || l.Z == 0) {
            // jump to target [offset 3]
        }
        return 0;
        throw l.Z;
    }

    public static l c(Context p0, boolean p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = l.b(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        a.g(1);
        new l$b();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 4]
        }
        l var13 = new l$b().a(l.Z);
        return var13;
    }

    public void release() {
        super.release();
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 13]
        }
        this.X.c();
        this.Y = 1;
        return;
        throw 1;
    }
}
