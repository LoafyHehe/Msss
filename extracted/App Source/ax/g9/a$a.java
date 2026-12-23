// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g9.a$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g9;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;

class a$a extends InputStream implements InputStreamRetargetInterface {

    private int X;
    private final ByteBuffer q;

    public a$a(ByteBuffer p0) {
        new InputStream();
        new InputStream().X = -1;
        new InputStream().q = p0;
        return;
    }

    public int available() {
        int var1 = this.q.remaining();
        return var1;
    }

    public void mark(int p0) {
        int var1 = this.q.position();
        this.X = var1;
        return;
        throw var1;
    }

    public boolean markSupported() {
        return 1;
    }

    public int read() {
        boolean var1 = this.q.hasRemaining();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return -1;
        byte var6 = this.q.get();
        return var6;
    }

    public int read(byte[] p0, int p1, int p2) {
        boolean var1 = this.q.hasRemaining();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return -1;
        int var6 = this.available();
        int var7 = Math.min(p2, var6);
        ByteBuffer var8 = this.q.get(-1, p1, var7);
        return var7;
    }

    public void reset() {
        if (this.X == -1) {
            // jump to target [offset 11]
        }
        Buffer var4 = this.q.position(this.X);
        return;
        new IOException("Cannot reset to unset mark position");
        throw new IOException("Cannot reset to unset mark position");
        throw new IOException("Cannot reset to unset mark position");
    }

    public long skip(long p0) {
        boolean var1 = this.q.hasRemaining();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 5]
        }
        return -1L;
        int var6 = this.available();
        long var7 = Math.min(-1L, r5, var6, r1);
        int var8 = this.q.position();
        Buffer var9 = this.q.position(r2);
        return var7;
    }

    public long transferTo(OutputStream p0) {
        long var1 = DesugarInputStream.transferTo(this, p0);
        return var1;
    }
}
