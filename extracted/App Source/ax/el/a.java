// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.el.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.el;

import java.io.InputStream;
import java.io.OutputStream;

public class a extends InputStream implements InputStreamRetargetInterface {

    private final int X;
    private final InputStream q;

    public a(InputStream p0, int p1) {
        new InputStream();
        new InputStream().q = p0;
        new InputStream().X = p1;
        return;
    }

    public int available() {
        return this.X;
    }

    public void close() {
        this.q.close();
        return;
    }

    public void mark(int p0) {
        this.q.mark(p0);
        return;
    }

    public boolean markSupported() {
        boolean var1 = this.q.markSupported();
        return var1;
    }

    public int read() {
        int var1 = this.q.read();
        return var1;
    }

    public int read(byte[] p0) {
        int var1 = this.q.read(p0);
        return var1;
    }

    public int read(byte[] p0, int p1, int p2) {
        int var1 = this.q.read(p0, p1, p2);
        return var1;
    }

    public void reset() {
        this.q.reset();
        return;
    }

    public long skip(long p0) {
        long var1 = this.q.skip(p0, r3);
        return var1;
    }

    public long transferTo(OutputStream p0) {
        long var1 = DesugarInputStream.transferTo(this, p0);
        return var1;
    }
}
