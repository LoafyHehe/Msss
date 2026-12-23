// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        if (p0 <= r0) {
            // jump to target [offset 8]
        }
        if (p0 >= p1) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean b(int p0) {
        boolean var1 = this.a(p0, 90);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 13]
        }
        boolean var5 = this.a(p0, 270);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    private boolean c(int p0) {
        boolean var1 = this.a(p0, 0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 12]
        }
        boolean var5 = this.a(p0, 180);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public void d() {
        Resources var1 = this.a.getResources();
        Configuration var2 = var1.getConfiguration();
        if (var2.orientation != 2) {
            // jump to target [offset 8]
        }
        this.a.setRequestedOrientation(7);
        this.a.setRequestedOrientation(6);
        ContentResolver var8 = this.a.getContentResolver();
        int var9 = Settings$System.getInt(var8, "accelerometer_rotation", 0);
        if (var9 != 1) {
            // jump to target [offset 5]
        }
        this.e(1);
        return;
    }

    public void e(boolean p0) {
        this.c = p0;
        this.enable();
        return;
    }

    public void onOrientationChanged(int p0) {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 8]
        }
        boolean var4 = this.b(p0);
        if (var4 != null && var4 != 0) {
            // jump to target [offset 12]
        }
        if (this.c != null && this.c != 0) {
            // jump to target [offset 23]
        }
        boolean var11 = this.c(p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 17]
        }
        VideoPlayerActivity$x$a var15 = new VideoPlayerActivity$x$a(this);
        boolean var16 = this.b.postDelayed(var15, 2000L, r2);
        this.disable();
        return;
    }
}
