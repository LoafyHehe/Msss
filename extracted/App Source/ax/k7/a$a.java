// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import java.io.File;
import java.io.IOException;

class a$a implements a$d {

    final a a;

    public a$a(a p0) {
        this.a = p0;
        new Object();
        return;
    }

    public void a(File p0, IOException p1) {
        a.a(this.a, "file descriptor closed");
        a$c var2 = a.c(this.a, p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 12]
        }
        int var6 = a$c.j(var2, 2);
        a.d(this.a, var2, 1);
        return;
    }

    public void b(File p0) {
        a.a(this.a, "file descriptor opened");
        a$c var2 = a.c(this.a, p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 6]
        }
        int var6 = a$c.j(var2, 1);
        return;
    }
}
