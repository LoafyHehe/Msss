// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.y$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;

final class y$c implements Choreographer$FrameCallback, Handler$Callback {

    private static final y$c o0;
    private final Handler X;
    private final HandlerThread Y;
    private Choreographer Z;
    private int n0;
    public long q;

    static {
        new y$c();
        y$c.o0 = new y$c();
        return;
    }

    private y$c() {
        new Object();
        new Object().q = -9223372036854775807L;
        new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        new Object().Y = new HandlerThread("ExoPlayer:FrameReleaseChoreographer");
        new HandlerThread("ExoPlayer:FrameReleaseChoreographer").start();
        Looper var6 = new HandlerThread("ExoPlayer:FrameReleaseChoreographer").getLooper();
        Handler var7 = l0.z(var6, new Object());
        new Object().X = var7;
        boolean var9 = var7.sendEmptyMessage(1);
        return;
    }

    private void b() {
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 13]
        }
        this.n0 = this.n0;
        if (this.n0 != 1) {
            // jump to target [offset 5]
        }
        this.Z.postFrameCallback(this);
        return;
    }

    private void c() {
        Choreographer var1 = Choreographer.getInstance();
        this.Z = var1;
        return;
        s.i("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", var1);
        return;
    }

    public static y$c d() {
        return y$c.o0;
    }

    private void f() {
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 20]
        }
        this.n0 = this.n0;
        if (this.n0 != null && this.n0 != 0) {
            // jump to target [offset 12]
        }
        this.Z.removeFrameCallback(this);
        this.q = -9223372036854775807L;
        return;
    }

    public void a() {
        boolean var1 = this.X.sendEmptyMessage(2);
        return;
    }

    public void doFrame(long p0) {
        this.q = p0;
        Object var2 = a.e(this.Z);
        var2.postFrameCallbackDelayed(this, 500L, r1);
        return;
    }

    public void e() {
        boolean var1 = this.X.sendEmptyMessage(3);
        return;
    }

    public boolean handleMessage(Message p0) {
        if (p0.what == 1) {
            // jump to target [offset 18]
        }
        if (p0.what == 2) {
            // jump to target [offset 11]
        }
        if (p0.what == 3) {
            // jump to target [offset 4]
        }
        return 0;
        this.f();
        return 1;
        this.b();
        return 1;
        this.c();
        return 1;
    }
}
