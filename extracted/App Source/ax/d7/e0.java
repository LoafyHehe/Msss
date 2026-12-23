// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.e0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.support.v4.media.session.MediaControllerCompat;
import ax.n.e;

public final class e0 implements Runnable {

    public final MediaControllerCompat X;
    public final e Y;
    public final String Z;
    public final int q;

    public e0(int p0, MediaControllerCompat p1, e p2, String p3) {
        super();
        this.q = p0;
        this.X = p1;
        this.Y = p2;
        this.Z = p3;
        return;
    }

    public final void run() {
        q1.a(this.q, this.X, this.Y, this.Z);
        return;
    }
}
