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
        ExoPlayer var1 = VideoPlayerActivity.B1(this.o0);
        if (var1 == null) {
            return false;
        }
        PlayerView var2 = VideoPlayerActivity.f0(this.o0);
        int var3 = var2.getWidth();
        if (var3 > 0) {
            float var4 = p0.getX();
            if (Float.compare(var4, ((float) (var3 / 3))) < 0) {
                boolean var5 = n.t(this.o0);
                if (!var5) {
                    return false;
                }
                VideoPlayerActivity.a2(this.o0, false);
                return true;
            }
            float var6 = p0.getX();
            if (Float.compare(var6, ((float) ((var3 * 2) / 3))) > 0) {
                boolean var7 = n.t(this.o0);
                if (!var7) {
                    return false;
                }
                VideoPlayerActivity.a2(this.o0, true);
                return true;
            }
        }
        ExoPlayer var8 = VideoPlayerActivity.B1(this.o0);
        int var9 = var8.j();
        if (var9 != 2) {
            if (var9 != 3) {
                if (var9 != 4) { break; }
                VideoPlayerActivity.c2(this.o0);
            }
        }
        VideoPlayerActivity.b2(this.o0);
        return true;
    }

    public boolean onDoubleTapEvent(MotionEvent p0) {
        return true;
    }

    public boolean onDown(MotionEvent p0) {
        return true;
    }

    public boolean onFling(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        ExoPlayer var1 = VideoPlayerActivity.B1(this.o0);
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
        boolean var1 = VideoPlayerActivity.p0(this.o0);
        if (!(var1)) {
            boolean var2 = VideoPlayerActivity.z0(this.o0);
            if (!(var2)) {
                boolean var3 = n.r(this.o0);
                if (var3) { break; }
            }
        }
        return;
        VideoPlayerActivity.Z(this.o0);
        return;
    }

    public boolean onScroll(MotionEvent p0, MotionEvent p1, float p2, float p3) {
        ExoPlayer var1 = VideoPlayerActivity.B1(this.o0);
        if (var1 == null) {
            return false;
        }
        if (p0 != null) {
            if (p1 != null) {
                VideoPlayerActivity.Y1(this.o0);
                boolean var2 = VideoPlayerActivity.p0(this.o0);
                if (var2) {
                    boolean var3 = VideoPlayerActivity.d2(this.o0);
                    if (!var3) {
                        float var4 = VideoPlayerActivity.r0(this.o0);
                        boolean var5 = VideoPlayerActivity.e2(this.o0, var4, p2, p3);
                        return true;
                    }
                    return false;
                }
                boolean var6 = VideoPlayerActivity.z0(this.o0);
                if (var6) {
                    this.a();
                    return false;
                }
                boolean var7 = VideoPlayerActivity.U1(this.o0);
                if (!var7) {
                    int var8 = p1.getPointerCount();
                    if (var8 > 1) {
                        int var9 = p1.getPointerCount();
                        if (var9 == 2) {
                            float var10 = p0.getX();
                            this.Z = var10;
                            float var11 = p1.getX();
                            this.n0 = var11;
                        }
                        return false;
                    }
                    float var12 = Math.abs(p2);
                    float var13 = Math.abs(p3);
                    if (Float.compare(var12, var13) < 0) {
                        float var14 = p0.getY();
                        float var15 = p1.getY();
                        float var16 = Math.abs((var14 - var15));
                        int var17 = VideoPlayerActivity.f2(this.o0);
                        if (Float.compare(var16, ((float) var17)) < 0) {
                            return false;
                        }
                        View var18 = VideoPlayerActivity.g2(this.o0);
                        int var19 = var18.getHeight();
                        int var20 = VideoPlayerActivity.h2(this.o0);
                        if (var19 < (var20 * 10)) {
                            int var21 = VideoPlayerActivity.h2(this.o0);
                        } else {
                            View var22 = VideoPlayerActivity.g2(this.o0);
                            int var23 = var22.getHeight();
                            int var24 = VideoPlayerActivity.i2(this.o0);
                            if (var23 < (var24 * 10)) {
                                int var25 = VideoPlayerActivity.i2(this.o0);
                            } else {
                                View var26 = VideoPlayerActivity.g2(this.o0);
                                int var27 = var26.getHeight();
                            }
                        }
                        float var28 = p0.getY();
                        if (Float.compare(var28, ((float) (var27 / 10))) >= 0) {
                            float var29 = p0.getY();
                            View var30 = VideoPlayerActivity.g2(this.o0);
                            int var31 = var30.getHeight();
                            if (Float.compare(var29, ((float) (var31 - (var27 / 10)))) <= 0) {
                                float var32 = p0.getY();
                                this.X = var32;
                                PlayerView var33 = VideoPlayerActivity.f0(this.o0);
                                if (var33 == null) { break; }
                                float var34 = p0.getX();
                                PlayerView var35 = VideoPlayerActivity.f0(this.o0);
                                int var36 = var35.getWidth();
                                if (Float.compare(var34, ((float) (var36 / 2))) >= 0) { break; }
                                boolean var37 = n.p(this.o0);
                                if (var37) { break; }
                                return false;
                                VideoPlayerActivity.j2(this.o0);
                                boolean var38 = n.v(this.o0);
                                if (var38) { break; }
                                return false;
                                VideoPlayerActivity.U(this.o0);
                            }
                        }
                        return false;
                    }
                    float var39 = p0.getX();
                    float var40 = p1.getX();
                    float var41 = Math.abs((var39 - var40));
                    int var42 = VideoPlayerActivity.V(this.o0);
                    if (Float.compare(var41, ((float) var42)) < 0) {
                        return false;
                    }
                    float var43 = p0.getX();
                    this.q = var43;
                    ExoPlayer var44 = VideoPlayerActivity.B1(this.o0);
                    long var45 = var44.q0();
                    this.Y = var45;
                    boolean var46 = n.u(this.o0);
                    if (!var46) {
                        return false;
                    }
                    VideoPlayerActivity.Q1(this.o0);
                }
                boolean var47 = VideoPlayerActivity.U1(this.o0);
                if (!var47) {
                    StringBuilder var48 = new StringBuilder("what case is this : ");
                    var48.append(this.q);
                    var48.append(",");
                    float var49 = p0.getX();
                    var48.append(var49);
                    String var50 = var48.toString();
                    b.e(var50);
                    return true;
                }
                boolean var51 = VideoPlayerActivity.t0(this.o0);
                if (var51) {
                    float var52 = p1.getX();
                    int var53 = v.f(this.o0, ((int) (var52 - this.q)));
                    ExoPlayer var54 = VideoPlayerActivity.B1(this.o0);
                    long var55 = var54.getDuration();
                    if (Long.compare(var55, -9223372036854775807L) == 0) {
                    }
                    if (Long.compare((this.Y + ((((long) var53) * 40000L) / 360L)), 0L) >= 0) {
                        if (Long.compare((this.Y + ((((long) var53) * 40000L) / 360L)), 0L) > 0) {
                        }
                    }
                    if (Float.compare(p2, 0) > 0) {
                    }
                    VideoPlayerActivity.R1(this.o0, 0L, true, true);
                    return true;
                }
                boolean var56 = VideoPlayerActivity.v0(this.o0);
                if (var56) {
                    float var57 = p1.getY();
                    int var58 = v.f(this.o0, ((int) (this.X - var57)));
                    VideoPlayerActivity.X(this.o0, var58);
                    return true;
                }
                boolean var59 = VideoPlayerActivity.x0(this.o0);
                if (var59) {
                    float var60 = p1.getY();
                    int var61 = v.f(this.o0, ((int) (this.X - var60)));
                    VideoPlayerActivity.Y(this.o0, var61);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean onSingleTapConfirmed(MotionEvent p0) {
        VideoPlayerActivity.Y1(this.o0);
        VideoPlayerActivity.c2(this.o0);
        return true;
    }

    public boolean onSingleTapUp(MotionEvent p0) {
        return true;
    }
}
