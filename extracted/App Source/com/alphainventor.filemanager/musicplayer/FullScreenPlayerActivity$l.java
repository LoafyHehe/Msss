// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.musicplayer.FullScreenPlayerActivity$l (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.musicplayer;

import android.view.MotionEvent;

class FullScreenPlayerActivity$l extends GestureDetector$SimpleOnGestureListener {

    private long X;
    final FullScreenPlayerActivity Y;
    private float q;

    public FullScreenPlayerActivity$l(FullScreenPlayerActivity p0) {
        this.Y = p0;
        super();
        return;
    }

    private void a(long p0, boolean p1, boolean p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 15]
        }
        TextView var4 = FullScreenPlayerActivity.m0(this.Y);
        String var5 = v.n(p0, r2);
        var4.setText(var5);
        long var7 = FullScreenPlayerActivity.v0(this.Y, p0, r2);
        return;
    }

    private void b() {
        MediaControllerCompat var1 = FullScreenPlayerActivity.P(this.Y);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        boolean var6 = FullScreenPlayerActivity.t0(this.Y, 1);
        return;
    }

    public boolean onDoubleTap(MotionEvent p0) {
        View var1 = FullScreenPlayerActivity.n0(this.Y);
        int var2 = var1.getWidth();
        if (var2 <= 0) {
            // jump to target [offset 38]
        }
        float var6 = p0.getX();
        if (r2 >= 0) {
            // jump to target [offset 9]
        }
        FullScreenPlayerActivity.o0(this.Y, 0);
        return 1;
        float var12 = this.Y.getX();
        if (var12 <= 0) {
            // jump to target [offset 7]
        }
        FullScreenPlayerActivity.o0(this.Y, 1);
        return 1;
    }

    public boolean onDoubleTapEvent(MotionEvent p0) {
        return 1;
    }

    public boolean onDown(MotionEvent p0) {
        return 1;
    }

    public boolean onFling(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        MediaControllerCompat var1 = FullScreenPlayerActivity.P(this.Y);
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
        MediaControllerCompat var1 = FullScreenPlayerActivity.P(this.Y);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        FullScreenPlayerActivity.w0(this.Y);
        return;
    }

    public boolean onScroll(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        MediaControllerCompat var1 = FullScreenPlayerActivity.P(this.Y);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (p0 == null || p0 == 0) {
            // jump to target [offset 179]
        }
        if (p1 != null && p1 != 0) {
            // jump to target [offset 4]
        }
        boolean var12 = FullScreenPlayerActivity.h0(this.Y);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 66]
        }
        float var16 = Math.abs(p2);
        float var17 = Math.abs(p3);
        if (var17 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        float var22 = p0.getX();
        float var23 = p1.getX();
        float var24 = Math.abs(var22);
        int var25 = FullScreenPlayerActivity.p0(this.Y);
        if (var24 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var30 = FullScreenPlayerActivity.q0(this.Y);
        if (var30 != null && var30 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        float var35 = p0.getX();
        this.q = var35;
        long var37 = FullScreenPlayerActivity.r0(this.Y);
        this.X = var37;
        this.b();
        boolean var40 = FullScreenPlayerActivity.h0(this.Y);
        if (var40 != null && var40 != 0) {
            // jump to target [offset 34]
        }
        StringBuilder var44 = new StringBuilder("what case is this : ");
        StringBuilder var45 = var44.append(this.q);
        StringBuilder var46 = var44.append(",");
        float var47 = p0.getX();
        StringBuilder var48 = var44.append(var47);
        String var49 = var44.toString();
        b.e(var49);
        return 1;
        float var52 = var44.getX();
        int var53 = v.f(this.Y, var52);
        long var54 = FullScreenPlayerActivity.s0(this.Y);
        if (var40 >= 0) {
            // jump to target [offset 3]
        }
        if (var40 >= 0) {
            // jump to target [offset 4]
        }
        if (var40 <= 0) {
            // jump to target [offset 3]
        }
        if (0 <= 0) {
            // jump to target [offset 3]
        }
        this.a(0L, r3, 1, 1);
        return 1;
        return 1;
    }

    public boolean onSingleTapConfirmed(MotionEvent p0) {
        return 1;
    }

    public boolean onSingleTapUp(MotionEvent p0) {
        return 1;
    }
}
