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
        if (var1) {
            return false;
        }
        boolean var2 = this.q.onTouchEvent(p1);
        boolean var3 = this.X.onTouchEvent(p1);
        if (!var3) {
            if (!var2) { break; }
        }
        boolean var4 = this.Y.g(p1);
        boolean var5 = VideoPlayerActivity.p0(this.Z);
        if (var5) {
            int var6 = p1.getAction();
            if (var6 == 1) {
                float var7 = VideoPlayerActivity.r0(this.Z);
                if (Float.compare(var7, 1065353216) <= 0) {
                    VideoPlayerActivity.s0(this.Z);
                }
            }
            return true;
        }
        boolean var8 = VideoPlayerActivity.t0(this.Z);
        if (var8) {
            int var9 = p1.getAction();
            if (var9 == 1) {
                VideoPlayerActivity.u0(this.Z);
            }
            return true;
        }
        boolean var10 = VideoPlayerActivity.v0(this.Z);
        if (var10) {
            int var11 = p1.getAction();
            if (var11 == 1) {
                VideoPlayerActivity.w0(this.Z);
            }
            return true;
        }
        boolean var12 = VideoPlayerActivity.x0(this.Z);
        if (var12) {
            int var13 = p1.getAction();
            if (var13 == 1) {
                VideoPlayerActivity.y0(this.Z);
            }
            return true;
        }
        boolean var14 = VideoPlayerActivity.z0(this.Z);
        if (var14) {
            int var15 = p1.getAction();
            if (var15 == 1) {
                VideoPlayerActivity.A0(this.Z);
            }
            return true;
        }
        return true;
    }
}
