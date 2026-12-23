// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ab.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ab;

import java.io.OutputStream;

public class b extends OutputStream {

    private a q;

    public b() {
        super();
        return;
    }

    public b(a p0) {
        super();
        this.a(p0);
        return;
    }

    public void a(a p0) {
        if (p0 != null) {
            if (this.q == null) {
                if (!p0.Y) {
                    this.q = p0;
                    p0.p0 = -1;
                    p0.q0 = 0;
                    p0.Y = true;
                    return;
                } else {
                    IOException var2 = new IOException("Already connected");
                    throw var2;
                    NullPointerException var3 = new NullPointerException();
                    throw var3;
                }
            }
        }
        throw var1;
    }

    public void close() {
        if (this.q != null) {
            this.q.r();
        }
        return;
    }

    public void flush() {
        if (this.q != null) {
            this.q.notifyAll();
            throw var1;
        } else {
            return;
        }
        throw var2;
    }

    public void write(int p0) {
        if (this.q != null) {
            this.q.f(p0);
            return;
        }
        e.g("Pipe not connected");
        return;
    }

    public void write(byte[] p0, int p1, int p2) {
        if (this.q != null) {
            Class var1 = p0.getClass();
            if (p1 >= 0) {
                if (p1 <= p0.length) {
                    if (p2 >= 0) {
                        if ((p1 + p2) <= p0.length) {
                            if ((p1 + p2) >= 0) {
                                if (p2 != 0) { break; }
                                return;
                                this.q.n(p0, p1, p2);
                                return;
                            }
                        }
                    }
                }
            }
            b.e();
            return;
        }
        e.g("Pipe not connected");
        return;
    }
}
