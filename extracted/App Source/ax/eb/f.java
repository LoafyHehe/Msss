// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.eb.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.eb;

import java.io.InputStream;
import java.io.OutputStream;

public class f extends InputStream implements InputStreamRetargetInterface {

    private static final String Y = "f";
    private long X;
    private e q;

    public f(e p0) {
        new InputStream();
        new InputStream().X = 0L;
        boolean var3 = p0.isDirectory();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 5]
        }
        new InputStream().q = p0;
        return;
        a.j("UsbFileInputStream cannot be created on directory!");
        throw 0;
    }

    public int available() {
        int var1 = Log.d(f.Y, "available");
        return 0;
    }

    public void close() {
        return;
    }

    public int read() {
        long var1 = this.q.getLength();
        if (r4 < 0) {
            // jump to target [offset 4]
        }
        return -1;
        ByteBuffer var6 = ByteBuffer.allocate(512);
        Buffer var7 = var6.limit(1);
        this.q.g(this.X, r3, var6);
        this.X = this.X;
        Buffer var10 = var6.flip();
        byte var11 = var6.get();
        return var11;
    }

    public int read(byte[] p0) {
        long var1 = this.q.getLength();
        if (r4 < 0) {
            // jump to target [offset 4]
        }
        return -1;
        long var6 = this.q.getLength();
        long var7 = Math.min(var1, r3, var6, r1);
        ByteBuffer var8 = ByteBuffer.wrap(-1);
        Buffer var9 = var8.limit(var1);
        this.q.g(this.X, r5, var8);
        this.X = this.X;
        return var1;
    }

    public int read(byte[] p0, int p1, int p2) {
        long var1 = this.q.getLength();
        if (r4 < 0) {
            // jump to target [offset 4]
        }
        return -1;
        long var6 = this.q.getLength();
        long var7 = Math.min(var1, r3, var6, r1);
        ByteBuffer var8 = ByteBuffer.wrap(-1);
        Buffer var9 = var8.position(p1);
        Buffer var10 = var8.limit(p1);
        this.q.g(this.X, r3, var8);
        this.X = this.X;
        return p2;
    }

    public long skip(long p0) {
        long var1 = this.q.getLength();
        long var2 = Math.min(p0, r6, var1, r1);
        this.X = this.X;
        return var2;
    }

    public long transferTo(OutputStream p0) {
        long var1 = DesugarInputStream.transferTo(this, p0);
        return var1;
    }
}
