// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.h$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

import java.io.File;
import java.io.FileFilter;

class h$b implements FileFilter {

    public h$b() {
        new Object();
        return;
    }

    public boolean accept(File p0) {
        String var1 = p0.getAbsolutePath();
        boolean var2 = h.S(var1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var7 = p0.isDirectory();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }
}
