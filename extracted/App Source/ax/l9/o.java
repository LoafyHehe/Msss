// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import ax.r9.c;
import java.io.Closeable;
import java.io.InputStream;

public abstract class o implements Closeable {

    private final c X;
    private final c Y;
    private boolean Z;
    private boolean n0;
    private final String o0;
    private final a$c q;

    public o(a$c p0, c p1, c p2, String p3) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        new Object().Z = 0;
        new Object().n0 = 0;
        new Object().o0 = p3;
        return;
    }

    private void a() {
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 13]
        }
        if (this.n0 != null && this.n0 != 0) {
            // jump to target [offset 3]
        }
        return;
        d.u("This uploader is already finished and cannot be used to upload more data.");
        return;
        d.u("This uploader is already closed.");
        return;
    }

    public Object b() {
        this.a();
        a$b var2 = this.q.b();
        int var3 = var2.d();
        if (var3 != 200) {
            // jump to target [offset 28]
        }
        InputStream var7 = var2.b();
        Object var8 = this.X.b(var7);
        InputStream var9 = var2.b();
        c.b(var9);
        this.n0 = 1;
        return var8;
        int var13 = var9.d();
        if (var13 != 409) {
            // jump to target [offset 15]
        }
        p var17 = p.c(this.Y, var9, this.o0);
        f var18 = this.c(var17);
        throw var18;
        j var20 = n.A(var9);
        throw var20;
        String var22 = n.q(var9);
        new StringBuilder(var8);
        StringBuilder var24 = new StringBuilder(var8).append(var20);
        String var25 = new StringBuilder(var8).toString();
        new e(var22, var25, var20);
        throw new e(var22, var25, var20);
        new t(var25);
        throw new t(var25);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 9]
        }
        InputStream var33 = var9.b();
        c.b(var33);
        this.n0 = 1;
        throw var25;
    }

    public abstract f c(p p0);

    public void close() {
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 10]
        }
        this.q.a();
        this.Z = 1;
        return;
    }

    public Object d(InputStream p0) {
        Object var1 = this.n(p0, 0);
        return var1;
    }

    public Object f(InputStream p0, long p1) {
        InputStream var1 = c.f(p0, p1, r3);
        Object var2 = this.d(var1);
        return var2;
    }

    public Object n(InputStream p0, c$d p1) {
        this.q.d(p1);
        this.q.e(p0);
        Object var3 = this.b();
        this.close();
        return var3;
        new t(var3);
        throw new t(var3);
        IOException var8 = var3.a();
        throw var8;
        this.close();
        throw var8;
    }
}
