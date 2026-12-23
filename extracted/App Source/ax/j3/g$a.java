// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j3.g$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j3;

import java.nio.FloatBuffer;

class g$a {

    private final int a;
    private final FloatBuffer b;
    private final FloatBuffer c;
    private final int d;

    public g$a(e$b p0) {
        new Object();
        int var2 = p0.a();
        new Object().a = var2;
        FloatBuffer var4 = n.e(p0.c);
        new Object().b = var4;
        FloatBuffer var6 = n.e(p0.d);
        new Object().c = var6;
        if (p0.b == 1) {
            // jump to target [offset 13]
        }
        if (p0.b == 2) {
            // jump to target [offset 6]
        }
        new Object().d = 4;
        return;
        new Object().d = 6;
        return;
        new Object().d = 5;
        return;
    }

    public static FloatBuffer a(g$a p0) {
        return p0.b;
    }

    public static FloatBuffer b(g$a p0) {
        return p0.c;
    }

    public static int c(g$a p0) {
        return p0.d;
    }

    public static int d(g$a p0) {
        return p0.a;
    }
}
