// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ab.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ab;

import java.io.OutputStream;

public class b extends OutputStream {

    private a q;

    public b() {
        new OutputStream();
        return;
    }

    public b(a p0) {
        new OutputStream();
        new OutputStream().a(p0);
        return;
    }

    public void a(a p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 33]
        }
        if (this.q != null && this.q != 0) {
            // jump to target [offset 21]
        }
        if (p0.Y != null && p0.Y != 0) {
            // jump to target [offset 17]
        }
        this.q = p0;
        p0.p0 = -1;
        p0.q0 = 0;
        p0.Y = 1;
        return;
        new IOException("Already connected");
        throw new IOException("Already connected");
        new NullPointerException();
        throw new NullPointerException();
        throw new NullPointerException();
    }

    public void close() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 5]
        }
        this.q.r();
        return;
    }

    public void flush() {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 15]
        }
        this.q.notifyAll();
        throw this.q;
        return;
        throw this.q;
    }

    public void write(int p0) {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 6]
        }
        this.q.f(p0);
        return;
        e.g("Pipe not connected");
        return;
    }

    public void write(byte[] p0, int p1, int p2) {
        if (this.q == null || this.q == 0) {
            // jump to target [offset 32]
        }
        Class var4 = p0.getClass();
        if (p1 < 0) {
            // jump to target [offset 23]
        }
        if (p1 > this.q) {
            // jump to target [offset 20]
        }
        if (p2 < 0) {
            // jump to target [offset 18]
        }
        if (this.q > r1) {
            // jump to target [offset 13]
        }
        if (this.q < 0) {
            // jump to target [offset 11]
        }
        if (p2 != null && p2 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.q.n(p0, p1, p2);
        return;
        b.e();
        return;
        e.g("Pipe not connected");
        return;
    }
}
