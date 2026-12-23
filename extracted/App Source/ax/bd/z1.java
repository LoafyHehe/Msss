// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.z1 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.io.IOException;
import java.util.Map;

public final class z1 implements Runnable {

    public final int X;
    public final Throwable Y;
    public final byte[] Z;
    public final String n0;
    public final Map o0;
    public final y1 q;

    public z1(String p0, y1 p1, int p2, IOException p3, byte[] p4, Map p5) {
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p4;
        this.n0 = p0;
        this.o0 = p5;
        return;
    }

    public final void run() {
        this.q.b(this.n0, this.X, this.Y, this.Z, this.o0);
        return;
    }
}
