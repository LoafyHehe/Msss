// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.t (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;
import androidx.media3.decoder.b;

public final class t extends GLSurfaceView implements u {

    public static final int n0;
    private final t$a q;

    public t(Context p0) {
        new t(p0, 0);
        return;
    }

    public t(Context p0, AttributeSet p1) {
        new GLSurfaceView(p0, p1);
        new t$a(new GLSurfaceView(p0, p1));
        new GLSurfaceView(p0, p1).q = new t$a(new GLSurfaceView(p0, p1));
        new GLSurfaceView(p0, p1).setPreserveEGLContextOnPause(1);
        new GLSurfaceView(p0, p1).setEGLContextClientVersion(2);
        new GLSurfaceView(p0, p1).setRenderer(new t$a(new GLSurfaceView(p0, p1)));
        new GLSurfaceView(p0, p1).setRenderMode(0);
        return;
    }

    @Deprecated
    public u getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    public void setOutputBuffer(b p0) {
        this.q.a(p0);
        return;
    }
}
