// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$s (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;

class VideoPlayerActivity$s implements View$OnTouchListener {

    final GestureDetector X;
    final a Y;
    final VideoPlayerActivity Z;
    final ScaleGestureDetector q;

    public VideoPlayerActivity$s(VideoPlayerActivity p0, ScaleGestureDetector p1, GestureDetector p2, a p3) {
        this.q = p1;
        this.X = p2;
        this.Y = p3;
        this.Z = p0;
        super();
        return;
    }

    public boolean onTouch(View p0, MotionEvent p1) {
        boolean var1 = VideoPlayerActivity.Z1(this.Z);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = this.q.onTouchEvent(p1);
        boolean var7 = this.X.onTouchEvent(p1);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 4]
        }
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        boolean var14 = this.Y.g(p1);
        boolean var15 = VideoPlayerActivity.p0(this.Z);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 26]
        }
        int var19 = p1.getAction();
        if (var19 != 1) {
            // jump to target [offset 19]
        }
        float var23 = VideoPlayerActivity.r0(this.Z);
        if (var23 > 0) {
            // jump to target [offset 7]
        }
        VideoPlayerActivity.s0(this.Z);
        return 1;
        boolean var29 = VideoPlayerActivity.t0(this.Z);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 14]
        }
        int var33 = 1065353216.getAction();
        if (var33 != 1) {
            // jump to target [offset 7]
        }
        VideoPlayerActivity.u0(this.Z);
        return 1;
        boolean var39 = VideoPlayerActivity.v0(this.Z);
        if (var39 == null || var39 == 0) {
            // jump to target [offset 14]
        }
        int var43 = 1065353216.getAction();
        if (var43 != 1) {
            // jump to target [offset 7]
        }
        VideoPlayerActivity.w0(this.Z);
        return 1;
        boolean var49 = VideoPlayerActivity.x0(this.Z);
        if (var49 == null || var49 == 0) {
            // jump to target [offset 14]
        }
        int var53 = 1065353216.getAction();
        if (var53 != 1) {
            // jump to target [offset 7]
        }
        VideoPlayerActivity.y0(this.Z);
        return 1;
        boolean var59 = VideoPlayerActivity.z0(this.Z);
        if (var59 == null || var59 == 0) {
            // jump to target [offset 14]
        }
        int var63 = 1065353216.getAction();
        if (var63 != 1) {
            // jump to target [offset 7]
        }
        VideoPlayerActivity.A0(this.Z);
        return 1;
        return 1;
    }
}
