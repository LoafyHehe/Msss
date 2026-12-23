// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.i3.l$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.i3;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import ax.m2.l;

class l$b extends HandlerThread implements Handler$Callback {

    private Handler X;
    private Error Y;
    private RuntimeException Z;
    private l n0;
    private l q;

    public l$b() {
        new HandlerThread("ExoPlayer:PlaceholderSurface");
        return;
    }

    private void b(int p0) {
        Object var1 = a.e(this.q);
        this.q.h(p0);
        SurfaceTexture var3 = this.q.g();
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        new l(this, var3, 0, 0);
        this.n0 = new l(this, var3, 0, 0);
        return;
    }

    private void d() {
        Object var1 = a.e(this.q);
        this.q.i();
        return;
    }

    public l a(int p0) {
        this.start();
        Looper var2 = this.getLooper();
        new Handler(var2, this);
        this.X = new Handler(var2, this);
        new l(new Handler(var2, this));
        this.q = new l(new Handler(var2, this));
        Message var7 = this.X.obtainMessage(1, p0, 0);
        var7.sendToTarget();
        if (this.n0 != null && this.n0 != 0) {
            // jump to target [offset 18]
        }
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 14]
        }
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 10]
        }
        this.wait();
        if (1 == null || 1 == 0) {
            // jump to target [offset 9]
        }
        Thread var22 = Thread.currentThread();
        var22.interrupt();
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 16]
        }
        if (this.Y != null && this.Y != 0) {
            // jump to target [offset 11]
        }
        Object var30 = a.e(this.n0);
        return var30;
        throw var30;
        throw var30;
        throw var30;
    }

    public void c() {
        Object var1 = a.e(this.X);
        boolean var2 = this.X.sendEmptyMessage(2);
        return;
    }

    public boolean handleMessage(Message p0) {
        if (p0.what == 1) {
            // jump to target [offset 28]
        }
        if (p0.what == 2) {
            // jump to target [offset 3]
        }
        return 1;
        this.d();
        boolean var9 = this.quit();
        s.d("PlaceholderSurface", "Failed to release placeholder surface", 2);
        return 1;
        boolean var12 = this.quit();
        throw 2;
        this.b(2.arg1);
        this.notify();
        throw 2.arg1;
        s.d("PlaceholderSurface", "Failed to initialize placeholder surface", 2.arg1);
        this.Y = 2.arg1;
        this.notify();
        throw 2.arg1;
        s.d("PlaceholderSurface", "Failed to initialize placeholder surface", 2.arg1);
        new IllegalStateException(2.arg1);
        this.Z = new IllegalStateException(2.arg1);
        this.notify();
        throw 2.arg1;
        s.d("PlaceholderSurface", "Failed to initialize placeholder surface", 2.arg1);
        this.Z = 2.arg1;
        this.notify();
        return 1;
        throw 2.arg1;
        this.notify();
        throw 2.arg1;
        throw 2.arg1;
    }
}
