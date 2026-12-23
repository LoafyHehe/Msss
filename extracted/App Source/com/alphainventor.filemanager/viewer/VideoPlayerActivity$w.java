// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        x var2 = p0.a();
        x var3 = VideoPlayerActivity.w1(this.q);
        if (var2 != var3) {
            boolean var4 = VideoPlayerActivity.Z0(this.q, false);
            boolean var5 = VideoPlayerActivity.y1(this.q, false);
            int var6 = VideoPlayerActivity.z1(this.q, 0);
            int var7 = VideoPlayerActivity.C1(this.q, 0);
            j var8 = VideoPlayerActivity.E1(this.q);
            s$a var9 = var8.o();
            if (var9 != null) {
                int var10 = var9.i(2);
                if (var10 == 1) {
                    String var11 = VideoPlayerActivity.F1(this.q, var2, "video");
                    String var12 = VideoPlayerActivity.G1(this.q);
                    b var13 = l.d("video codec not available");
                    StringBuilder var14 = new StringBuilder("codec : ");
                    var14.append(var11);
                    var14.append(",container : ");
                    var14.append(var12);
                    String var15 = var14.toString();
                    b var16 = var13.g(var15);
                    var16.h();
                    Logger var17 = VideoPlayerActivity.O0();
                    StringBuilder var18 = new StringBuilder("video codec not available : ");
                    var18.append(var11);
                    var18.append(", container : ");
                    var18.append(var12);
                    String var19 = var18.toString();
                    var17.severe(var19);
                    VideoPlayerActivity.H1(this.q, var11);
                }
                int var20 = var9.i(1);
                if (var20 == 1) {
                    String var21 = VideoPlayerActivity.F1(this.q, var2, "audio");
                    String var22 = VideoPlayerActivity.G1(this.q);
                    b var23 = l.d("audio codec not available");
                    StringBuilder var24 = new StringBuilder("codec : ");
                    var24.append(var21);
                    var24.append(",container : ");
                    var24.append(var22);
                    String var25 = var24.toString();
                    b var26 = var23.g(var25);
                    var26.h();
                    Logger var27 = VideoPlayerActivity.O0();
                    StringBuilder var28 = new StringBuilder("audio codec not available : ");
                    var28.append(var21);
                    var28.append(", container : ");
                    var28.append(var22);
                    String var29 = var28.toString();
                    var27.severe(var29);
                    VideoPlayerActivity.H1(this.q, var21);
                } else {
                    if (var20 == 3) {
                        int var30 = var2.size();
                        if (0 < var30) {
                            Object var31 = var2.get(0);
                            int var32 = var31.d();
                            if (var32 != 1) {
                            } else {
                                if (0 >= var31.a) { break; }
                                boolean var33 = var31.j(0);
                                if (var33) { break; }
                                int var34 = VideoPlayerActivity.D1(this.q);
                                continue;
                            }
                            continue;
                        }
                    }
                }
                int var35 = var9.i(3);
                if (var35 == 3) {
                    int var36 = var2.size();
                    if (0 < var36) {
                        Object var37 = var2.get(0);
                        int var38 = var37.d();
                        if (var38 != 3) {
                        } else {
                            if (0 < var37.a) {
                                boolean var39 = var37.j(0);
                                if (var39) { break; }
                                s var40 = var37.b(0);
                                if ((var40.e & 2) == 0) { break; }
                                int var41 = VideoPlayerActivity.A1(this.q);
                                boolean var42 = var37.f();
                                if (!var42) { break; }
                                boolean var43 = VideoPlayerActivity.y1(this.q, true);
                                continue;
                            }
                        }
                        continue;
                    }
                    boolean var44 = VideoPlayerActivity.I1(this.q, true);
                } else {
                    boolean var45 = VideoPlayerActivity.I1(this.q, false);
                    boolean var46 = VideoPlayerActivity.I1(this.q, false);
                }
            }
            x var47 = VideoPlayerActivity.x1(this.q, var2);
        }
        VideoPlayerActivity.j1(this.q);
        VideoPlayerActivity.J1(this.q);
        VideoPlayerActivity.K1(this.q);
        return;
    }

    public final void F(boolean p0) {
        return;
    }

    public void G(int p0) {
        if (p0 == 0) {
            int var1 = VideoPlayerActivity.L1(this.q);
            if (var1 == 2) {
                VideoPlayerActivity.N1(this.q);
            }
        }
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
        if (var1) {
            VideoPlayerActivity.s1(this.q);
            VideoPlayerActivity.t1(this.q);
            return;
        }
        VideoPlayerActivity.u1(this.q, false);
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
        var2.append(p0);
        var2.append(",");
        var2.append(p1);
        String var3 = var2.toString();
        var1.fine(var3);
        if (p1 == 4) {
            VideoPlayerActivity.P0(this.q);
            boolean var4 = VideoPlayerActivity.R0(this.q);
            if (var4) {
                boolean var5 = VideoPlayerActivity.M0(this.q);
                if (!var5) {
                    VideoPlayerActivity.N0(this.q);
                    return;
                }
            }
            VideoPlayerActivity.S0(this.q, true);
            VideoPlayerActivity.T0(this.q);
        } else {
            if (p1 == 3) {
                VideoPlayerActivity.U0(this.q);
                boolean var6 = VideoPlayerActivity.V0(this.q);
                if (var6) {
                    boolean var7 = VideoPlayerActivity.R0(this.q);
                    if (var7) {
                        boolean var8 = VideoPlayerActivity.M0(this.q);
                        if (!var8) {
                            int var9 = VideoPlayerActivity.W0(this.q);
                            if (var9 > 0) {
                                Handler var10 = VideoPlayerActivity.X0(this.q);
                                int var11 = VideoPlayerActivity.W0(this.q);
                                boolean var12 = var10.postDelayed(this.q.d3, r3, r4);
                            }
                        }
                    }
                }
                Uri var13 = VideoPlayerActivity.L0(this.q);
                boolean var14 = VideoPlayerActivity.Y0(this.q);
                if (!var14) {
                    Uri var15 = VideoPlayerActivity.a1(this.q);
                    if (var15 != null) {
                        Uri var16 = VideoPlayerActivity.a1(this.q);
                        boolean var17 = var16.equals(var13);
                        if (var17) { break; }
                    }
                    boolean var18 = VideoPlayerActivity.Z0(this.q, true);
                    Uri var19 = VideoPlayerActivity.b1(this.q, var13);
                    ExoPlayer var20 = VideoPlayerActivity.B1(this.q);
                    long var21 = var20.getDuration();
                    if (var20 < 0) {
                    }
                    if (var13 != null) {
                        String var22 = var13.getPath();
                        if (var22 != null) {
                            String var23 = var13.getPath();
                            String var24 = h1.k(var23);
                        } else {
                        }
                    }
                    a var25 = a.i();
                    a$d var26 = var25.o("video_player_ready");
                    a$d var27 = var26.a("duration_ms", -1L, r3);
                    String var28 = a$g.a(-1L, r3);
                    a$d var29 = var27.b("duration_range", var28);
                    a$d var30 = var29.b("ext", "uri_error");
                    var30.c();
                }
                VideoPlayerActivity.c1(this.q);
                VideoPlayerActivity.S0(this.q, false);
                boolean var31 = VideoPlayerActivity.e1(this.q);
                if (var31) {
                    int var32 = b.b(this.q, 2131100875);
                    long var33 = VideoPlayerActivity.f1(this.q, 150L, 0);
                } else {
                    int var34 = b.b(this.q, 2131100874);
                    long var35 = VideoPlayerActivity.f1(this.q, 300L, 0);
                }
                b var36 = VideoPlayerActivity.g1(this.q);
                var36.setBufferedColor(var34);
            } else {
                if (p1 == 2) {
                    VideoPlayerActivity.c1(this.q);
                    VideoPlayerActivity.S0(this.q, false);
                }
            }
        }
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
        var2.append(p0);
        String var3 = var2.toString();
        var1.fine(var3);
        if (p0) {
            VideoPlayerActivity.m1(this.q);
            VideoPlayerActivity.n1(this.q, true);
            VideoPlayerActivity.p1(this.q);
            return;
        }
        VideoPlayerActivity.q1(this.q);
        VideoPlayerActivity.n1(this.q, false);
        return;
    }

    public final void u(List p0) {
        return;
    }

    public void v(int p0) {
        int var1 = VideoPlayerActivity.L1(this.q);
        if (var1 != p0) {
            n.l(this.q, p0);
        }
        int var2 = VideoPlayerActivity.M1(this.q, p0);
        VideoPlayerActivity.P1(this.q);
        VideoPlayerActivity.k1(this.q);
        return;
    }

    public final void x(c0 p0) {
        return;
    }
}
