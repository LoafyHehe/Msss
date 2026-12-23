// ByteLab JavaBackend — PRE-LOADED DISK STREAM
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
        int var3 = VideoPlayerActivity.D0(p0, p1);
        this.h = var3;
        this.i = p2;
        Uri[] var6 = VideoPlayerActivity.E0(p0);
        this.j = var6[var3];
        Uri[] var8 = VideoPlayerActivity.F0(p0);
        this.l = var8[var3];
        boolean var10 = VideoPlayerActivity.H0(p0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 16]
        }
        boolean[] var14 = VideoPlayerActivity.I0(p0);
        if (var14[var3] != null && var14[var3] != 0) {
            // jump to target [offset 8]
        }
        if (this.l != null && this.l != 0) {
            // jump to target [offset 4]
        }
        this.k = 0;
        return;
    }

    private void A() {
        boolean var1 = this.y();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 107]
        }
        boolean var5 = this.n.isFinishing();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 99]
        }
        boolean var9 = this.n.isDestroyed();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        ExoPlayer var13 = VideoPlayerActivity.B1(this.n);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        if (this.m != null && this.m != 0) {
            // jump to target [offset 3]
        }
        ExoPlayer var20 = VideoPlayerActivity.B1(this.n);
        var20.E(this.m, this.i);
        ExoPlayer var22 = VideoPlayerActivity.B1(this.n);
        var22.l();
        return;
        VideoPlayerActivity.C0(this.n, 2131951934);
        StringBuilder var26 = new StringBuilder("MediaItemIllegal :");
        Uri var27 = VideoPlayerActivity.L0(this.n);
        StringBuilder var28 = var26.append(var27);
        StringBuilder var29 = var26.append(":");
        String var30 = var22.getMessage();
        StringBuilder var31 = var26.append(var30);
        String var32 = var26.toString();
        IllegalStateException var33 = new IllegalStateException(var32, var22);
        d.d("EXOPLAYER ILLEGALSTATE", var33);
        return;
    }

    public static void w(VideoPlayerActivity$u p0) {
        p0.A();
        return;
    }

    private boolean y() {
        boolean var1 = this.isCancelled();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 10]
        }
        if (this.n.a3 != this) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.x(p0);
        return var1;
    }

    public void o() {
        if (this.n.a3 != this) {
            // jump to target [offset 11]
        }
        View var4 = VideoPlayerActivity.B0(this.n);
        var4.setVisibility(8);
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
        if (var1 != null && var1 != 0) {
            // jump to target [offset 55]
        }
        if (this.j != null && this.j != 0) {
            // jump to target [offset 3]
        }
        if (this.k == null || this.k == 0) {
            // jump to target [offset 10]
        }
        Uri var11 = VideoPlayerActivity.J0(this.n, this.j);
        this.l = var11;
        boolean var13 = this.isCancelled();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 5]
        }
        return Boolean.FALSE;
        v var18 = VideoPlayerActivity.K0(this.n, this.j, this.l, 0);
        this.m = var18;
        boolean var20 = this.isCancelled();
        Boolean var21 = Boolean.valueOf(var20);
        return var21;
        return Boolean.FALSE;
        return Boolean.FALSE;
    }

    public void z(Boolean p0) {
        boolean var1 = this.y();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 101]
        }
        boolean var5 = this.n.isFinishing();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 93]
        }
        boolean var9 = this.n.isDestroyed();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 3]
        }
        View var13 = VideoPlayerActivity.B0(this.n);
        var13.setVisibility(8);
        boolean var15 = p0.booleanValue();
        if (var15 != null && var15 != 0) {
            // jump to target [offset 9]
        }
        VideoPlayerActivity.C0(this.n, 2131951934);
        return;
        ExoPlayer var21 = VideoPlayerActivity.B1(this.n);
        if (var21 != null && var21 != 0) {
            // jump to target [offset 3]
        }
        if (this.k == null || this.k == 0) {
            // jump to target [offset 25]
        }
        Uri[] var28 = VideoPlayerActivity.F0(this.n);
        var28[this.h] = this.l;
        boolean[] var30 = VideoPlayerActivity.I0(this.n);
        var30[this.h] = 1;
        boolean var32 = VideoPlayerActivity.P(this.n);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 6]
        }
        this.A();
        return;
        VideoPlayerActivity$u$a var38 = new VideoPlayerActivity$u$a(this);
        Runnable var39 = VideoPlayerActivity.W(this.n, var38);
        return;
    }
}
