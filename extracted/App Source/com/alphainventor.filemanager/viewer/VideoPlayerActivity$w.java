// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.viewer.VideoPlayerActivity$w (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.viewer;

import ax.j2.b0;
import ax.j2.c;
import ax.j2.c0;
import ax.j2.d0;
import ax.j2.i0;
import ax.j2.j;
import ax.j2.m0;
import ax.j2.n0;
import ax.j2.s0;
import ax.j2.v;
import ax.j2.x;
import ax.j2.y;
import ax.l2.b;
import java.util.List;

class VideoPlayerActivity$w implements d0$d {

    final VideoPlayerActivity q;

    private VideoPlayerActivity$w(VideoPlayerActivity p0) {
        this.q = p0;
        super();
        return;
    }

    public VideoPlayerActivity$w(VideoPlayerActivity p0, VideoPlayerActivity$k p1) {
        this(p0);
        return;
    }

    public final void B(b p0) {
        return;
    }

    public final void D(int p0) {
        return;
    }

    public void E(n0 p0) {
        g var1 = VideoPlayerActivity.v1(this.q);
        var1.q();
        x var3 = p0.a();
        x var4 = VideoPlayerActivity.w1(this.q);
        if (var3 == var4) {
            // jump to target [offset 348]
        }
        boolean var8 = VideoPlayerActivity.Z0(this.q, 0);
        boolean var9 = VideoPlayerActivity.y1(this.q, 0);
        int var10 = VideoPlayerActivity.z1(this.q, 0);
        int var11 = VideoPlayerActivity.C1(this.q, 0);
        j var12 = VideoPlayerActivity.E1(this.q);
        s$a var13 = var12.o();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 305]
        }
        int var17 = var13.i(2);
        if (var17 != 1) {
            // jump to target [offset 79]
        }
        String var21 = VideoPlayerActivity.F1(this.q, var3, "video");
        String var22 = VideoPlayerActivity.G1(this.q);
        b var23 = l.d("video codec not available");
        StringBuilder var24 = new StringBuilder("codec : ");
        StringBuilder var25 = var24.append(var21);
        StringBuilder var26 = var24.append(",container : ");
        StringBuilder var27 = var24.append(var22);
        String var28 = var24.toString();
        b var29 = var23.g(var28);
        var29.h();
        Logger var31 = VideoPlayerActivity.O0();
        StringBuilder var32 = new StringBuilder("video codec not available : ");
        StringBuilder var33 = var32.append(var21);
        StringBuilder var34 = var32.append(", container : ");
        StringBuilder var35 = var32.append(var22);
        String var36 = var32.toString();
        var31.severe(var36);
        VideoPlayerActivity.H1(this.q, var21);
        int var39 = var13.i(1);
        if (var39 != 1) {
            // jump to target [offset 80]
        }
        String var43 = VideoPlayerActivity.F1(this.q, var3, "audio");
        String var44 = VideoPlayerActivity.G1(this.q);
        b var45 = l.d("audio codec not available");
        StringBuilder var46 = new StringBuilder("codec : ");
        StringBuilder var47 = var46.append(var43);
        StringBuilder var48 = var46.append(",container : ");
        StringBuilder var49 = var46.append(var44);
        String var50 = var46.toString();
        b var51 = var45.g(var50);
        var51.h();
        Logger var53 = VideoPlayerActivity.O0();
        StringBuilder var54 = new StringBuilder("audio codec not available : ");
        StringBuilder var55 = var54.append(var43);
        StringBuilder var56 = var54.append(", container : ");
        StringBuilder var57 = var54.append(var44);
        String var58 = var54.toString();
        var53.severe(var58);
        VideoPlayerActivity.H1(this.q, var43);
        if (var43 != 3) {
            // jump to target [offset 45]
        }
        int var64 = var3.size();
        if (0 >= var64) {
            // jump to target [offset 38]
        }
        Object var68 = var3.get(0);
        int var69 = var68.d();
        if (var69 == 1) {
            // jump to target [offset 3]
        }
        if (0 >= var68.a) {
            // jump to target [offset 17]
        }
        boolean var76 = var68.j(0);
        if (var76 != null && var76 != 0) {
            // jump to target [offset 3]
        }
        int var80 = VideoPlayerActivity.D1(this.q);
        int var81 = var13.i(3);
        if (var81 != 3) {
            // jump to target [offset 72]
        }
        int var85 = var3.size();
        if (0 >= var85) {
            // jump to target [offset 59]
        }
        Object var89 = var3.get(0);
        int var90 = var89.d();
        if (var90 == 3) {
            // jump to target [offset 3]
        }
        if (0 >= var89.a) {
            // jump to target [offset 38]
        }
        boolean var97 = var89.j(0);
        if (var97 != null && var97 != 0) {
            // jump to target [offset 3]
        }
        s var101 = var89.b(0);
        if (var101.e == null || var101.e == 0) {
            // jump to target [offset 3]
        }
        int var105 = VideoPlayerActivity.A1(this.q);
        boolean var106 = var89.f();
        if (var106 == null || var106 == 0) {
            // jump to target [offset 7]
        }
        boolean var110 = VideoPlayerActivity.y1(this.q, 1);
        boolean var111 = VideoPlayerActivity.I1(this.q, 1);
        boolean var112 = VideoPlayerActivity.I1(this.q, 0);
        boolean var113 = VideoPlayerActivity.I1(this.q, 0);
        x var114 = VideoPlayerActivity.x1(this.q, var3);
        VideoPlayerActivity.j1(this.q);
        VideoPlayerActivity.J1(this.q);
        VideoPlayerActivity.K1(this.q);
        return;
    }

    public final void F(boolean p0) {
        return;
    }

    public void G(int p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 16]
        }
        int var4 = VideoPlayerActivity.L1(this.q);
        if (var4 != 2) {
            // jump to target [offset 7]
        }
        VideoPlayerActivity.N1(this.q);
        VideoPlayerActivity.k1(this.q);
        return;
    }

    public final void I(boolean p0) {
        return;
    }

    public final void J(x p0) {
        return;
    }

    public final void L(c p0) {
        return;
    }

    public final void N(d0 p0, d0$c p1) {
        return;
    }

    public final void P(float p0) {
        return;
    }

    public final void Q(int p0) {
        return;
    }

    public final void S(b0 p0) {
        return;
    }

    public void U(boolean p0) {
        VideoPlayerActivity.k1(this.q);
        return;
    }

    public final void X(d0$e p0, d0$e p1, int p2) {
        return;
    }

    public void Y(b0 p0) {
        boolean var1 = VideoPlayerActivity.r1(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        VideoPlayerActivity.s1(this.q);
        VideoPlayerActivity.t1(this.q);
        return;
        VideoPlayerActivity.u1(this.q, 0);
        VideoPlayerActivity.j1(this.q);
        VideoPlayerActivity.T0(this.q);
        return;
    }

    public final void a(s0 p0) {
        return;
    }

    public final void b(int p0) {
        return;
    }

    public final void c0(int p0, boolean p1) {
        return;
    }

    public void d0(boolean p0, int p1) {
        Logger var1 = VideoPlayerActivity.O0();
        StringBuilder var2 = new StringBuilder("player state changed : ");
        StringBuilder var3 = var2.append(p0);
        StringBuilder var4 = var2.append(",");
        StringBuilder var5 = var2.append(p1);
        String var6 = var2.toString();
        var1.fine(var6);
        if (p1 != 4) {
            // jump to target [offset 41]
        }
        VideoPlayerActivity.P0(this.q);
        boolean var12 = VideoPlayerActivity.R0(this.q);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 16]
        }
        boolean var16 = VideoPlayerActivity.M0(this.q);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 8]
        }
        VideoPlayerActivity.N0(this.q);
        return;
        VideoPlayerActivity.S0(this.q, 1);
        VideoPlayerActivity.T0(this.q);
        if (p1 != 3) {
            // jump to target [offset 232]
        }
        VideoPlayerActivity.U0(this.q);
        boolean var28 = VideoPlayerActivity.V0(this.q);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 44]
        }
        boolean var32 = VideoPlayerActivity.R0(this.q);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 36]
        }
        boolean var36 = VideoPlayerActivity.M0(this.q);
        if (var36 != null && var36 != 0) {
            // jump to target [offset 28]
        }
        int var40 = VideoPlayerActivity.W0(this.q);
        if (var40 <= 0) {
            // jump to target [offset 20]
        }
        Handler var44 = VideoPlayerActivity.X0(this.q);
        int var45 = VideoPlayerActivity.W0(this.q);
        boolean var46 = var44.postDelayed(this.q.d3, r3, r4);
        Uri var47 = VideoPlayerActivity.L0(this.q);
        boolean var48 = VideoPlayerActivity.Y0(this.q);
        if (var48 != null && var48 != 0) {
            // jump to target [offset 104]
        }
        Uri var52 = VideoPlayerActivity.a1(this.q);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 14]
        }
        Uri var56 = VideoPlayerActivity.a1(this.q);
        boolean var57 = var56.equals(var47);
        if (var57 != null && var57 != 0) {
            // jump to target [offset 84]
        }
        boolean var61 = VideoPlayerActivity.Z0(this.q, 1);
        Uri var62 = VideoPlayerActivity.b1(this.q, var47);
        ExoPlayer var63 = VideoPlayerActivity.B1(this.q);
        long var64 = var63.getDuration();
        if (var63 >= 0) {
            // jump to target [offset 4]
        }
        if (var47 == null || var47 == 0) {
            // jump to target [offset 17]
        }
        String var71 = var47.getPath();
        if (var71 == null || var71 == 0) {
            // jump to target [offset 11]
        }
        String var75 = var47.getPath();
        String var76 = h1.k(var75);
        a var77 = a.i();
        a$d var78 = var77.o("video_player_ready");
        a$d var79 = var78.a("duration_ms", -1L, r3);
        String var80 = a$g.a(-1L, r3);
        a$d var81 = var79.b("duration_range", var80);
        a$d var82 = var81.b("ext", "uri_error");
        var82.c();
        VideoPlayerActivity.c1(this.q);
        VideoPlayerActivity.S0(this.q, 0);
        boolean var86 = VideoPlayerActivity.e1(this.q);
        if (var86 == null || var86 == 0) {
            // jump to target [offset 17]
        }
        int var90 = b.b(this.q, 2131100875);
        long var91 = VideoPlayerActivity.f1(this.q, 150L, 0);
        int var92 = b.b(this.q, 2131100874);
        long var93 = VideoPlayerActivity.f1(this.q, 300L, 0);
        b var94 = VideoPlayerActivity.g1(this.q);
        var94.setBufferedColor(var92);
        if (var94 != 2) {
            // jump to target [offset 12]
        }
        VideoPlayerActivity.c1(this.q);
        VideoPlayerActivity.S0(this.q, 0);
        VideoPlayerActivity.d1(this.q);
        VideoPlayerActivity.h1(this.q);
        VideoPlayerActivity.i1(this.q);
        VideoPlayerActivity.j1(this.q);
        VideoPlayerActivity.k1(this.q);
        VideoPlayerActivity.l1(this.q);
        return;
    }

    public final void e(boolean p0) {
        return;
    }

    public void e0(i0 p0, int p1) {
        VideoPlayerActivity.k1(this.q);
        return;
    }

    public final void f0(j p0) {
        return;
    }

    public final void h0() {
        return;
    }

    public final void i0(m0 p0) {
        return;
    }

    public final void l0(boolean p0, int p1) {
        return;
    }

    public final void m0(v p0, int p1) {
        return;
    }

    public final void o0(int p0, int p1) {
        return;
    }

    public final void p0(d0$b p0) {
        return;
    }

    public final void r(y p0) {
        return;
    }

    public void s0(boolean p0) {
        Logger var1 = VideoPlayerActivity.O0();
        StringBuilder var2 = new StringBuilder("VideoPlayer : isPlaying=");
        StringBuilder var3 = var2.append(p0);
        String var4 = var2.toString();
        var1.fine(var4);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 17]
        }
        VideoPlayerActivity.m1(this.q);
        VideoPlayerActivity.n1(this.q, 1);
        VideoPlayerActivity.p1(this.q);
        return;
        VideoPlayerActivity.q1(1);
        VideoPlayerActivity.n1(this.q, 0);
        return;
    }

    public final void u(List p0) {
        return;
    }

    public void v(int p0) {
        int var1 = VideoPlayerActivity.L1(this.q);
        if (var1 == p0) {
            // jump to target [offset 7]
        }
        n.l(this.q, p0);
        int var6 = VideoPlayerActivity.M1(this.q, p0);
        VideoPlayerActivity.P1(this.q);
        VideoPlayerActivity.k1(this.q);
        return;
    }

    public final void x(c0 p0) {
        return;
    }
}
