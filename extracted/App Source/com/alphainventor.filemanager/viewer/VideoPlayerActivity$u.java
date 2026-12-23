// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$u (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import android.net.Uri;
import ax.j2.v;
import ax.q7.o;

class VideoPlayerActivity$u extends o {

    private final int h;
    private final boolean i;
    private final Uri j;
    private final boolean k;
    private Uri l;
    private v m;
    final VideoPlayerActivity n;

    public VideoPlayerActivity$u(VideoPlayerActivity p0, int p1, boolean p2) {
        this.n = p0;
        super(o$e.Y);
        int var1 = VideoPlayerActivity.D0(p0, p1);
        this.h = var1;
        this.i = p2;
        Uri[] var2 = VideoPlayerActivity.E0(p0);
        this.j = var2[var1];
        Uri[] var3 = VideoPlayerActivity.F0(p0);
        this.l = var3[var1];
        boolean var4 = VideoPlayerActivity.H0(p0);
        if (var4) {
            boolean[] var5 = VideoPlayerActivity.I0(p0);
            if (!var5[var1]) {
                if (this.l == null) {
                } else {
                }
            }
        }
        this.k = false;
        return;
    }

    private void A() {
        boolean var1 = this.y();
        if (var1) {
            boolean var2 = this.n.isFinishing();
            if (!var2) {
                boolean var3 = this.n.isDestroyed();
                if (var3) {
                } else {
                    ExoPlayer var4 = VideoPlayerActivity.B1(this.n);
                    if (var4 == null) {
                    } else {
                        if (this.m == null) {
                        } else {
                            ExoPlayer var5 = VideoPlayerActivity.B1(this.n);
                            var5.E(this.m, this.i);
                            ExoPlayer var6 = VideoPlayerActivity.B1(this.n);
                            var6.l();
                            return;
                            VideoPlayerActivity.C0(this.n, 2131951934);
                            StringBuilder var8 = new StringBuilder("MediaItemIllegal :");
                            Uri var9 = VideoPlayerActivity.L0(this.n);
                            var8.append(var9);
                            var8.append(":");
                            String var10 = var7.getMessage();
                            var8.append(var10);
                            String var11 = var8.toString();
                            IllegalStateException var12 = new IllegalStateException(var11, var7);
                            d.d("EXOPLAYER ILLEGALSTATE", var12);
                        }
                    }
                }
            }
        }
        return;
    }

    public static void w(VideoPlayerActivity$u p0) {
        p0.A();
        return;
    }

    private boolean y() {
        boolean var1 = this.isCancelled();
        if (!var1) {
            if (this.n.a3 == this) {
                return true;
            }
        }
        return false;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.x(p0);
        return var1;
    }

    public void o() {
        if (this.n.a3 == this) {
            View var1 = VideoPlayerActivity.B0(this.n);
            var1.setVisibility(8);
        }
        return;
    }

    public void q(Object p0) {
        this.z(p0);
        return;
    }

    public void r() {
        View var1 = VideoPlayerActivity.B0(this.n);
        var1.setVisibility(0);
        return;
    }

    public Boolean x(Void[] p0) {
        boolean var1 = this.isCancelled();
        if (!var1) {
            if (this.j == null) {
            } else {
                if (this.k) {
                    Uri var2 = VideoPlayerActivity.J0(this.n, this.j);
                    this.l = var2;
                }
                boolean var3 = this.isCancelled();
                if (var3) {
                    return Boolean.FALSE;
                }
                v var4 = VideoPlayerActivity.K0(this.n, this.j, this.l, null);
                this.m = var4;
                boolean var5 = this.isCancelled();
                Boolean var6 = Boolean.valueOf((var5 ^ var5));
                return var6;
                return Boolean.FALSE;
            }
        }
        return Boolean.FALSE;
    }

    public void z(Boolean p0) {
        boolean var1 = this.y();
        if (var1) {
            boolean var2 = this.n.isFinishing();
            if (!var2) {
                boolean var3 = this.n.isDestroyed();
                if (var3) {
                } else {
                    View var4 = VideoPlayerActivity.B0(this.n);
                    var4.setVisibility(8);
                    boolean var5 = p0.booleanValue();
                    if (!var5) {
                        VideoPlayerActivity.C0(this.n, 2131951934);
                        return;
                    }
                    ExoPlayer var6 = VideoPlayerActivity.B1(this.n);
                    if (var6 == null) {
                    } else {
                        if (this.k) {
                            Uri[] var7 = VideoPlayerActivity.F0(this.n);
                            var7[this.h] = this.l;
                            boolean[] var8 = VideoPlayerActivity.I0(this.n);
                            var8[this.h] = 1;
                        }
                        boolean var9 = VideoPlayerActivity.P(this.n);
                        if (var9) {
                            this.A();
                            return;
                        }
                        VideoPlayerActivity$u$a var10 = new VideoPlayerActivity$u$a(this);
                        Runnable var11 = VideoPlayerActivity.W(this.n, var10);
                    }
                }
            }
        }
        return;
    }
}
