// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$x (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.app.Activity;
import android.os.Handler;
import android.view.OrientationEventListener;

class VideoPlayerActivity$x extends OrientationEventListener {

    Activity a;
    Handler b;
    boolean c;

    public VideoPlayerActivity$x(Activity p0, Handler p1) {
        super(p0);
        this.b = p1;
        this.a = p0;
        return;
    }

    private boolean a(int p0, int p1) {
        if (p0 > (r0 + p1)) {
            if (p0 < (p1 + p1)) {
                return true;
            }
        }
        return false;
    }

    private boolean b(int p0) {
        boolean var1 = this.a(p0, 90);
        if (!var1) {
            boolean var2 = this.a(p0, 270);
            if (var2) {
            } else {
                return false;
            }
        }
        return true;
    }

    private boolean c(int p0) {
        boolean var1 = this.a(p0, 0);
        if (!var1) {
            boolean var2 = this.a(p0, 180);
            if (var2) {
            } else {
                return false;
            }
        }
        return true;
    }

    public void d() {
        Resources var1 = this.a.getResources();
        Configuration var2 = var1.getConfiguration();
        if (var2.orientation == 2) {
            this.a.setRequestedOrientation(7);
        } else {
            this.a.setRequestedOrientation(6);
        }
        ContentResolver var3 = this.a.getContentResolver();
        int var4 = Settings$System.getInt(var3, "accelerometer_rotation", 0);
        if (var4 == 1) {
            this.e(true);
        }
        return;
    }

    public void e(boolean p0) {
        this.c = p0;
        this.enable();
        return;
    }

    public void onOrientationChanged(int p0) {
        if (this.c) {
            boolean var1 = this.b(p0);
            if (var1) { break; }
        }
        if (!this.c) {
            boolean var2 = this.c(p0);
            if (var2) {
                VideoPlayerActivity$x$a var3 = new VideoPlayerActivity$x$a(this);
                boolean var4 = this.b.postDelayed(var3, 2000L, r2);
                this.disable();
            }
        }
        return;
    }
}
