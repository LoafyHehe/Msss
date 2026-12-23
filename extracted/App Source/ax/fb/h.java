// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fb.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fb;

import ax.bb.a;
import ax.eb.a;
import ax.eb.e;
import java.nio.ByteBuffer;

public class h extends a {

    private a X;
    private b Y;
    private c Z;
    private f n0;
    private a o0;
    private i p0;

    private h(a p0, b p1, c p2, i p3, f p4) {
        new a();
        new a().X = p0;
        new a().Y = p1;
        new a().Z = p2;
        new a().p0 = p3;
        new a().n0 = p4;
        return;
    }

    public static h b(i p0, a p1, b p2, c p3, f p4) {
        new h(p1, p2, p3, p0, p4);
        return new h(p1, p2, p3, p0, p4);
    }

    private void c() {
        if (this.o0 != null && this.o0 != 0) {
            // jump to target [offset 21]
        }
        long var4 = this.p0.i();
        new a(var4, r3, this.X, this.Y, this.Z);
        this.o0 = new a(var4, r3, this.X, this.Y, this.Z);
        return;
    }

    public e C0(String p0) {
        new UnsupportedOperationException("This is a file!");
        throw new UnsupportedOperationException("This is a file!");
    }

    public void J0(long p0) {
        g var1 = this.p0.c();
        var1.K(p0, r3);
        return;
    }

    public String P0() {
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 7]
        }
        String var4 = this.p0.f();
        return var4;
        return "null entry";
    }

    public void Z(e p0) {
        this.n0.r(this.p0, p0);
        this.n0 = p0;
        return;
    }

    public void close() {
        this.flush();
        return;
    }

    public void d(long p0) {
        this.c();
        this.o0.f(p0, r3);
        this.p0.n(p0, r3);
        return;
    }

    public e d0(String p0) {
        new UnsupportedOperationException("This is a file!");
        throw new UnsupportedOperationException("This is a file!");
    }

    public void delete() {
        this.c();
        this.n0.C(this.p0);
        this.n0.O();
        this.o0.f(0L, r2);
        return;
    }

    public long e() {
        g var1 = this.p0.c();
        long var2 = var1.l();
        return var2;
    }

    public boolean e0() {
        return 0;
    }

    public void flush() {
        this.n0.O();
        return;
    }

    public void g(long p0, ByteBuffer p1) {
        this.c();
        this.p0.o();
        this.o0.d(p0, r3, p1);
        return;
    }

    public long getLength() {
        long var1 = this.p0.e();
        return var1;
    }

    public String getName() {
        String var1 = this.p0.g();
        return var1;
    }

    public e getParent() {
        return this.n0;
    }

    public boolean isDirectory() {
        return 0;
    }

    public void j(long p0, ByteBuffer p1) {
        this.c();
        int var2 = p1.remaining();
        long var3 = this.getLength();
        if (r4 <= 0) {
            // jump to target [offset 5]
        }
        this.d(var2, r1);
        this.p0.p();
        this.o0.g(p0, r7, p1);
        return;
    }

    public e k(String p0) {
        new UnsupportedOperationException("This is a file!");
        throw new UnsupportedOperationException("This is a file!");
    }

    public void l0(String p0) {
        this.n0.H(this.p0, p0);
        return;
    }

    public String[] list() {
        new UnsupportedOperationException("This is a file!");
        throw new UnsupportedOperationException("This is a file!");
    }

    public String q() {
        if (this.p0 == null || this.p0 == 0) {
            // jump to target [offset 7]
        }
        String var4 = this.p0.h();
        return var4;
        return "null entry";
    }

    public e[] u0() {
        new UnsupportedOperationException("This is a file!");
        throw new UnsupportedOperationException("This is a file!");
    }
}
