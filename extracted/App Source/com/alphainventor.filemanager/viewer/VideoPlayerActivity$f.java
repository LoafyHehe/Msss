// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.view.MotionEvent;

class VideoPlayerActivity$f extends GestureDetector$SimpleOnGestureListener {

    float X;
    long Y;
    float Z;
    float n0;
    final VideoPlayerActivity o0;
    float q;

    public VideoPlayerActivity$f(VideoPlayerActivity p0) {
        this.o0 = p0;
        super();
        return;
    }

    private void a() {
        this.n0 = 0;
        this.Z = 0;
        return;
    }

    public boolean onDoubleTap(MotionEvent p0) {
        VideoPlayerActivity.Y1(this.o0);
        ExoPlayer var2 = VideoPlayerActivity.B1(this.o0);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        PlayerView var7 = VideoPlayerActivity.f0(this.o0);
        int var8 = var7.getWidth();
        if (var8 <= 0) {
            // jump to target [offset 55]
        }
        float var12 = p0.getX();
        if (r5 >= 0) {
            // jump to target [offset 17]
        }
        boolean var16 = n.t(this.o0);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        VideoPlayerActivity.a2(this.o0, 0);
        return 1;
        float var23 = this.o0.getX();
        if (var23 <= 0) {
            // jump to target [offset 17]
        }
        boolean var27 = n.t(this.o0);
        if (var27 != null && var27 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        VideoPlayerActivity.a2(this.o0, 1);
        return 1;
        ExoPlayer var34 = VideoPlayerActivity.B1(this.o0);
        int var35 = var34.j();
        if (var35 == 2) {
            // jump to target [offset 14]
        }
        if (var35 != 3) {
            // jump to target [offset 3]
        }
        if (var35 != 4) {
            // jump to target [offset 13]
        }
        VideoPlayerActivity.c2(this.o0);
        VideoPlayerActivity.b2(this.o0);
        return 1;
    }

    public boolean onDoubleTapEvent(MotionEvent p0) {
        return 1;
    }

    public boolean onDown(MotionEvent p0) {
        return 1;
    }

    public boolean onFling(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        ExoPlayer var1 = VideoPlayerActivity.B1(this.o0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        float var6 = Math.abs(p2);
        float var7 = Math.abs(p3);
        if (var6 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public void onLongPress(MotionEvent p0) {
        boolean var1 = VideoPlayerActivity.p0(this.o0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        boolean var5 = VideoPlayerActivity.z0(this.o0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        boolean var9 = n.r(this.o0);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        return;
        VideoPlayerActivity.Z(this.o0);
        return;
    }

    public boolean onScroll(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        ExoPlayer var1 = VideoPlayerActivity.B1(this.o0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 509]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 4]
        }
        VideoPlayerActivity.Y1(this.o0);
        boolean var13 = VideoPlayerActivity.p0(this.o0);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 19]
        }
        boolean var17 = VideoPlayerActivity.d2(this.o0);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 12]
        }
        float var21 = VideoPlayerActivity.r0(this.o0);
        boolean var22 = VideoPlayerActivity.e2(this.o0, var21, p2, p3);
        return 1;
        return 0;
        boolean var25 = VideoPlayerActivity.z0(this.o0);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 6]
        }
        this.a();
        return 0;
        boolean var31 = VideoPlayerActivity.U1(this.o0);
        if (var31 != null && var31 != 0) {
            // jump to target [offset 279]
        }
        int var35 = var21.getPointerCount();
        if (var35 <= 1) {
            // jump to target [offset 21]
        }
        int var39 = var21.getPointerCount();
        if (var39 != 2) {
            // jump to target [offset 14]
        }
        float var43 = this.o0.getX();
        this.Z = var43;
        float var45 = var21.getX();
        this.n0 = var45;
        return 0;
        float var48 = Math.abs(var39);
        float var49 = Math.abs(p3);
        if (var49 >= 0) {
            // jump to target [offset 184]
        }
        float var53 = var45.getY();
        float var54 = var21.getY();
        float var55 = Math.abs(var53);
        int var56 = VideoPlayerActivity.f2(this.o0);
        if (var55 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        View var61 = VideoPlayerActivity.g2(this.o0);
        int var62 = var61.getHeight();
        int var63 = VideoPlayerActivity.h2(this.o0);
        if (var62 >= var63) {
            // jump to target [offset 7]
        }
        int var67 = VideoPlayerActivity.h2(this.o0);
        View var68 = VideoPlayerActivity.g2(this.o0);
        int var69 = var68.getHeight();
        int var70 = VideoPlayerActivity.i2(this.o0);
        if (var69 >= var70) {
            // jump to target [offset 7]
        }
        int var74 = VideoPlayerActivity.i2(this.o0);
        View var75 = VideoPlayerActivity.g2(this.o0);
        int var76 = var75.getHeight();
        float var77 = var45.getY();
        if (var77 < 0) {
            // jump to target [offset 87]
        }
        float var81 = var45.getY();
        View var82 = VideoPlayerActivity.g2(this.o0);
        int var83 = var82.getHeight();
        if (var76 <= 0) {
            // jump to target [offset 3]
        }
        float var87 = var45.getY();
        this.X = var87;
        PlayerView var89 = VideoPlayerActivity.f0(this.o0);
        if (var89 == null || var89 == 0) {
            // jump to target [offset 37]
        }
        float var93 = var45.getX();
        PlayerView var94 = VideoPlayerActivity.f0(this.o0);
        int var95 = var94.getWidth();
        if (var93 >= 0) {
            // jump to target [offset 17]
        }
        boolean var99 = n.p(this.o0);
        if (var99 != null && var99 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        VideoPlayerActivity.j2(this.o0);
        boolean var105 = n.v(this.o0);
        if (var105 != null && var105 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        VideoPlayerActivity.U(this.o0);
        return 0;
        float var112 = var45.getX();
        float var113 = var21.getX();
        float var114 = Math.abs(var112);
        int var115 = VideoPlayerActivity.V(this.o0);
        if (var114 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        float var120 = var45.getX();
        // ... (107 additional opcodes)
    }

    public boolean onSingleTapConfirmed(MotionEvent p0) {
        VideoPlayerActivity.Y1(this.o0);
        VideoPlayerActivity.c2(this.o0);
        return 1;
    }

    public boolean onSingleTapUp(MotionEvent p0) {
        return 1;
    }
}
