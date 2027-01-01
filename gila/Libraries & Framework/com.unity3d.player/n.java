// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.n (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.media.ImageReader;

public final class n implements ImageReader$OnImageAvailableListener {

    public final q a;

    public n(q p0) {
        this.a = p0;
        super();
        return;
    }

    public final void onImageAvailable(ImageReader p0) {
        boolean var1 = q.D.tryAcquire();
        if (var1) {
            Image var2 = p0.acquireNextImage();
            if (var2 != null) {
                Image$Plane[] var3 = var2.getPlanes();
                int var4 = var2.getFormat();
                if (var4 == 35) {
                    if (var3 != null) {
                        if (var3.length == 3) {
                            ByteBuffer var5 = var3[0].getBuffer();
                            ByteBuffer var6 = var3[1].getBuffer();
                            ByteBuffer var7 = var3[2].getBuffer();
                            int var8 = var3[0].getRowStride();
                            int var9 = var3[1].getRowStride();
                            int var10 = var3[1].getPixelStride();
                            this.a.a.a(var5, var6, var7, var8, var9, var10);
                        } else {
                            t.Log(6, "Camera2: Wrong image format.");
                        }
                    }
                }
                if (this.a.p != null) {
                    this.a.p.close();
                }
                this.a.p = var2;
            }
            q.D.release();
        }
        return;
    }
}
