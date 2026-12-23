// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l9.i (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l9;

import java.io.Closeable;
import java.io.InputStream;

public class i implements Closeable {

    private final InputStream X;
    private final String Y;
    private boolean Z;
    private final Object q;

    public i(Object p0, InputStream p1, String p2) {
        new Object();
        new Object().q = p0;
        new Object().X = p1;
        new Object().Y = p2;
        new Object().Z = 0;
        return;
    }

    private void a() {
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 3]
        }
        return;
        d.u("This downloader is already closed.");
        return;
    }

    public InputStream b() {
        this.a();
        return this.X;
    }

    public void close() {
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 10]
        }
        c.b(this.X);
        this.Z = 1;
        return;
    }
}
