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
        if (p2) {
            TextView var1 = FullScreenPlayerActivity.m0(this.Y);
            String var2 = v.n(p0);
            var1.setText(var2);
        }
        long var3 = FullScreenPlayerActivity.v0(this.Y, p0);
        return;
    }

    private void b() {
        MediaControllerCompat var1 = FullScreenPlayerActivity.P(this.Y);
        if (var1 == null) {
            return;
        }
        boolean var2 = FullScreenPlayerActivity.t0(this.Y, true);
        return;
    }

    public boolean onDoubleTap(MotionEvent p0) {
        View var1 = FullScreenPlayerActivity.n0(this.Y);
        int var2 = var1.getWidth();
        if (var2 > 0) {
            float var3 = p0.getX();
            if (Float.compare(var3, ((float) (var2 / 3))) < 0) {
                FullScreenPlayerActivity.o0(this.Y, false);
                return true;
            }
            float var4 = p0.getX();
            if (Float.compare(var4, ((float) ((var2 * 2) / 3))) > 0) {
                FullScreenPlayerActivity.o0(this.Y, true);
            }
        }
        return true;
    }

    public boolean onDoubleTapEvent(MotionEvent p0) {
        return true;
    }

    public boolean onDown(MotionEvent p0) {
        return true;
    }

    public boolean onFling(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        MediaControllerCompat var1 = FullScreenPlayerActivity.P(this.Y);
        if (var1 == null) {
            return false;
        }
        float var2 = Math.abs(p2);
        float var3 = Math.abs(p3);
        if (Float.compare(var2, var3) < 0) {
            return false;
        }
        return true;
    }

    public void onLongPress(MotionEvent p0) {
        MediaControllerCompat var1 = FullScreenPlayerActivity.P(this.Y);
        if (var1 == null) {
            return;
        }
        FullScreenPlayerActivity.w0(this.Y);
        return;
    }

    public boolean onScroll(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        MediaControllerCompat var1 = FullScreenPlayerActivity.P(this.Y);
        if (var1 == null) {
            return false;
        }
        if (p0 != null) {
            if (p1 != null) {
                boolean var2 = FullScreenPlayerActivity.h0(this.Y);
                if (!var2) {
                    float var3 = Math.abs(p2);
                    float var4 = Math.abs(p3);
                    if (Float.compare(var3, var4) < 0) {
                        return false;
                    }
                    float var5 = p0.getX();
                    float var6 = p1.getX();
                    float var7 = Math.abs((var5 - var6));
                    int var8 = FullScreenPlayerActivity.p0(this.Y);
                    if (Float.compare(var7, ((float) var8)) < 0) {
                        return false;
                    }
                    boolean var9 = FullScreenPlayerActivity.q0(this.Y);
                    if (!var9) {
                        return false;
                    }
                    float var10 = p0.getX();
                    this.q = var10;
                    long var11 = FullScreenPlayerActivity.r0(this.Y);
                    this.X = var11;
                    this.b();
                }
                boolean var12 = FullScreenPlayerActivity.h0(this.Y);
                if (!var12) {
                    StringBuilder var13 = new StringBuilder("what case is this : ");
                    var13.append(this.q);
                    var13.append(",");
                    float var14 = p0.getX();
                    var13.append(var14);
                    String var15 = var13.toString();
                    b.e(var15);
                    return true;
                }
                float var16 = p1.getX();
                int var17 = v.f(this.Y, ((int) (var16 - this.q)));
                long var18 = FullScreenPlayerActivity.s0(this.Y);
                if (Long.compare(var18, 0L) < 0) {
                }
                if (Long.compare((this.X + ((((long) var17) * 40000L) / 360L)), 0L) >= 0) {
                    if (Long.compare((this.X + ((((long) var17) * 40000L) / 360L)), 0L) > 0) {
                    }
                }
                if (Float.compare(p2, 0) > 0) {
                }
                this.a(0L, true, true);
                return true;
            }
        }
        return false;
    }

    public boolean onSingleTapConfirmed(MotionEvent p0) {
        return true;
    }

    public boolean onSingleTapUp(MotionEvent p0) {
        return true;
    }
}
