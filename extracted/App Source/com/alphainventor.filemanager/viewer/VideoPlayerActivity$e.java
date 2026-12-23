// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (!var1) {
            boolean var2 = VideoPlayerActivity.z0(this.n0);
            if (var2) {
            } else {
                boolean var3 = VideoPlayerActivity.p0(this.n0);
                if (!var3) {
                    return false;
                }
                float var4 = p0.getFocusX();
                float var5 = p0.getFocusY();
                float var6 = p0.getScaleFactor();
                float var7 = p0.getFocusX();
                float var8 = p0.getFocusY();
                VideoPlayerActivity.V1(this.n0, var6, var7, var8, (this.Y - var4), (this.Z - var5));
                float var9 = p0.getFocusX();
                this.Y = var9;
                float var10 = p0.getFocusY();
                this.Z = var10;
                return true;
            }
        }
        return false;
    }

    public boolean onScaleBegin(ScaleGestureDetector p0) {
        boolean var1 = VideoPlayerActivity.U1(this.n0);
        if (!var1) {
            boolean var2 = VideoPlayerActivity.z0(this.n0);
            if (var2) {
            } else {
                boolean var3 = n.w(this.n0);
                if (!var3) {
                    return false;
                }
                float var4 = p0.getFocusX();
                this.q = var4;
                float var5 = p0.getFocusY();
                this.X = var5;
                float var6 = p0.getFocusX();
                this.Y = var6;
                float var7 = p0.getFocusY();
                this.Z = var7;
                boolean var8 = VideoPlayerActivity.W1(this.n0, true);
                boolean var9 = VideoPlayerActivity.p0(this.n0);
                if (!var9) {
                    VideoPlayerActivity.X1(this.n0);
                }
                return true;
            }
        }
        return false;
    }

    public void onScaleEnd(ScaleGestureDetector p0) {
        boolean var1 = VideoPlayerActivity.U1(this.n0);
        if (!var1) {
            boolean var2 = VideoPlayerActivity.z0(this.n0);
            if (var2) {
            } else {
                boolean var3 = VideoPlayerActivity.W1(this.n0, false);
                this.q = 0;
                this.X = 0;
                this.Y = 0;
                this.Z = 0;
            }
        }
        return;
    }
}
