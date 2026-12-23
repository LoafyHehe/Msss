// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j5.c$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j5;

import ax.wp.a;
import ax.xp.k;

public final class c$c extends k implements a {

    public final c q;

    public c$c(c p0) {
        this.q = p0;
        new k(0);
        return;
    }

    public final Object invoke() {
        if (Build$VERSION.SDK_INT < 23) {
            // jump to target [offset 40]
        }
        if (this.q.X == null || this.q.X == 0) {
            // jump to target [offset 38]
        }
        if (this.q.Z == null || this.q.Z == 0) {
            // jump to target [offset 34]
        }
        File var10 = this.q.q.getNoBackupFilesDir();
        Class var11 = var10.getClass();
        new File(var10, this.q.X);
        String var13 = new File(var10, this.q.X).getAbsolutePath();
        new c$a();
        new c$b(this.q.q, var13, new c$a(), this.q.Y, this.q.n0);
        new c$a();
        new c$b(this.q.q, this.q.X, new c$a(), this.q.Y, this.q.n0);
        new c$b(this.q.q, this.q.X, new c$a(), this.q.Y, this.q.n0).setWriteAheadLoggingEnabled(this.q.p0);
        return new c$b(this.q.q, this.q.X, new c$a(), this.q.Y, this.q.n0);
    }
}
