// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.h3.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.h3;

import ax.c3.b0;
import ax.c3.y;
import ax.f3.s;
import ax.j2.b0;
import ax.j2.c;
import ax.j2.c0;
import ax.j2.d0;
import ax.j2.j;
import ax.j2.m0;
import ax.j2.n0;
import ax.j2.s;
import ax.j2.s0;
import ax.j2.v;
import ax.j2.x;
import ax.j2.y;
import ax.l2.b;
import ax.s2.b;
import ax.s2.c;
import ax.t2.b;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;

public class a implements b {

    private static final NumberFormat e;
    private final String a;
    private final i0$c b;
    private final i0$b c;
    private final long d;

    static {
        NumberFormat var1 = NumberFormat.getInstance(Locale.US);
        a.e = var1;
        var1.setMinimumFractionDigits(2);
        var1.setMaximumFractionDigits(2);
        var1.setGroupingUsed(0);
        return;
    }

    @Deprecated
    public a(s p0) {
        new a("EventLogger");
        return;
    }

    public a(String p0) {
        new Object();
        new Object().a = p0;
        new i0$c();
        new Object().b = new i0$c();
        new i0$b();
        new Object().c = new i0$b();
        long var7 = SystemClock.elapsedRealtime();
        new Object().d = var7;
        return;
    }

    private static String A0(int p0) {
        if (p0 == 1) {
            // jump to target [offset 29]
        }
        if (p0 == 2) {
            // jump to target [offset 23]
        }
        if (p0 == 3) {
            // jump to target [offset 17]
        }
        if (p0 == 4) {
            // jump to target [offset 11]
        }
        if (p0 == 5) {
            // jump to target [offset 5]
        }
        return "?";
        return "END_OF_MEDIA_ITEM";
        return "REMOTE";
        return "AUDIO_BECOMING_NOISY";
        return "AUDIO_FOCUS_LOSS";
        return "USER_REQUEST";
    }

    private static String B0(int p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 23]
        }
        if (p0 == 1) {
            // jump to target [offset 17]
        }
        if (p0 == 3) {
            // jump to target [offset 11]
        }
        if (p0 == 4) {
            // jump to target [offset 5]
        }
        return "?";
        return "SCRUBBING";
        return "UNSUITABLE_AUDIO_OUTPUT";
        return "TRANSIENT_AUDIO_FOCUS_LOSS";
        return "NONE";
    }

    private static String C0(int p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 17]
        }
        if (p0 == 1) {
            // jump to target [offset 11]
        }
        if (p0 == 2) {
            // jump to target [offset 5]
        }
        return "?";
        return "ALL";
        return "ONE";
        return "OFF";
    }

    private static String D0(int p0) {
        if (p0 == 1) {
            // jump to target [offset 23]
        }
        if (p0 == 2) {
            // jump to target [offset 17]
        }
        if (p0 == 3) {
            // jump to target [offset 11]
        }
        if (p0 == 4) {
            // jump to target [offset 5]
        }
        return "?";
        return "ENDED";
        return "READY";
        return "BUFFERING";
        return "IDLE";
    }

    private static String E0(long p0) {
        if (r2 != null && r2 != 0) {
            // jump to target [offset 5]
        }
        return "?";
        String var5 = a.e.format("?", 1148846080);
        return var5;
    }

    private static String F0(int p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 11]
        }
        if (p0 == 1) {
            // jump to target [offset 5]
        }
        return "?";
        return "SOURCE_UPDATE";
        return "PLAYLIST_CHANGED";
    }

    private static String G0(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        return "[X]";
        return "[ ]";
    }

    private void H0(b$a p0, String p1) {
        String var1 = this.n0(p0, p1, 0, 0);
        this.J0(var1);
        return;
    }

    private void I0(b$a p0, String p1, String p2) {
        String var1 = this.n0(p0, p1, p2, 0);
        this.J0(var1);
        return;
    }

    private void K0(b$a p0, String p1, String p2, Throwable p3) {
        String var1 = this.n0(p0, p1, p2, p3);
        this.M0(var1);
        return;
    }

    private void L0(b$a p0, String p1, Throwable p2) {
        String var1 = this.n0(p0, p1, 0, p2);
        this.M0(var1);
        return;
    }

    private void N0(b$a p0, String p1, Exception p2) {
        this.K0(p0, "internalError", p1, p2);
        return;
    }

    private void O0(y p0, String p1) {
        int var1 = p0.e();
        if (0 >= var1) {
            // jump to target [offset 23]
        }
        StringBuilder var5 = g.c(p1);
        y$a var6 = p0.d(0);
        StringBuilder var7 = var5.append(var6);
        String var8 = var5.toString();
        this.J0(var8);
        return;
    }

    private static String T(int p0) {
        return "?";
        return "SILENCE_SKIP";
        return "INTERNAL";
        return "REMOVE";
        return "SKIP";
        return "SEEK_ADJUSTMENT";
        return "SEEK";
        return "AUTO_TRANSITION";
    }

    private String n0(b$a p0, String p1, String p2, Throwable p3) {
        StringBuilder var1 = g.k(p1, " [");
        String var2 = this.s0(p0);
        StringBuilder var3 = var1.append(var2);
        String var4 = var1.toString();
        if ((p3 instanceof b0) == null || (p3 instanceof b0) == 0) {
            // jump to target [offset 22]
        }
        StringBuilder var8 = g.e(var4, ", errorCode=");
        String var9 = p3.a();
        StringBuilder var10 = var8.append(var9);
        String var11 = var8.toString();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 8]
        }
        String var15 = e.b(var11, ", ", p2);
        String var16 = s.e(p3);
        boolean var17 = TextUtils.isEmpty(var16);
        if (var17 != null && var17 != 0) {
            // jump to target [offset 26]
        }
        StringBuilder var21 = g.e(var15, "\n  ");
        String var22 = var16.replace("\n", "\n  ");
        StringBuilder var23 = var21.append(var22);
        StringBuilder var24 = var21.append(10);
        String var25 = var21.toString();
        String var26 = var25.concat("]");
        return var26;
    }

    private String s0(b$a p0) {
        new StringBuilder("window=");
        StringBuilder var2 = new StringBuilder("window=").append(p0.c);
        String var3 = new StringBuilder("window=").toString();
        if (p0.d == null || p0.d == 0) {
            // jump to target [offset 67]
        }
        StringBuilder var7 = g.e(var3, ", period=");
        int var8 = p0.b.b(p0.d.a);
        StringBuilder var9 = var7.append(var8);
        String var10 = var7.toString();
        boolean var11 = p0.d.b();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 36]
        }
        StringBuilder var15 = g.e(var10, ", adGroup=");
        StringBuilder var16 = var15.append(p0.d.b);
        String var17 = var15.toString();
        StringBuilder var18 = g.e(var17, ", ad=");
        StringBuilder var19 = var18.append(p0.d.c);
        String var20 = var18.toString();
        new StringBuilder("eventTime=");
        String var22 = a.E0(p0.a, r3);
        StringBuilder var23 = new StringBuilder("eventTime=").append(var22);
        StringBuilder var24 = new StringBuilder("eventTime=").append(", mediaPos=");
        String var25 = a.E0(p0.e, r3);
        String var26 = a0.c(new StringBuilder("eventTime="), var25, ", ", var20);
        return var26;
    }

    private static String y(j$a p0) {
        new StringBuilder();
        StringBuilder var2 = new StringBuilder().append(p0.a);
        StringBuilder var3 = new StringBuilder().append(",");
        StringBuilder var4 = new StringBuilder().append(p0.c);
        StringBuilder var5 = new StringBuilder().append(",");
        StringBuilder var6 = new StringBuilder().append(p0.b);
        StringBuilder var7 = new StringBuilder().append(",");
        StringBuilder var8 = new StringBuilder().append(p0.d);
        StringBuilder var9 = new StringBuilder().append(",");
        StringBuilder var10 = new StringBuilder().append(p0.e);
        StringBuilder var11 = new StringBuilder().append(",");
        StringBuilder var12 = new StringBuilder().append(p0.f);
        String var13 = new StringBuilder().toString();
        return var13;
    }

    private static String z0(int p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 23]
        }
        if (p0 == 1) {
            // jump to target [offset 17]
        }
        if (p0 == 2) {
            // jump to target [offset 11]
        }
        if (p0 == 3) {
            // jump to target [offset 5]
        }
        return "?";
        return "PLAYLIST_CHANGED";
        return "SEEK";
        return "AUTO";
        return "REPEAT";
    }

    public void A(b$a p0, n0 p1) {
        new StringBuilder("tracks [");
        String var2 = this.s0(p0);
        StringBuilder var3 = new StringBuilder("tracks [").append(var2);
        String var4 = new StringBuilder("tracks [").toString();
        this.J0(var4);
        x var6 = p1.a();
        int var7 = var6.size();
        if (0 >= var7) {
            // jump to target [offset 108]
        }
        Object var11 = var6.get(0);
        new StringBuilder("  group [ id=");
        k0 var13 = var11.a();
        StringBuilder var14 = new StringBuilder("  group [ id=").append(var13.b);
        String var15 = new StringBuilder("  group [ id=").toString();
        this.J0(var15);
        if (0 >= var11.a) {
            // jump to target [offset 68]
        }
        boolean var20 = var11.i(0);
        String var21 = a.G0(var20);
        int var22 = var11.c(0);
        String var23 = l0.d0(var22);
        new StringBuilder("    ");
        StringBuilder var25 = new StringBuilder("    ").append(var21);
        StringBuilder var26 = new StringBuilder("    ").append(" Track:");
        StringBuilder var27 = new StringBuilder("    ").append(0);
        StringBuilder var28 = new StringBuilder("    ").append(", ");
        s var29 = var11.b(0);
        String var30 = s.m(var29);
        StringBuilder var31 = new StringBuilder("    ").append(var30);
        StringBuilder var32 = new StringBuilder("    ").append(", supported=");
        StringBuilder var33 = new StringBuilder("    ").append(var23);
        String var34 = new StringBuilder("    ").toString();
        this.J0(var34);
        this.J0("  ]");
        if (0 != null && 0 != 0) {
            // jump to target [offset 59]
        }
        int var40 = var6.size();
        if (0 >= var40) {
            // jump to target [offset 53]
        }
        Object var44 = var6.get(0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 41]
        }
        if (0 >= var44.a) {
            // jump to target [offset 37]
        }
        boolean var51 = var44.i(0);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 28]
        }
        s var55 = var44.b(0);
        if (var55.l == null || var55.l == 0) {
            // jump to target [offset 20]
        }
        int var59 = var55.l.e();
        if (var59 <= 0) {
            // jump to target [offset 14]
        }
        this.J0("  Metadata [");
        this.O0(var55.l, "    ");
        this.J0("  ]");
        this.J0("]");
        return;
    }

    public final void B(b$a p0, String p1, long p2) {
        return;
    }

    public void C(b$a p0, String p1) {
        this.I0(p0, "videoDecoderReleased", p1);
        return;
    }

    public void D(b$a p0, boolean p1) {
        String var1 = Boolean.toString(p1);
        this.I0(p0, "loading", var1);
        return;
    }

    public final void E(b$a p0, boolean p1) {
        return;
    }

    public void F(b$a p0, int p1, long p2) {
        String var1 = Integer.toString(p1);
        this.I0(p0, "droppedFrames", var1);
        return;
    }

    public void G(b$a p0, String p1, long p2, long p3) {
        this.I0(p0, "videoDecoderInitialized", p1);
        return;
    }

    public void H(b$a p0, b0 p1) {
        String var1 = s.m(p1.c);
        this.I0(p0, "upstreamDiscarded", var1);
        return;
    }

    public void I(b$a p0) {
        this.H0(p0, "drmKeysRestored");
        return;
    }

    public final void J(b$a p0, int p1) {
        return;
    }

    public void J0(String p0) {
        s.b(this.a, p0);
        return;
    }

    public final void K(b$a p0, boolean p1, int p2) {
        return;
    }

    public void L(b$a p0, b0 p1) {
        this.L0(p0, "playerFailed", p1);
        return;
    }

    public void M(b$a p0, boolean p1, int p2) {
        new StringBuilder();
        StringBuilder var2 = new StringBuilder().append(p1);
        StringBuilder var3 = new StringBuilder().append(", ");
        String var4 = a.A0(p2);
        StringBuilder var5 = new StringBuilder().append(var4);
        String var6 = new StringBuilder().toString();
        this.I0(p0, "playWhenReady", var6);
        return;
    }

    public void M0(String p0) {
        s.c(this.a, p0);
        return;
    }

    public void N(b$a p0, int p1, int p2, boolean p3) {
        StringBuilder var1 = d.i("rendererIndex=", p1, ", ");
        String var2 = l0.v0(p2);
        StringBuilder var3 = var1.append(var2);
        StringBuilder var4 = var1.append(", ");
        StringBuilder var5 = var1.append(p3);
        String var6 = var1.toString();
        this.I0(p0, "rendererReady", var6);
        return;
    }

    public void O(b$a p0, y p1) {
        new StringBuilder("metadata [");
        String var2 = this.s0(p0);
        StringBuilder var3 = new StringBuilder("metadata [").append(var2);
        String var4 = new StringBuilder("metadata [").toString();
        this.J0(var4);
        this.O0(p1, "  ");
        this.J0("]");
        return;
    }

    public void P(b$a p0, Exception p1) {
        this.N0(p0, "drmSessionManagerError", p1);
        return;
    }

    public void Q(b$a p0, int p1) {
        String var1 = a.B0(p1);
        this.I0(p0, "playbackSuppressionReason", var1);
        return;
    }

    public final void R(b$a p0) {
        return;
    }

    public final void S(b$a p0, String p1, long p2) {
        return;
    }

    public final void U(b$a p0, y p1, b0 p2) {
        return;
    }

    public void V(b$a p0) {
        this.H0(p0, "drmKeysRemoved");
        return;
    }

    public void W(b$a p0, b p1) {
        this.H0(p0, "videoEnabled");
        return;
    }

    public void X(b$a p0) {
        this.H0(p0, "drmKeysLoaded");
        return;
    }

    public final void Y(b$a p0, y p1, b0 p2) {
        return;
    }

    public final void Z(b$a p0, d0$b p1) {
        return;
    }

    public void a(b$a p0, j$a p1) {
        String var1 = a.y(p1);
        this.I0(p0, "audioTrackInit", var1);
        return;
    }

    public final void a0(b$a p0, x p1) {
        return;
    }

    public final void b(b$a p0, long p1, int p2) {
        return;
    }

    public void b0(b$a p0, int p1) {
        String var1 = d.c(p1, "state=");
        this.I0(p0, "drmSessionAcquired", var1);
        return;
    }

    public final void c(d0 p0, b$b p1) {
        return;
    }

    public void c0(b$a p0) {
        this.H0(p0, "drmSessionReleased");
        return;
    }

    public final void d(b$a p0, Exception p1) {
        return;
    }

    public final void d0(b$a p0) {
        return;
    }

    public final void e(b$a p0, int p1, int p2, int p3, float p4) {
        return;
    }

    public final void e0(b$a p0, y p1, b0 p2, int p3) {
        return;
    }

    public void f(b$a p0, String p1, long p2, long p3) {
        this.I0(p0, "audioDecoderInitialized", p1);
        return;
    }

    public final void f0(b$a p0) {
        return;
    }

    public void g(b$a p0, d0$e p1, d0$e p2, int p3) {
        new StringBuilder("reason=");
        String var2 = a.T(p3);
        StringBuilder var3 = new StringBuilder("reason=").append(var2);
        StringBuilder var4 = new StringBuilder("reason=").append(", PositionInfo:old [");
        StringBuilder var5 = new StringBuilder("reason=").append(p1);
        StringBuilder var6 = new StringBuilder("reason=").append("], PositionInfo:new [");
        StringBuilder var7 = new StringBuilder("reason=").append(p2);
        StringBuilder var8 = new StringBuilder("reason=").append("]");
        String var9 = new StringBuilder("reason=").toString();
        this.I0(p0, "positionDiscontinuity", var9);
        return;
    }

    public void g0(b$a p0, float p1) {
        String var1 = Float.toString(p1);
        this.I0(p0, "volume", var1);
        return;
    }

    public void h(b$a p0, boolean p1) {
        String var1 = Boolean.toString(p1);
        this.I0(p0, "skipSilenceEnabled", var1);
        return;
    }

    public void h0(b$a p0, long p1) {
        long var1 = System.currentTimeMillis();
        long var2 = SystemClock.elapsedRealtime();
        new StringBuilder("since ");
        String var4 = a.E0(var2, r1);
        StringBuilder var5 = new StringBuilder("since ").append(var4);
        String var6 = new StringBuilder("since ").toString();
        this.I0(p0, "audioPositionAdvancing", var6);
        return;
    }

    public void i(b$a p0, y p1, b0 p2, IOException p3, boolean p4) {
        this.N0(p0, "loadError", p3);
        return;
    }

    public void i0(b$a p0, s0 p1) {
        new StringBuilder("w=");
        StringBuilder var2 = new StringBuilder("w=").append(p1.a);
        StringBuilder var3 = new StringBuilder("w=").append(", h=");
        StringBuilder var4 = new StringBuilder("w=").append(p1.b);
        String var5 = new StringBuilder("w=").toString();
        new StringBuilder(var5);
        if (p1.d == null || p1.d == 0) {
            // jump to target [offset 12]
        }
        StringBuilder var10 = new StringBuilder(var5).append(", par=");
        StringBuilder var11 = new StringBuilder(var5).append(p1.d);
        String var12 = new StringBuilder(var5).toString();
        this.I0(p0, "videoSize", var12);
        return;
    }

    public final void j(b$a p0, List p1) {
        return;
    }

    public void j0(b$a p0, s p1, c p2) {
        String var1 = s.m(p1);
        this.I0(p0, "audioInputFormat", var1);
        return;
    }

    public final void k(b$a p0, Exception p1) {
        return;
    }

    public void k0(b$a p0, int p1) {
        String var1 = Integer.toString(p1);
        this.I0(p0, "audioSessionId", var1);
        return;
    }

    public final void l(b$a p0, b0 p1) {
        return;
    }

    public void l0(b$a p0, j$a p1) {
        String var1 = a.y(p1);
        this.I0(p0, "audioTrackReleased", var1);
        return;
    }

    public void m(b$a p0, b p1) {
        this.H0(p0, "audioEnabled");
        return;
    }

    public void m0(b$a p0, b0 p1) {
        String var1 = s.m(p1.c);
        this.I0(p0, "downstreamFormat", var1);
        return;
    }

    public void n(b$a p0, v p1, int p2) {
        new StringBuilder("mediaItem [");
        String var2 = this.s0(p0);
        StringBuilder var3 = new StringBuilder("mediaItem [").append(var2);
        StringBuilder var4 = new StringBuilder("mediaItem [").append(", reason=");
        String var5 = a.z0(p2);
        StringBuilder var6 = new StringBuilder("mediaItem [").append(var5);
        StringBuilder var7 = new StringBuilder("mediaItem [").append("]");
        String var8 = new StringBuilder("mediaItem [").toString();
        this.J0(var8);
        return;
    }

    public void o(b$a p0, String p1) {
        this.I0(p0, "audioDecoderReleased", p1);
        return;
    }

    public final void o0(b$a p0, j p1) {
        return;
    }

    public void p(b$a p0, s p1, c p2) {
        String var1 = s.m(p1);
        this.I0(p0, "videoInputFormat", var1);
        return;
    }

    public void p0(b$a p0, int p1) {
        String var1 = a.C0(p1);
        this.I0(p0, "repeatMode", var1);
        return;
    }

    public final void q(b$a p0, int p1, boolean p2) {
        return;
    }

    public void q0(b$a p0, b p1) {
        this.H0(p0, "audioDisabled");
        return;
    }

    public final void r(b$a p0, Exception p1) {
        return;
    }

    public void r0(b$a p0, b p1) {
        this.H0(p0, "videoDisabled");
        return;
    }

    public final void s(b$a p0, y p1, b0 p2) {
        return;
    }

    public void t(b$a p0, c0 p1) {
        String var1 = p1.toString();
        this.I0(p0, "playbackParameters", var1);
        return;
    }

    public void t0(b$a p0, Object p1, long p2) {
        String var1 = String.valueOf(p1);
        this.I0(p0, "renderedFirstFrame", var1);
        return;
    }

    public final void u(b$a p0, m0 p1) {
        return;
    }

    public void u0(b$a p0, int p1, long p2, long p3) {
        new StringBuilder();
        StringBuilder var2 = new StringBuilder().append(p1);
        StringBuilder var3 = new StringBuilder().append(", ");
        StringBuilder var4 = new StringBuilder().append(p2, r5);
        StringBuilder var5 = new StringBuilder().append(", ");
        StringBuilder var6 = new StringBuilder().append(p3, r7);
        String var7 = new StringBuilder().toString();
        this.K0(p0, "audioTrackUnderrun", var7, 0);
        return;
    }

    public void v(b$a p0, c p1) {
        new StringBuilder();
        StringBuilder var2 = new StringBuilder().append(p1.a);
        StringBuilder var3 = new StringBuilder().append(",");
        StringBuilder var4 = new StringBuilder().append(p1.b);
        StringBuilder var5 = new StringBuilder().append(",");
        StringBuilder var6 = new StringBuilder().append(p1.c);
        StringBuilder var7 = new StringBuilder().append(",");
        StringBuilder var8 = new StringBuilder().append(p1.d);
        String var9 = new StringBuilder().toString();
        this.I0(p0, "audioAttributes", var9);
        return;
    }

    public void v0(b$a p0, int p1, int p2) {
        String var1 = e.i(p1, p2, "w=", ", h=");
        this.I0(p0, "surfaceSize", var1);
        return;
    }

    public void w(b$a p0, int p1) {
        String var1 = a.D0(p1);
        this.I0(p0, "state", var1);
        return;
    }

    public void w0(b$a p0, int p1) {
        int var1 = p0.b.i();
        int var2 = p0.b.p();
        new StringBuilder("timeline [");
        String var4 = this.s0(p0);
        StringBuilder var5 = new StringBuilder("timeline [").append(var4);
        StringBuilder var6 = new StringBuilder("timeline [").append(", periodCount=");
        StringBuilder var7 = new StringBuilder("timeline [").append(var1);
        StringBuilder var8 = new StringBuilder("timeline [").append(", windowCount=");
        StringBuilder var9 = new StringBuilder("timeline [").append(var2);
        StringBuilder var10 = new StringBuilder("timeline [").append(", reason=");
        String var11 = a.F0(p1);
        StringBuilder var12 = new StringBuilder("timeline [").append(var11);
        String var13 = new StringBuilder("timeline [").toString();
        this.J0(var13);
        int var15 = Math.min(var1, 3);
        if (0 >= var15) {
            // jump to target [offset 42]
        }
        i0$b var19 = p0.b.f(0, this.c);
        new StringBuilder("  period [");
        long var21 = this.c.j();
        String var22 = a.E0(var21, r7);
        StringBuilder var23 = new StringBuilder("  period [").append(var22);
        StringBuilder var24 = new StringBuilder("  period [").append("]");
        String var25 = new StringBuilder("  period [").toString();
        this.J0(var25);
        if (var1 <= var25) {
            // jump to target [offset 5]
        }
        this.J0("  ...");
        int var31 = Math.min(var2, var25);
        if (0 >= var31) {
            // jump to target [offset 66]
        }
        i0$c var35 = p0.b.n(0, this.b);
        new StringBuilder("  window [");
        long var37 = this.b.d();
        String var38 = a.E0(var37, r7);
        StringBuilder var39 = new StringBuilder("  window [").append(var38);
        StringBuilder var40 = new StringBuilder("  window [").append(", seekable=");
        StringBuilder var41 = new StringBuilder("  window [").append(this.b.h);
        StringBuilder var42 = new StringBuilder("  window [").append(", dynamic=");
        StringBuilder var43 = new StringBuilder("  window [").append(this.b.i);
        StringBuilder var44 = new StringBuilder("  window [").append("]");
        String var45 = new StringBuilder("  window [").toString();
        this.J0(var45);
        if (var2 <= var25) {
            // jump to target [offset 5]
        }
        this.J0("  ...");
        this.J0("]");
        return;
    }

    public void x(b$a p0, boolean p1) {
        String var1 = Boolean.toString(p1);
        this.I0(p0, "shuffleModeEnabled", var1);
        return;
    }

    public void x0(b$a p0, boolean p1) {
        String var1 = Boolean.toString(p1);
        this.I0(p0, "isPlaying", var1);
        return;
    }

    public final void y0(b$a p0, b p1) {
        return;
    }

    public final void z(b$a p0, int p1, long p2, long p3) {
        return;
    }
}
