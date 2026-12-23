// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g3.m$h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g3;

import java.io.IOException;

public final class m$h extends IOException {

    public m$h(Throwable p0) {
        new StringBuilder("Unexpected ");
        Class var2 = p0.getClass();
        String var3 = var2.getSimpleName();
        StringBuilder var4 = new StringBuilder("Unexpected ").append(var3);
        String var5 = p0.getMessage();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 21]
        }
        new StringBuilder(": ");
        String var10 = p0.getMessage();
        StringBuilder var11 = new StringBuilder(": ").append(var10);
        String var12 = new StringBuilder(": ").toString();
        StringBuilder var13 = new StringBuilder("Unexpected ").append("");
        String var14 = new StringBuilder("Unexpected ").toString();
        new IOException(var14, p0);
        return;
    }
}
