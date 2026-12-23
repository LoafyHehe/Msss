// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.j3.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.j3;

import android.graphics.SurfaceTexture;

public final class h implements SurfaceTexture$OnFrameAvailableListener {

    public final i q;

    public h(i p0) {
        new Object();
        new Object().q = p0;
        return;
    }

    public final void onFrameAvailable(SurfaceTexture p0) {
        i.b(this.q, p0);
        return;
    }
}
