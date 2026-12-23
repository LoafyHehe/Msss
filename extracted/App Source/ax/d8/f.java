// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d8.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d8;

import ax.b8.b;
import java.io.OutputStream;

public class f extends OutputStream {

    private final b X;
    private long Y;
    private long Z;
    private final OutputStream q;

    public f(OutputStream p0, b p1, long p2) {
        new OutputStream();
        new OutputStream().q = p0;
        new OutputStream().X = p1;
        new OutputStream().Y = p2;
        return;
    }

    public void close() {
        this.q.close();
        super.close();
        return;
    }

    public void flush() {
        this.q.flush();
        super.flush();
        return;
    }

    public void write(int p0) {
        this.q.write(p0);
        this.Z = this.Z;
        this.X.a(this.Z, r1, this.Y, r3);
        return;
    }

    public void write(byte[] p0) {
        this.q.write(p0);
        this.Z = this.Z;
        this.X.a(this.Z, r1, this.Y, r3);
        return;
    }

    public void write(byte[] p0, int p1, int p2) {
        this.q.write(p0, p1, p2);
        if (p2 >= p1) {
            // jump to target [offset 7]
        }
        this.Z = this.Z;
        this.Z = this.Z;
        this.X.a(this.Z, r1, this.Y, p2);
        return;
    }
}
