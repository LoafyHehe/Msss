// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g8.a$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g8;

import java.io.File;

public final class a$c {

    private final a$d a;
    private final boolean[] b;
    private boolean c;
    final a d;

    private a$c(a p0, a$d p1) {
        this.d = p0;
        new Object();
        new Object().a = p1;
        boolean var4 = a$d.e(p1);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        int var8 = a.b(0);
        new Object().b = new boolean[var8];
        return;
    }

    public a$c(a p0, a$d p1, a$a p2) {
        new a$c(p0, p1);
        return;
    }

    public static a$d c(a$c p0) {
        return p0.a;
    }

    public static boolean[] d(a$c p0) {
        return p0.b;
    }

    public void a() {
        a.f(this.d, this, 0);
        return;
    }

    public void b() {
        if (this.c != null && this.c != 0) {
            // jump to target [offset 5]
        }
        this.a();
        return;
    }

    public void e() {
        a.f(this.d, this, 1);
        this.c = 1;
        return;
    }

    public File f(int p0) {
        a$c var1 = a$d.g(this.a);
        if (var1 != this) {
            // jump to target [offset 47]
        }
        boolean var5 = a$d.e(this.a);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 10]
        }
        array[idx] = 1;
        File var10 = this.a.k(p0);
        File var11 = a.d(this.d);
        boolean var12 = var11.exists();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 11]
        }
        File var16 = a.d(this.d);
        boolean var17 = var16.mkdirs();
        return var10;
        new IllegalStateException();
        throw new IllegalStateException();
        throw new IllegalStateException();
    }
}
