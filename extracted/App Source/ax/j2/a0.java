// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j2.a0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j2;

import java.io.IOException;

public class a0 extends IOException {

    public final int X;
    public final boolean q;

    public a0(String p0, Throwable p1, boolean p2, int p3) {
        new IOException(p0, p1);
        new IOException(p0, p1).q = p2;
        new IOException(p0, p1).X = p3;
        return;
    }

    public static a0 a(String p0, Throwable p1) {
        new a0(p0, p1, 1, 1);
        return new a0(p0, p1, 1, 1);
    }

    public static a0 b(String p0, Throwable p1) {
        new a0(p0, p1, 1, 0);
        return new a0(p0, p1, 1, 0);
    }

    public static a0 c(String p0, Throwable p1) {
        new a0(p0, p1, 1, 4);
        return new a0(p0, p1, 1, 4);
    }

    public static a0 d(String p0) {
        new a0(p0, 0, 0, 1);
        return new a0(p0, 0, 0, 1);
    }

    public String getMessage() {
        String var1 = super.getMessage();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        String var5 = var1.concat(" ");
        new StringBuilder("");
        StringBuilder var7 = new StringBuilder("").append("{contentIsMalformed=");
        StringBuilder var8 = new StringBuilder("").append(this.q);
        StringBuilder var9 = new StringBuilder("").append(", dataType=");
        String var10 = y5.l(new StringBuilder(""), this.X, "}");
        return var10;
    }
}
