// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g9.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g9;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Queue;

public class c extends InputStream implements InputStreamRetargetInterface {

    private static final Queue Y;
    private IOException X;
    private InputStream q;

    static {
        Queue var1 = i.e(0);
        c.Y = var1;
        return;
    }

    public c() {
        new InputStream();
        return;
    }

    public static c b(InputStream p0) {
        Object var1 = c.Y.poll();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        new c();
        new c().d(p0);
        return new c();
        throw p0;
    }

    public IOException a() {
        return this.X;
    }

    public int available() {
        int var1 = this.q.available();
        return var1;
    }

    public void c() {
        this.X = 0;
        this.q = 0;
        boolean var3 = c.Y.offer(this);
        return;
        throw r1;
    }

    public void close() {
        this.q.close();
        return;
    }

    public void d(InputStream p0) {
        this.q = p0;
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
        this.X = var1;
        return -1;
    }

    public int read(byte[] p0) {
        int var1 = this.q.read(p0);
        return var1;
        this.X = var1;
        return -1;
    }

    public int read(byte[] p0, int p1, int p2) {
        int var1 = this.q.read(p0, p1, p2);
        return var1;
        this.X = var1;
        return -1;
    }

    public void reset() {
        this.q.reset();
        return;
        throw this.q;
    }

    public long skip(long p0) {
        long var1 = this.q.skip(p0, r3);
        return var1;
        this.X = var1;
        return 0L;
    }

    public long transferTo(OutputStream p0) {
        long var1 = DesugarInputStream.transferTo(this, p0);
        return var1;
    }
}
