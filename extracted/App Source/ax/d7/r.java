// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.r (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.content.BroadcastReceiver;
import android.content.DialogInterface;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaControllerCompat;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import androidx.lifecycle.g;
import ax.b2.f;
import ax.de.d;
import ax.n.e;
import com.google.android.material.bottomsheet.a;
import com.google.android.material.button.MaterialButton;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

final class r extends a {

    private final e A0;
    private final View B0;
    private final ListView C0;
    private MediaControllerCompat D0;
    private t1 E0;
    private r$n F0;
    private d G0;
    private Runnable H0;
    private boolean I0;
    private String J0;
    private boolean K0;
    private String L0;
    private int M0;
    private boolean N0;
    private boolean O0;
    private String P0;
    private boolean Q0;
    private AtomicBoolean R0;
    private final Runnable S0;
    private List T0;
    private List U0;
    private final g V0;
    private final MediaControllerCompat$a W0;
    private final BroadcastReceiver X0;
    private final Runnable Y0;
    private final BroadcastReceiver Z0;

    public r(e p0, String p1, Runnable p2) {
        new a(p0, 2132017544);
        new a(p0, 2132017544).K0 = 1;
        new a(p0, 2132017544).M0 = -1;
        new a(p0, 2132017544).Q0 = 1;
        new h(new a(p0, 2132017544));
        new a(p0, 2132017544).S0 = new h(new a(p0, 2132017544));
        new i(new a(p0, 2132017544));
        new a(p0, 2132017544).V0 = new i(new a(p0, 2132017544));
        new r$e(new a(p0, 2132017544));
        new a(p0, 2132017544).W0 = new r$e(new a(p0, 2132017544));
        new r$f(new a(p0, 2132017544));
        new a(p0, 2132017544).X0 = new r$f(new a(p0, 2132017544));
        new j(new a(p0, 2132017544));
        new a(p0, 2132017544).Y0 = new j(new a(p0, 2132017544));
        new r$g(new a(p0, 2132017544));
        new a(p0, 2132017544).Z0 = new r$g(new a(p0, 2132017544));
        new a(p0, 2132017544).A0 = p0;
        LayoutInflater var18 = new a(p0, 2132017544).getLayoutInflater();
        View var19 = var18.inflate(2131558645, 0);
        new a(p0, 2132017544).B0 = var19;
        new a(p0, 2132017544).setContentView(var19);
        View var22 = new a(p0, 2132017544).findViewById(2131362120);
        ViewParent var23 = var22.getParent();
        new k(new a(p0, 2132017544), p0);
        var23.addOnLayoutChangeListener(new k(new a(p0, 2132017544), p0));
        View var26 = var19.findViewById(2131362755);
        new a(p0, 2132017544).C0 = var26;
        View var28 = var19.findViewById(2131362756);
        var28.setText(p1);
        View var30 = var19.findViewById(2131362741);
        new r$h(new a(p0, 2132017544));
        var30.setOnClickListener(new r$h(new a(p0, 2132017544)));
        if (p2 == null || p2 == 0) {
            // jump to target [offset 5]
        }
        new a(p0, 2132017544).z0(p2);
        View var37 = var19.findViewById(2131362748);
        var37.setVisibility(8);
        new l(new a(p0, 2132017544));
        new a(p0, 2132017544).setOnShowListener(new l(new a(p0, 2132017544)));
        View var41 = var19.findViewById(2131362757);
        new r$i(new a(p0, 2132017544));
        var41.setOnClickListener(new r$i(new a(p0, 2132017544)));
        View var44 = var19.findViewById(2131362753);
        new r$j(new a(p0, 2132017544));
        var44.setOnClickListener(new r$j(new a(p0, 2132017544)));
        return;
    }

    public static void A(r p0) {
        p0.h0();
        return;
    }

    private static void A0(MaterialButton p0, boolean p1) {
        Drawable var1 = p0.getIcon();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 12]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 5]
        }
        var1.setAlpha(77);
        return;
    }

    public static boolean B(r p0, x p1, MenuItem p2) {
        boolean var1 = p0.n0(p1, p2);
        return var1;
    }

    private static void B0(TextView p0, String p1) {
        int var1 = g.a(p1);
        p0.setCompoundDrawablesRelativeWithIntrinsicBounds(var1, 0, 0, 0);
        return;
    }

    public static void C(r p0) {
        p0.L0();
        return;
    }

    public static void D(r p0) {
        p0.M0();
        return;
    }

    public static void E(r p0) {
        p0.q0();
        return;
    }

    public static r$n F(r p0) {
        return p0.F0;
    }

    private void F0(int p0) {
        this.C0.clearChoices();
        if (p0 < 0) {
            // jump to target [offset 8]
        }
        this.C0.setItemChecked(p0, 1);
        return;
    }

    public static void G(TextView p0, String p1) {
        r.B0(p0, p1);
        return;
    }

    public static boolean H(r p0) {
        return p0.O0;
    }

    private MaterialButton H0(int p0) {
        View var1 = this.B0.findViewById(2131362754);
        var1.setText(p0);
        View var3 = this.B0.findViewById(2131362736);
        var3.setVisibility(0);
        return var1;
    }

    public static AtomicBoolean I(r p0) {
        return p0.R0;
    }

    private void I0(View p0, x p1) {
        Context var1 = this.getContext();
        new o0(var1, p0);
        MenuItem var3 = new o0(var1, p0).b.add(2131952303);
        new p(this, p1);
        MenuItem var5 = var3.setOnMenuItemClickListener(new p(this, p1));
        boolean var6 = new o0(var1, p0).d.b();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 3]
        }
        return;
        if (new o0(var1, p0).d.e == null || new o0(var1, p0).d.e == 0) {
            // jump to target [offset 7]
        }
        new o0(var1, p0).d.d(0, 0, 0, 0);
        return;
        d.u("MenuPopupHelper cannot be used without an anchor");
        return;
    }

    public static AtomicBoolean J(r p0, AtomicBoolean p1) {
        p0.R0 = p1;
        return p1;
    }

    private static boolean J0(PlaybackStateCompat p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var5 = p0.l();
        if (var5 == 3) {
            // jump to target [offset 11]
        }
        if (var5 == 6) {
            // jump to target [offset 8]
        }
        if (var5 != 8) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
    }

    public static boolean K(r p0) {
        return p0.I0;
    }

    private void K0() {
        if (this.T0 != null && this.T0 != 0) {
            // jump to target [offset 3]
        }
        return;
        if (this.D0 != null && this.D0 != 0) {
            // jump to target [offset 4]
        }
        PlaybackStateCompat var8 = 0.e();
        if (this.D0 != null && this.D0 != 0) {
            // jump to target [offset 4]
        }
        MediaMetadataCompat var12 = 0.d();
        boolean var13 = this.g0(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 104]
        }
        if (this.U0 == null || this.U0 == 0) {
            // jump to target [offset 38]
        }
        if (var8 == null || var8 == 0) {
            // jump to target [offset 36]
        }
        int var23 = this.U0.size();
        if (0 >= var23) {
            // jump to target [offset 27]
        }
        Object var27 = this.U0.get(0);
        long var28 = var27.d();
        long var29 = var8.c();
        if (r10 != null && r10 != 0) {
            // jump to target [offset 4]
        }
        if (0 >= 0) {
            // jump to target [offset 62]
        }
        MediaDescriptionCompat var36 = var12.e();
        String var37 = var36.f();
        String var38 = r.r0(var37);
        boolean var39 = var38.isEmpty();
        if (var39 != null && var39 != 0) {
            // jump to target [offset 44]
        }
        ListAdapter var43 = this.C0.getAdapter();
        int var44 = var43.getCount();
        if (0 >= var44) {
            // jump to target [offset 31]
        }
        ListAdapter var48 = this.C0.getAdapter();
        Object var49 = var48.getItem(0);
        String var50 = var49.f.toString();
        boolean var51 = var38.equals(var50);
        if (var51 == null || var51 == 0) {
            // jump to target [offset 4]
        }
        d var55 = d.b(this.A0);
        d$b var56 = var55.i(this.J0);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 9]
        }
        String var60 = r.r0(var56.b);
        if (var56 == null || var56 == 0) {
            // jump to target [offset 6]
        }
        this.E0.k(this.C0, 0, 0L, r9);
        if (0 < 0) {
            // jump to target [offset 4]
        }
        int var68 = this.f0();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 11]
        }
        int var72 = var8.l();
        if (var72 != 3) {
            // jump to target [offset 4]
        }
        boolean var76 = this.E0.g(0, 0);
        if (0 < 0) {
            // jump to target [offset 11]
        }
        if (var68 != 0) {
            // jump to target [offset 9]
        }
        boolean var83 = r.J0(var8);
        if (var83 == null || var83 == 0) {
            // jump to target [offset 3]
        }
        boolean var87 = this.E0.i(var68, 1);
        if (var76 != null && var76 != 0) {
            // jump to target [offset 4]
        }
        if (var87 == null || var87 == 0) {
            // jump to target [offset 7]
        }
        this.E0.notifyDataSetChanged();
        this.C0.clearChoices();
        if (0 < 0) {
            // jump to target [offset 7]
        }
        this.C0.setItemChecked(0, 1);
        if (var68 < 0) {
            // jump to target [offset 14]
        }
        x var103 = this.E0.d(var68);
        String var104 = var103.f.toString();
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 19]
        }
        if (var68 < 0) {
            // jump to target [offset 17]
        }
        if (var68 != this.M0) {
            // jump to target [offset 10]
        }
        boolean var114 = Objects.equals(var104, this.L0);
        if (var114 != null && var114 != 0) {
            // jump to target [offset 5]
        }
        this.u0(var68, var104);
        this.L0 = var104;
        this.M0 = var68;
        // ... (3 additional opcodes)
    }

    public static boolean L(r p0) {
        return p0.K0;
    }

    private void L0() {
        View var1 = this.B0.findViewById(2131362757);
        View var2 = this.B0.findViewById(2131362753);
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 4]
        }
        var1.setEnabled(0);
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 4]
        }
        var2.setEnabled(0);
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 10]
        }
        int var14 = this.D0.i();
        if (var14 != 1) {
            // jump to target [offset 4]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 6]
        }
        var1.setText(2131952626);
        r.A0(var1, 0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        String var26 = this.A0.getString(2131952627);
        var1.setContentDescription(var26);
        if (this.D0 != null && this.D0 != 0) {
            // jump to target [offset 4]
        }
        int var31 = 0.g();
        if (var31 != 2) {
            // jump to target [offset 6]
        }
        if (var31 != 1) {
            // jump to target [offset 9]
        }
        if (var31 != 3) {
            // jump to target [offset 9]
        }
        var2.setText(2131952558);
        var2.setIconResource(2131231212);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 6]
        }
        if (var31 == -1) {
            // jump to target [offset 3]
        }
        r.A0(var2, 1);
        String var50 = this.A0.getString(2131952558);
        var2.setContentDescription(var50);
        return;
    }

    public static boolean M(r p0, MediaMetadataCompat p1) {
        boolean var1 = p0.g0(p1);
        return var1;
    }

    private void M0() {
        if (this.T0 != null && this.T0 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.U0 = 0;
        if (this.D0 != null && this.D0 != 0) {
            // jump to target [offset 4]
        }
        MediaMetadataCompat var9 = 0.d();
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 15]
        }
        boolean var13 = this.g0(var9);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 9]
        }
        List var17 = this.D0.f();
        if (0 == null || 0 == 0) {
            // jump to target [offset 125]
        }
        boolean var21 = 0.isEmpty();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 119]
        }
        new HashMap();
        Iterator var26 = this.T0.iterator();
        boolean var27 = var26.hasNext();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 18]
        }
        Object var31 = var26.next();
        String var32 = var31.f.toString();
        Object var33 = new HashMap().put(var32, var31);
        boolean var34 = this.p0(0, new HashMap());
        if (var34 != null && var34 != 0) {
            // jump to target [offset 12]
        }
        boolean var38 = "temporary_playlist".equals(this.J0);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 70]
        }
        new ArrayList();
        this.U0 = new ArrayList();
        new ArrayList();
        Iterator var45 = 0.iterator();
        boolean var46 = var45.hasNext();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 48]
        }
        Object var50 = var45.next();
        MediaDescriptionCompat var51 = var50.c();
        String var52 = var51.f();
        String var53 = r.r0(var52);
        Object var54 = new HashMap().get(var53);
        if (var54 != null && var54 != 0) {
            // jump to target [offset 10]
        }
        MediaDescriptionCompat var58 = var50.c();
        x var59 = x.b(var58);
        if (var59 != null && var59 != 0) {
            // jump to target [offset 3]
        }
        boolean var63 = this.U0.add(var50);
        boolean var64 = new ArrayList().add(var59);
        if (this.E0 != null && this.E0 != 0) {
            // jump to target [offset 56]
        }
        Context var68 = this.getContext();
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 16]
        }
        boolean var72 = g.c(this.J0);
        if (var72 == null || var72 == 0) {
            // jump to target [offset 8]
        }
        new m(this);
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 7]
        }
        new n(this);
        new t1(var68, new ArrayList(), 0, new n(this));
        this.E0 = new t1(var68, new ArrayList(), 0, new n(this));
        new t1(var68, new ArrayList(), 0, new n(this)).j(this.I0);
        this.C0.setAdapter(this.E0);
        new t1(var68, new ArrayList(), 0, new n(this)).h(this.C0);
        this.K0();
        return;
    }

    public static String N(String p0) {
        String var1 = r.r0(p0);
        return var1;
    }

    public static t1 O(r p0) {
        return p0.E0;
    }

    public static boolean P(PlaybackStateCompat p0) {
        boolean var1 = r.J0(p0);
        return var1;
    }

    public static int Q(r p0) {
        int var1 = p0.f0();
        return var1;
    }

    public static void R(r p0, int p1) {
        p0.s0(p1);
        return;
    }

    public static List S(r p0) {
        return p0.U0;
    }

    public static String T(r p0) {
        return p0.J0;
    }

    public static e U(r p0) {
        return p0.A0;
    }

    public static String V(r p0) {
        return p0.P0;
    }

    public static String W(r p0, String p1) {
        p0.P0 = p1;
        return p1;
    }

    public static ListView X(r p0) {
        return p0.C0;
    }

    public static void Y(r p0) {
        p0.K0();
        return;
    }

    public static MediaControllerCompat Z(r p0) {
        return p0.D0;
    }

    public static MediaControllerCompat a0(r p0, MediaControllerCompat p1) {
        p0.D0 = p1;
        return p1;
    }

    public static void b0(r p0) {
        p0.e0();
        return;
    }

    public static Runnable c0(r p0) {
        return p0.Y0;
    }

    public static View d0(r p0) {
        return p0.B0;
    }

    private void e0() {
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 7]
        }
        this.D0.n(this.W0);
        MediaControllerCompat var5 = MediaControllerCompat.c(this.A0);
        this.D0 = var5;
        if (var5 == null || var5 == 0) {
            // jump to target [offset 7]
        }
        var5.k(this.W0);
        this.L0();
        this.M0();
        return;
    }

    private int f0() {
        d var1 = d.b(this.A0);
        d$b var2 = var1.i(this.J0);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 3]
        }
        return -1;
        String var7 = r.r0(var2.b);
        int var8 = this.E0.getCount();
        if (0 >= var8) {
            // jump to target [offset 24]
        }
        x var12 = this.E0.d(0);
        String var13 = var12.f.toString();
        boolean var14 = var7.equals(var13);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return -1;
    }

    private boolean g0(MediaMetadataCompat p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 20]
        }
        if (this.J0 == null || this.J0 == 0) {
            // jump to target [offset 16]
        }
        String var7 = p0.j("__PLAYLIST_ID__");
        boolean var8 = this.J0.equals(var7);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void h0() {
        this.w0(1);
        return;
    }

    private void i0(f p0, e$a p1) {
        if (p1 != e$a.ON_DESTROY) {
            // jump to target [offset 5]
        }
        this.dismiss();
        return;
    }

    private void j0() {
        boolean var1 = this.isShowing();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        if (this.T0 == null || this.T0 == 0) {
            // jump to target [offset 5]
        }
        this.K0();
        return;
    }

    private void k0(e p0, View p1, int p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9) {
        if (p5 > 0) {
            // jump to target [offset 3]
        }
        Resources var4 = p0.getResources();
        DisplayMetrics var5 = var4.getDisplayMetrics();
        if (var5.density >= 0) {
            // jump to target [offset 3]
        }
        int var9 = Math.min(var5.heightPixels, p5);
        ViewGroup$LayoutParams var10 = this.B0.getLayoutParams();
        if (var10.height == var9) {
            // jump to target [offset 9]
        }
        var10.height = var9;
        this.B0.setLayoutParams(var10);
        return;
    }

    private void l0(DialogInterface p0) {
        BottomSheetBehavior var1 = this.n();
        var1.W(3);
        return;
    }

    private void m0(int p0, String p1) {
        boolean var1 = this.isShowing();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 141]
        }
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 137]
        }
        if (p0 != this.M0) {
            // jump to target [offset 133]
        }
        boolean var11 = Objects.equals(p1, this.L0);
        if (var11 != null && var11 != 0) {
            // jump to target [offset 4]
        }
        int var15 = this.C0.getHeight();
        int var16 = this.C0.getPaddingTop();
        int var17 = this.C0.getPaddingBottom();
        if (var15 <= 0) {
            // jump to target [offset 101]
        }
        int var21 = this.C0.getChildCount();
        if (var21 != null && var21 != 0) {
            // jump to target [offset 3]
        }
        int var25 = this.C0.getFirstVisiblePosition();
        View var26 = this.C0.getChildAt(var25);
        if (this.N0 == null || this.N0 == 0) {
            // jump to target [offset 36]
        }
        if (var26 == null || var26 == 0) {
            // jump to target [offset 34]
        }
        int var33 = var26.getTop();
        int var34 = this.C0.getPaddingTop();
        if (var33 < var34) {
            // jump to target [offset 22]
        }
        int var38 = var26.getBottom();
        int var39 = this.C0.getHeight();
        int var40 = this.C0.getPaddingBottom();
        if (var38 > var39) {
            // jump to target [offset 3]
        }
        if (var26 == null || var26 == 0) {
            // jump to target [offset 7]
        }
        int var47 = var26.getHeight();
        View var48 = this.C0.getChildAt(0);
        int var49 = Math.max(0, var15);
        if (this.N0 == null || this.N0 == 0) {
            // jump to target [offset 8]
        }
        this.C0.smoothScrollToPositionFromTop(p0, var49, 250);
        return;
        this.C0.setSelectionFromTop(p0, var49);
        this.N0 = 1;
        return;
    }

    private boolean n0(x p0, MenuItem p1) {
        new q(this);
        q1.y1(this.A0, this.J0, p0, new q(this));
        return 1;
    }

    private void o0(List p0) {
        boolean var1 = this.isShowing();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.T0 = p0;
        this.M0();
        return;
    }

    private boolean p0(List p0, Map p1) {
        int var1 = p0.size();
        int var2 = this.T0.size();
        if (var1 == var2) {
            // jump to target [offset 3]
        }
        return 0;
        Iterator var7 = p0.iterator();
        boolean var8 = var7.hasNext();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 27]
        }
        Object var12 = var7.next();
        MediaDescriptionCompat var13 = var12.c();
        String var14 = var13.f();
        String var15 = r.r0(var14);
        boolean var16 = p1.containsKey(var15);
        if (var16 != null && var16 != 0) {
            // jump to target [offset -28]
        }
        return 0;
        return 1;
    }

    private void q0() {
        boolean var1 = this.isShowing();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        if (this.O0 == null || this.O0 == 0) {
            // jump to target [offset 10]
        }
        if (this.Q0 == null || this.Q0 == 0) {
            // jump to target [offset 16]
        }
        this.cancel();
        return;
        this.dismiss();
        if (this.H0 == null || this.H0 == 0) {
            // jump to target [offset 5]
        }
        this.H0.run();
        return;
    }

    private static String r0(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 14]
        }
        boolean var4 = p0.isEmpty();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        String var8 = k.m(p0);
        return var8;
        return "";
    }

    public static void s(r p0, List p1) {
        p0.o0(p1);
        return;
    }

    private void s0(int p0) {
        if (this.K0 == null || this.K0 == 0) {
            // jump to target [offset 128]
        }
        if (this.I0 != null && this.I0 != 0) {
            // jump to target [offset 124]
        }
        if (p0 < 0) {
            // jump to target [offset 122]
        }
        int var10 = this.E0.getCount();
        if (p0 < var10) {
            // jump to target [offset 3]
        }
        if (this.D0 != null && this.D0 != 0) {
            // jump to target [offset 4]
        }
        MediaMetadataCompat var17 = 0.d();
        if (this.D0 != null && this.D0 != 0) {
            // jump to target [offset 3]
        }
        PlaybackStateCompat var21 = this.D0.e();
        x var22 = this.E0.d(p0);
        String var23 = var22.f.toString();
        boolean var24 = this.g0(var17);
        if (var24 == null || var24 == 0) {
            // jump to target [offset 44]
        }
        MediaDescriptionCompat var28 = var17.e();
        String var29 = var28.f();
        String var30 = r.r0(var29);
        boolean var31 = var23.equals(var30);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 26]
        }
        boolean var35 = r.J0(var21);
        if (var35 == null || var35 == 0) {
            // jump to target [offset 10]
        }
        MediaControllerCompat$e var39 = this.D0.j();
        var39.a();
        return;
        MediaControllerCompat$e var42 = this.D0.j();
        var42.b();
        return;
        int var45 = this.f0();
        if (var42 != var45) {
            // jump to target [offset 27]
        }
        d var49 = d.b(this.A0);
        d$b var50 = var49.i(this.J0);
        if (var50 == null || var50 == 0) {
            // jump to target [offset 13]
        }
        q1.r1(this.A0, this.J0, -1, var50.c, 0);
        return;
    }

    public static void t(r p0, View p1, x p2) {
        p0.I0(p1, p2);
        return;
    }

    public static void u(r p0, int p1) {
        p0.s0(p1);
        return;
    }

    private void u0(int p0, String p1) {
        new o(this, p0, p1);
        a0.a(this.C0, new o(this, p0, p1));
        return;
    }

    public static void v(r p0, DialogInterface p1) {
        p0.l0(p1);
        return;
    }

    public static void w(r p0, f p1, e$a p2) {
        p0.i0(p1, p2);
        return;
    }

    private void w0(boolean p0) {
        this.Q0 = p0;
        View var2 = this.B0.findViewById(2131362741);
        var2.setEnabled(p0);
        View var4 = this.B0.findViewById(2131362742);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        var4.setVisibility(4);
        this.setCancelable(p0);
        BottomSheetBehavior var10 = this.n();
        var10.T0 = p0;
        return;
    }

    public static void x(r p0, e p1, View p2, int p3, int p4, int p5, int p6, int p7, int p8, int p9, int p10) {
        p0.k0(p1, p2, p3, p4, p5, p6, p7, p8, p9, p10);
        return;
    }

    public static void y(r p0, int p1, String p2) {
        p0.m0(p1, p2);
        return;
    }

    public static void z(r p0) {
        p0.j0();
        return;
    }

    private void z0(Runnable p0) {
        this.H0 = p0;
        OnBackPressedDispatcher var2 = this.getOnBackPressedDispatcher();
        new r$k(this, 1);
        Class var4 = var2.getClass();
        var2.b.addLast(new r$k(this, 1));
        new OnBackPressedDispatcher$c(var2, new r$k(this, 1));
        new r$k(this, 1).a(new OnBackPressedDispatcher$c(var2, new r$k(this, 1)));
        var2.e();
        new i(0, var2, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        new r$k(this, 1).k(new i(0, var2, OnBackPressedDispatcher.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0));
        new r$l(this);
        new d(new r$l(this), this.B0);
        this.G0 = new d(new r$l(this), this.B0);
        return;
    }

    public void C0(List p0, String p1, r$o p2) {
        new ArrayList(p0);
        new r$n(this, new ArrayList(p0), p2);
        this.F0 = new r$n(this, new ArrayList(p0), p2);
        this.C0.setAdapter(new r$n(this, new ArrayList(p0), p2));
        new r$m(this, p2);
        this.C0.setOnItemClickListener(new r$m(this, p2));
        int var7 = this.F0.c(p1);
        this.F0(var7);
        return;
    }

    public void D0(Runnable p0) {
        View var1 = this.B0.findViewById(2131362751);
        var1.setVisibility(0);
        View var3 = this.B0.findViewById(2131362750);
        new r$c(this, p0);
        var3.setOnClickListener(new r$c(this, p0));
        return;
    }

    public void E0(boolean p0) {
        this.I0 = p0;
        View var2 = this.B0.findViewById(2131362750);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        var2.setVisibility(0);
        View var7 = this.B0.findViewById(2131362752);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 3]
        }
        var7.setVisibility(8);
        this.C0.setEnabled(8);
        if (this.E0 == null || this.E0 == 0) {
            // jump to target [offset 7]
        }
        this.E0.j(p0);
        return;
    }

    public void G0(String p0, List p1, boolean p2) {
        this.K0 = p2;
        this.J0 = p0;
        this.L0 = 0;
        this.M0 = -1;
        this.N0 = 0;
        this.T0 = p1;
        View var7 = this.B0.findViewById(2131362756);
        r.B0(var7, p0);
        View var9 = this.B0.findViewById(2131362748);
        if (p2 == null || p2 == 0) {
            // jump to target [offset 3]
        }
        var9.setVisibility(8);
        new r$d(this);
        this.C0.setOnItemClickListener(new r$d(this));
        this.M0();
        return;
    }

    public void cancel() {
        if (this.O0 == null || this.O0 == 0) {
            // jump to target [offset 10]
        }
        if (this.R0 == null || this.R0 == 0) {
            // jump to target [offset 6]
        }
        this.R0.set(1);
        super.cancel();
        return;
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.G0 == null || this.G0 == 0) {
            // jump to target [offset 14]
        }
        if (this.G0.a == null || this.G0.a == 0) {
            // jump to target [offset 10]
        }
        this.G0.a.b(this.G0.b, this.G0.c, 1);
        return;
    }

    public void onDetachedFromWindow() {
        if (this.G0 == null || this.G0 == 0) {
            // jump to target [offset 11]
        }
        if (this.G0.a == null || this.G0.a == 0) {
            // jump to target [offset 7]
        }
        this.G0.a.c(this.G0.c);
        super.onDetachedFromWindow();
        return;
    }

    public void onStart() {
        super.onStart();
        e var2 = this.A0.getLifecycle();
        var2.a(this.V0);
        a var4 = a.b(this.A0);
        new IntentFilter("local.intent.action.ACTION_MEDIA_CONTROLLER_CHANGED");
        var4.c(new IntentFilter("local.intent.action.ACTION_MEDIA_CONTROLLER_CHANGED"), this.X0);
        new IntentFilter("local.intent.action.LOCAL_PLAYLIST_SAVE");
        new IntentFilter("local.intent.action.LOCAL_PLAYLIST_SAVE").addAction("local.intent.action.LOCAL_PLAYLIST_CLEAR");
        a var9 = a.b(this.A0);
        var9.c(new IntentFilter("local.intent.action.LOCAL_PLAYLIST_SAVE"), this.Z0);
        this.e0();
        return;
    }

    public void onStop() {
        boolean var1 = this.B0.removeCallbacks(this.S0);
        e var2 = this.A0.getLifecycle();
        var2.c(this.V0);
        a var4 = a.b(this.A0);
        var4.e(this.X0);
        a var6 = a.b(this.A0);
        var6.e(this.Z0);
        boolean var8 = this.B0.removeCallbacks(this.Y0);
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 7]
        }
        this.D0.n(this.W0);
        this.D0 = 0;
        super.onStop();
        return;
    }

    public void t0(String p0, String p1) {
        if (this.F0 != null && this.F0 != 0) {
            // jump to target [offset 3]
        }
        return;
        int var5 = this.F0.c(p0);
        if (var5 < 0) {
            // jump to target [offset 13]
        }
        Object var9 = this.F0.getItem(var5);
        this.F0.remove(var9);
        int var11 = this.F0.c(p1);
        this.F0(var11);
        return;
    }

    public void v0(int p0, Runnable p1) {
        MaterialButton var1 = this.H0(p0);
        new r$a(this, p1);
        var1.setOnClickListener(new r$a(this, p1));
        return;
    }

    public void x0(boolean p0) {
        this.O0 = p0;
        View var2 = this.B0.findViewById(2131362754);
        var2.setEnabled(2131362754);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        String var7 = this.A0.getString(2131952246);
        var2.setText(var7);
        View var9 = this.B0.findViewById(2131362737);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        var9.setVisibility(8);
        boolean var14 = this.B0.removeCallbacks(this.S0);
        this.w0(this.B0);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 11]
        }
        boolean var19 = this.B0.postDelayed(this.S0, 3000L, 2131952246);
        return;
    }

    public void y0(Consumer p0) {
        MaterialButton var1 = this.H0(2131952246);
        Context var2 = this.getContext();
        int var3 = b.b(var2, 2131100767);
        ColorStateList var4 = ColorStateList.valueOf(var3);
        var1.setBackgroundTintList(var4);
        var1.setStrokeWidth(0);
        ColorStateList var7 = ColorStateList.valueOf(603979776);
        var1.setRippleColor(var7);
        Context var9 = this.getContext();
        int var10 = b.b(var9, 2131100764);
        var1.setTextColor(var10);
        String var12 = this.A0.getString(2131952246);
        var1.setContentDescription(var12);
        new r$b(this, p0);
        var1.setOnClickListener(new r$b(this, p0));
        return;
    }
}
