// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.a.B (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player.a;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.View;

public final class B extends View {

    public Bitmap a;
    public final C b;

    public B(C p0, Context p1) {
        this.b = p0;
        super(p1);
        return;
    }

    public final void a(SurfaceView p0) {
        int var1 = p0.getWidth();
        int var2 = p0.getHeight();
        Bitmap var3 = Bitmap.createBitmap(var1, var2, Bitmap$Config.ARGB_8888);
        this.a = var3;
        HandlerThread var4 = new HandlerThread("PlaceHolderView");
        var4.start();
        Semaphore var5 = new Semaphore(0);
        A var6 = new A(this, var5);
        Looper var7 = var4.getLooper();
        Handler var8 = new Handler(var7);
        PixelCopy.request(p0, this.a, var6, var8);
        boolean var9 = var5.tryAcquire(2000L, TimeUnit.MILLISECONDS);
        if (!var9) {
            t.Log(5, "Timeout while copying surface view.");
            String var11 = var10.getMessage();
            t.Log(6, var11);
        }
        boolean var12 = var4.quitSafely();
        return;
    }
}
