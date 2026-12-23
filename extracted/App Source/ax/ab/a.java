// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ab.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ab;

import java.io.InputStream;
import java.io.OutputStream;

public class a extends InputStream implements InputStreamRetargetInterface {

    boolean X;
    boolean Y;
    Thread Z;
    Thread n0;
    protected byte[] o0;
    protected int p0;
    boolean q;
    protected int q0;

    public a() {
        new InputStream();
        new InputStream().q = 0;
        new InputStream().X = 0;
        new InputStream().Y = 0;
        new InputStream().p0 = -1;
        new InputStream().q0 = 0;
        new InputStream().d(1024);
        return;
    }

    public a(int p0) {
        new InputStream();
        new InputStream().q = 0;
        new InputStream().X = 0;
        new InputStream().Y = 0;
        new InputStream().p0 = -1;
        new InputStream().q0 = 0;
        new InputStream().d(p0);
        return;
    }

    public a(b p0) {
        new a(p0, 1024);
        return;
    }

    public a(b p0, int p1) {
        new InputStream();
        new InputStream().q = 0;
        new InputStream().X = 0;
        new InputStream().Y = 0;
        new InputStream().p0 = -1;
        new InputStream().q0 = 0;
        new InputStream().d(p1);
        new InputStream().c(p0);
        return;
    }

    private void a() {
        if (this.p0 != this.q0) {
            // jump to target [offset 18]
        }
        this.b();
        this.notifyAll();
        this.wait(1000L, this.q0);
        a.v();
        return;
    }

    private void b() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 33]
        }
        if (this.q != null && this.q != 0) {
            // jump to target [offset 23]
        }
        if (this.X != null && this.X != 0) {
            // jump to target [offset 19]
        }
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 14]
        }
        boolean var13 = this.Z.isAlive();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        e.g("Read end dead");
        return;
        e.g("Pipe closed");
        return;
        e.g("Pipe not connected");
        return;
    }

    private void d(int p0) {
        if (p0 <= 0) {
            // jump to target [offset 7]
        }
        this.o0 = new byte[p0];
        return;
        g.l("Pipe Size <= 0");
        return;
    }

    public static void v() {
        Thread var1 = Thread.currentThread();
        var1.interrupt();
        new InterruptedIOException();
        throw new InterruptedIOException();
    }

    public int available() {
        if (this.p0 >= 0) {
            // jump to target [offset 5]
        }
        return 0;
        if (0 != this.q0) {
            // jump to target [offset 9]
        }
        return this.o0;
        if (this.o0 <= this.q0) {
            // jump to target [offset 5]
        }
        return this.o0;
        return this.o0;
        throw this.o0;
    }

    public void c(b p0) {
        p0.a(this);
        return;
    }

    public void close() {
        this.X = 1;
        this.p0 = -1;
        return;
        throw -1;
    }

    public void f(int p0) {
        this.b();
        Thread var2 = Thread.currentThread();
        this.n0 = var2;
        if (this.p0 != this.q0) {
            // jump to target [offset 8]
        }
        this.a();
        if (this.p0 >= 0) {
            // jump to target [offset 7]
        }
        this.p0 = 0;
        this.q0 = 0;
        this.p0 = r3;
        array[idx] = p0;
        if (r3 < p0) {
            // jump to target [offset 4]
        }
        this.p0 = 0;
        return;
        throw p0;
    }

    public void n(byte[] p0, int p1, int p2) {
        this.b();
        Thread var2 = Thread.currentThread();
        this.n0 = var2;
        if (p2 <= 0) {
            // jump to target [offset 64]
        }
        if (this.p0 != this.q0) {
            // jump to target [offset 8]
        }
        this.a();
        if (this.q0 >= this.p0) {
            // jump to target [offset 7]
        }
        if (this.p0 >= this.o0) {
            // jump to target [offset 14]
        }
        if (this.p0 != -1) {
            // jump to target [offset -5]
        }
        this.q0 = 0;
        this.p0 = 0;
        if (0 <= p2) {
            // jump to target [offset 3]
        }
        System.arraycopy(p0, p1, this.o0, 0, p2);
        this.p0 = this.p0;
        if (this.p0 < this.o0) {
            // jump to target [offset -59]
        }
        this.p0 = 0;
        return;
        throw p0;
    }

    public void r() {
        this.q = 1;
        this.notifyAll();
        return;
        throw 1;
    }

    public int read() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 121]
        }
        if (this.X != null && this.X != 0) {
            // jump to target [offset 109]
        }
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 27]
        }
        boolean var10 = this.n0.isAlive();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 21]
        }
        if (this.q != null && this.q != 0) {
            // jump to target [offset 17]
        }
        if (this.p0 < 0) {
            // jump to target [offset 3]
        }
        new IOException("Write end dead");
        throw new IOException("Write end dead");
        Thread var22 = Thread.currentThread();
        this.Z = var22;
        if (this.p0 >= 0) {
            // jump to target [offset 44]
        }
        if (this.q == null || this.q == 0) {
            // jump to target [offset 4]
        }
        return -1;
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 21]
        }
        boolean var34 = this.n0.isAlive();
        if (var34 != null && var34 != 0) {
            // jump to target [offset 15]
        }
        if (2 < 0) {
            // jump to target [offset 3]
        }
        new IOException("Pipe broken");
        throw new IOException("Pipe broken");
        this.notifyAll();
        this.wait(1000L, -1);
        a.v();
        this.q0 = r4;
        if (r4 < this.o0) {
            // jump to target [offset 5]
        }
        this.q0 = 0;
        if (1000L != 0) {
            // jump to target [offset 4]
        }
        this.p0 = -1;
        return this.o0[idx];
        new IOException("Pipe closed");
        throw new IOException("Pipe closed");
        new IOException("Pipe not connected");
        throw new IOException("Pipe not connected");
        throw new IOException("Pipe not connected");
    }

    public int read(byte[] p0, int p1, int p2) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 97]
        }
        if (p1 < 0) {
            // jump to target [offset 89]
        }
        if (p2 < 0) {
            // jump to target [offset 87]
        }
        if (p2 > r0) {
            // jump to target [offset 83]
        }
        if (p2 != null && p2 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        int var17 = this.read();
        if (var17 >= 0) {
            // jump to target [offset 4]
        }
        return -1;
        array[idx] = var17;
        if (this.p0 < 0) {
            // jump to target [offset 58]
        }
        if (p2 <= 1) {
            // jump to target [offset 56]
        }
        if (this.p0 <= this.q0) {
            // jump to target [offset 12]
        }
        int var32 = Math.min(this.o0, this.p0);
        if (var32 <= this.q0) {
            // jump to target [offset 3]
        }
        System.arraycopy(this.o0, this.q0, p0, r7, this.q0);
        this.q0 = this.q0;
        if (this.q0 < this.o0) {
            // jump to target [offset 5]
        }
        this.q0 = 0;
        if (this.p0 != 0) {
            // jump to target [offset -55]
        }
        this.p0 = -1;
        return 1;
        new IndexOutOfBoundsException();
        throw new IndexOutOfBoundsException();
        new NullPointerException();
        throw new NullPointerException();
        throw new NullPointerException();
    }

    public long transferTo(OutputStream p0) {
        long var1 = DesugarInputStream.transferTo(this, p0);
        return var1;
    }
}
