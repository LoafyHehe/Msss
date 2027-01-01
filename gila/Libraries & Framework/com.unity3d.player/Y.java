// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.Y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.os.Message;

public final class Y implements Handler$Callback {

    public final a0 a;

    public Y(a0 p0) {
        this.a = p0;
        super();
        return;
    }

    public final boolean handleMessage(Message p0) {
        if (p0.what != 2269) {
            return false;
        }
        if (p0.obj == Z.h) {
            this.a.g = (this.a.g - 1);
            this.a.a.executeMainThreadJobs();
            if (!this.a.d) {
                return true;
            }
            boolean var1 = this.a.a.getHaveAndroidWindowSupport();
            if (var1) {
                if (!this.a.e) {
                    return true;
                }
            }
            if (this.a.j >= 0) {
                if (this.a.j == 0) {
                    boolean var2 = this.a.a.getSplashEnabled();
                    if (var2) {
                        this.a.a.disableStaticSplashScreen();
                    }
                    boolean var3 = this.a.a.shouldReportFullyDrawn();
                    if (var3) {
                        this.a.a.reportFullyDrawn();
                    }
                }
                this.a.j = (this.a.j - 1);
            }
            boolean var4 = this.a.a.isFinishing();
            if (var4) { break; }
            boolean var5 = this.a.a.nativeRender();
            if (var5) { break; }
            this.a.a.finish();
        } else {
            if (p0.obj == Z.c) {
                Looper var6 = Looper.myLooper();
                var6.quit();
            } else {
                if (p0.obj == Z.b) {
                    this.a.d = true;
                } else {
                    if (p0.obj == Z.a) {
                        this.a.d = false;
                    } else {
                        if (p0.obj == Z.d) {
                            this.a.e = false;
                        } else {
                            if (p0.obj == Z.e) {
                                this.a.e = true;
                                if (this.a.f != 3) { break; }
                                boolean var7 = this.a.a.getHaveAndroidWindowSupport();
                                if (!var7) { break; }
                                if (!this.a.e) { break; }
                                this.a.a.nativeFocusChanged(true);
                                this.a.f = 1;
                            } else {
                                if (p0.obj != Z.f) { break; }
                                if (this.a.f != 1) { break; }
                                this.a.a.nativeFocusChanged(false);
                                this.a.f = 2;
                                if (p0.obj != Z.g) { break; }
                                this.a.f = 3;
                                boolean var8 = this.a.a.getHaveAndroidWindowSupport();
                                if (!var8) { continue; }
                                if (!this.a.e) { break; }
                                continue;
                                if (p0.obj != Z.i) { break; }
                                this.a.a.nativeOrientationChanged(this.a.h, this.a.i);
                            }
                        }
                    }
                }
            }
        }
        if (this.a.d) {
            if (this.a.g <= 0) {
                Message var9 = Message.obtain(this.a.c, 2269, Z.h);
                var9.sendToTarget();
                this.a.g = (this.a.g + 1);
            }
        }
        return true;
    }
}
