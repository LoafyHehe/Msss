// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i8.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i8;

import java.io.IOException;

public final class e extends IOException {

    private final int q;

    public e(int p0) {
        String var1 = d.c(p0, "Http request failed with status code: ");
        new e(var1, p0);
        return;
    }

    public e(String p0) {
        new e(p0, -1);
        return;
    }

    public e(String p0, int p1) {
        new e(p0, p1, 0);
        return;
    }

    public e(String p0, int p1, Throwable p2) {
        new IOException(p0, p2);
        new IOException(p0, p2).q = p1;
        return;
    }
}
