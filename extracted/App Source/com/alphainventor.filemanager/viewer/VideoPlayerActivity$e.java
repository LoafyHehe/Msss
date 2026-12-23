// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.view.ScaleGestureDetector;

class VideoPlayerActivity$e extends ScaleGestureDetector$SimpleOnScaleGestureListener {

    float X;
    float Y;
    float Z;
    final VideoPlayerActivity n0;
    float q;

    public VideoPlayerActivity$e(VideoPlayerActivity p0) {
        this.n0 = p0;
        super();
        return;
    }

    public boolean onScale(ScaleGestureDetector p0) {
        boolean var1 = VideoPlayerActivity.U1(this.n0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 67]
        }
        boolean var5 = VideoPlayerActivity.z0(this.n0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        boolean var9 = VideoPlayerActivity.p0(this.n0);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        float var14 = p0.getFocusX();
        float var15 = p0.getFocusY();
        float var16 = p0.getScaleFactor();
        float var17 = p0.getFocusX();
        float var18 = p0.getFocusY();
        VideoPlayerActivity.V1(this.n0, var16, var17, var18, r6, r7);
        float var20 = p0.getFocusX();
        this.Y = var20;
        float var22 = p0.getFocusY();
        this.Z = var22;
        return 1;
        return var15;
    }

    public boolean onScaleBegin(ScaleGestureDetector p0) {
        boolean var1 = VideoPlayerActivity.U1(this.n0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 64]
        }
        boolean var5 = VideoPlayerActivity.z0(this.n0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        boolean var9 = n.w(this.n0);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        float var14 = p0.getFocusX();
        this.q = var14;
        float var16 = p0.getFocusY();
        this.X = var16;
        float var18 = p0.getFocusX();
        this.Y = var18;
        float var20 = p0.getFocusY();
        this.Z = var20;
        boolean var22 = VideoPlayerActivity.W1(this.n0, 1);
        boolean var23 = VideoPlayerActivity.p0(this.n0);
        if (var23 != null && var23 != 0) {
            // jump to target [offset 7]
        }
        VideoPlayerActivity.X1(this.n0);
        return 1;
        return 0;
    }

    public void onScaleEnd(ScaleGestureDetector p0) {
        boolean var1 = VideoPlayerActivity.U1(this.n0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 26]
        }
        boolean var5 = VideoPlayerActivity.z0(this.n0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        boolean var9 = VideoPlayerActivity.W1(this.n0, 0);
        this.q = 0;
        this.X = 0;
        this.Y = 0;
        this.Z = 0;
        return;
    }
}
