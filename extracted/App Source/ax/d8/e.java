// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d8.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d8;

import ax.b8.b;
import java.io.InputStream;
import java.io.OutputStream;

public class e extends InputStream implements InputStreamRetargetInterface {

    private final b X;
    private long Y;
    private long Z;
    private final InputStream q;

    public e(InputStream p0, b p1, long p2) {
        new InputStream();
        new InputStream().q = p0;
        new InputStream().X = p1;
        new InputStream().Y = p2;
        return;
    }

    public void close() {
        this.q.close();
        return;
    }

    public int read() {
        int var1 = this.q.read();
        this.Z = this.Z;
        this.X.a(this.Z, r2, this.Y, r5);
        return var1;
    }

    public int read(byte[] p0, int p1, int p2) {
        int var1 = this.q.read(p0, p1, p2);
        this.Z = this.Z;
        this.X.a(this.Z, p2, this.Y, r2);
        return var1;
    }

    public long transferTo(OutputStream p0) {
        long var1 = DesugarInputStream.transferTo(this, p0);
        return var1;
    }
}
