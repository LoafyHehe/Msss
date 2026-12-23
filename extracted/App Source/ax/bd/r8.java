// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.bd.r8 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.bd;

import java.util.ArrayList;
import java.util.Map;

public final class r8 implements y1 {

    public final ArrayList X;
    public final b9 Y;
    public final String q;

    public r8(b9 p0, String p1, ArrayList p2) {
        super();
        this.q = p1;
        this.X = p2;
        this.Y = p0;
        return;
    }

    public final void b(String p0, int p1, Throwable p2, byte[] p3, Map p4) {
        this.Y.x(true, p1, p2, p3, this.q, this.X);
        return;
    }
}
