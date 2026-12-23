// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j8.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j8;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.io.OutputStream;

public final class e extends FilterInputStream implements InputStreamRetargetInterface {

    private static final byte[] Y;
    private static final int Z;
    private static final int n0;
    private int X;
    private final byte q;

    static {
        e.Y = new byte[29];
        e.Z = new byte[29];
        e.n0 = new byte[29];
        return;
    }

    public e(InputStream p0, int p1) {
        new FilterInputStream(p0);
        if (p1 < -1) {
            // jump to target [offset 10]
        }
        if (p1 > 8) {
            // jump to target [offset 6]
        }
        new FilterInputStream(p0).q = 8;
        return;
        String var10 = d.c(p1, "Cannot add invalid orientation: ");
        g.l(var10);
        throw 0;
    }

    public void mark(int p0) {
        new UnsupportedOperationException();
        throw new UnsupportedOperationException();
    }

    public boolean markSupported() {
        return 0;
    }

    public int read() {
        if (this.X < 2) {
            // jump to target [offset 20]
        }
        if (this.X <= e.n0) {
            // jump to target [offset 3]
        }
        if (this.X != e.n0) {
            // jump to target [offset 5]
        }
        int var10 = super.read();
        if (var10 == -1) {
            // jump to target [offset 8]
        }
        this.X = this.X;
        return var10;
    }

    public int read(byte[] p0, int p1, int p2) {
        if (this.X <= e.n0) {
            // jump to target [offset 7]
        }
        int var4 = super.read(p0, p1, p2);
        if (this.X != e.n0) {
            // jump to target [offset 8]
        }
        array[idx] = this.q;
        if (this.X >= 2) {
            // jump to target [offset 8]
        }
        int var12 = super.read(1, p1, 2);
        int var13 = Math.min(e.n0, this.q);
        System.arraycopy(e.Y, this.X, var12, p1, var13);
        if (var13 <= 0) {
            // jump to target [offset 7]
        }
        this.X = this.X;
        return var13;
    }

    public void reset() {
        new UnsupportedOperationException();
        throw new UnsupportedOperationException();
    }

    public long skip(long p0) {
        long var1 = super.skip(p0, r5);
        if (r2 <= 0) {
            // jump to target [offset 9]
        }
        this.X = r1;
        return var1;
    }

    public long transferTo(OutputStream p0) {
        long var1 = DesugarInputStream.transferTo(this, p0);
        return var1;
    }
}
