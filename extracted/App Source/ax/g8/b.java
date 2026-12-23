// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g8.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g8;

import java.io.Closeable;
import java.io.InputStream;
import java.nio.charset.Charset;

class b implements Closeable {

    private final Charset X;
    private byte[] Y;
    private int Z;
    private int n0;
    private final InputStream q;

    public b(InputStream p0, int p1, Charset p2) {
        new Object();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 35]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 33]
        }
        if (p1 < 0) {
            // jump to target [offset 25]
        }
        boolean var11 = p2.equals(c.a);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 11]
        }
        new Object().q = p0;
        new Object().X = p2;
        new Object().Y = new byte[p1];
        return;
        g.l("Unsupported encoding");
        throw 0;
        g.l("capacity <= 0");
        throw 0;
        throw 0;
    }

    public b(InputStream p0, Charset p1) {
        new b(p0, 8192, p1);
        return;
    }

    public static Charset a(b p0) {
        return p0.X;
    }

    private void b() {
        int var1 = this.q.read(this.Y, 0, r2);
        if (var1 == -1) {
            // jump to target [offset 7]
        }
        this.Z = 0;
        this.n0 = var1;
        return;
        b.i();
        return;
    }

    public boolean c() {
        if (this.n0 != -1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void close() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 13]
        }
        this.Y = 0;
        this.q.close();
        return;
        throw this.q;
    }

    public String d() {
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 126]
        }
        if (this.Z < this.n0) {
            // jump to target [offset 9]
        }
        this.b();
        if (this.Z == this.n0) {
            // jump to target [offset 43]
        }
        if (this.Y[idx] != 10) {
            // jump to target [offset 34]
        }
        if (this.Z == this.Z) {
            // jump to target [offset 11]
        }
        if (this.Y[idx] != 13) {
            // jump to target [offset 3]
        }
        String var20 = this.X.name();
        new String(this.Y, this.Z, this.Z, var20);
        this.Z = this.Z;
        return new String(this.Y, this.Z, this.Z, var20);
        new b$a(this, this.n0);
        new b$a(this, this.n0).write(this.Y, this.Z, this.n0);
        this.n0 = -1;
        this.b();
        if (this.Z == this.n0) {
            // jump to target [offset -20]
        }
        if (this.Y[idx] != this.Z) {
            // jump to target [offset 21]
        }
        if (this.Z == this.Z) {
            // jump to target [offset 7]
        }
        new b$a(this, this.n0).write(this.Y, this.Z, this.Y[idx]);
        this.Z = this.Z;
        String var39 = new b$a(this, this.n0).toString();
        return var39;
        new IOException("LineReader is closed");
        throw new IOException("LineReader is closed");
        throw new IOException("LineReader is closed");
    }
}
