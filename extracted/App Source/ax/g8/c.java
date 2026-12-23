// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g8.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g8;

import java.io.Closeable;
import java.io.File;
import java.nio.charset.Charset;

final class c {

    static final Charset a;
    static final Charset b;

    static {
        Charset var1 = Charset.forName("US-ASCII");
        c.a = var1;
        Charset var3 = Charset.forName("UTF-8");
        c.b = var3;
        return;
    }

    public static void a(Closeable p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 8]
        }
        p0.close();
        return;
        throw p0;
        return;
    }

    public static void b(File p0) {
        File[] var1 = p0.listFiles();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 32]
        }
        if (0 >= p0) {
            // jump to target [offset 27]
        }
        boolean var8 = var1[idx].isDirectory();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 5]
        }
        c.b(var1[idx]);
        boolean var13 = var1[idx].delete();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 5]
        }
        e.o(var1[idx], "failed to delete file: ");
        return;
        e.o("failed to delete file: ", "not a readable directory: ");
        return;
    }
}
