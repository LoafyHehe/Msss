// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.texteditor.TextEditorActivity (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ProgressBar;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.m;
import ax.cn.d;
import ax.cn.k0;
import ax.cn.y;
import ax.cn.z;
import ax.eo.b;
import ax.lo.a;
import ax.m6.d;
import ax.q0.b;
import ax.u6.k;
import ax.v6.p;
import ax.vn.g;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.k;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.logging.Logger;

public class TextEditorActivity extends d implements p$c {

    private static final Logger K0;
    private Charset A0;
    private String B0;
    private k C0;
    private k D0;
    private int E0;
    private TextEditorActivity$e F0;
    private m G0;
    private String H0;
    private String I0;
    private int J0;
    private b X;
    private int Y;
    private s Z;
    private boolean n0;
    private long o0;
    private int p0;
    private Toolbar q;
    private int q0;
    private TextEditorActivity$d r0;
    private ProgressBar s0;
    private boolean t0;
    private TextEditorActivity$b u0;
    private long v0;
    private String w0;
    private String x0;
    private k y0;
    private TextEditorActivity$c z0;

    static {
        Logger var1 = j.a(TextEditorActivity.class);
        TextEditorActivity.K0 = var1;
        return;
    }

    public TextEditorActivity() {
        super();
        this.n0 = 1;
        this.o0 = -1L;
        this.u0 = TextEditorActivity$b.q;
        TextEditorActivity$c var5 = new TextEditorActivity$c(-1L, r1, -1L, r1);
        this.z0 = var5;
        return;
    }

    private void A0() {
        this.setSupportActionBar(this.q);
        a var2 = this.getSupportActionBar();
        var2.r(1);
        TextEditorActivity$a var4 = new TextEditorActivity$a(this);
        this.q.setNavigationOnClickListener(var4);
        return;
    }

    private void B0() {
        View var1 = this.findViewById(2131363058);
        this.q = var1;
        View var3 = this.findViewById(2131363022);
        this.X = var3;
        ViewParent var5 = var3.getParent();
        int var6 = var5.getPaddingStart();
        this.Y = var6;
        View var8 = this.findViewById(2131362773);
        this.s0 = var8;
        s var10 = new s(this, this.X);
        this.Z = var10;
        o0 var12 = new o0(this, 1);
        i0 var13 = this.X.n2(z.class, var12);
        p0 var14 = new p0(this, 1);
        i0 var15 = this.X.n2(y.class, var14);
        d var16 = new d(this, this.X);
        this.X.Q1(a1.class, var16);
        this.X.setEditable(0);
        this.X.j2(0, 0);
        boolean var20 = k.e(this);
        this.X.h2(var20, 1);
        this.X.setInputType(655361);
        this.M0();
        this.X.setDisplayLnPanel(0);
        this.X.setHighlightCurrentLine(0);
        this.X.setHighlightCurrentBlock(0);
        d var27 = this.X.getProps();
        boolean var28 = k.b(this);
        var27.p0 = var28;
        this.X.setNonPrintablePaintingFlags(0);
        d var31 = this.X.getProps();
        var31.n0 = 0;
        z var33 = this.X.q0(y.class);
        var33.setEnabled(0);
        Resources var35 = this.getResources();
        DisplayMetrics var36 = var35.getDisplayMetrics();
        float var37 = TypedValue.applyDimension(2, 1090938471, var36);
        Resources var38 = this.getResources();
        DisplayMetrics var39 = var38.getDisplayMetrics();
        float var40 = TypedValue.applyDimension(2, 1113587712, var39);
        this.X.X1(var37, var40);
        boolean var42 = this.isRestricted();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 4]
        }
        TypedValue var46 = new TypedValue();
        Typeface var47 = g.b(this, 2131296257, var46, 0, 0, 0, 0);
        this.X.setTypefaceText(var47);
        b var49 = c.h();
        b var50 = var49.f();
        b var51 = var50.b("FONT LOAD ERROR");
        b var52 = var51.l(this.X);
        var52.h();
        a var54 = this.X.getColorScheme();
        int var55 = u.o(this, 16842801);
        var54.h(4, var55);
        int var57 = u.o(this, 16842801);
        var54.h(3, var57);
        int var59 = u.o(this, 16842808);
        var54.h(2, var59);
        int var61 = u.o(this, 16842806);
        var54.h(45, var61);
        int var63 = u.o(this, 16842806);
        int var64 = a.d(var63, 63);
        var54.h(1, var64);
        int var66 = u.o(this, 16842808);
        var54.h(31, var66);
        int var68 = u.o(this, 16842905);
        var54.h(29, var68);
        int var70 = u.o(this, 16842806);
        var54.h(5, var70);
        int var72 = u.o(this, 16842806);
        var54.h(30, var72);
        int var74 = u.o(this, 16842905);
        var54.h(6, var74);
        int var76 = u.o(this, 2130968856);
        var54.h(7, var76);
        var54.h(8, var76);
        int var79 = u.o(this, 2130968857);
        var54.h(16, var79);
        int var81 = u.o(this, 16842806);
        var54.h(17, var81);
        int var83 = u.o(this, 2130968857);
        var54.h(65, var83);
        int var85 = u.o(this, 16842806);
        var54.h(66, var85);
        Drawable var87 = this.v0(var54, 1);
        this.X.setVerticalScrollbarThumbDrawable(var87);
        Drawable var89 = this.v0(var54, 0);
        this.X.setHorizontalScrollbarThumbDrawable(var89);
        b var91 = new b(this);
        i0 var92 = this.X.n2(d.class, var91);
        return;
    }

    private boolean C0() {
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 11]
        }
        i var4 = this.D0.c();
        boolean var5 = i.R(var4);
        return var5;
        return 1;
    }

    private void D0(z p0, k0 p1) {
        boolean var1 = p0.g();
        this.n0 = var1;
        this.Z.v(var1);
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 7]
        }
        this.p0 = 0;
        this.q0 = 0;
        this.L0();
        return;
    }

    private void E0(y p0, k0 p1) {
        long var1 = p0.h();
        if (p1 >= 0) {
            // jump to target [offset 3]
        }
        return;
        long var6 = p0.h();
        this.o0 = var6;
        int var8 = p0.g();
        this.p0 = var8;
        int var10 = p0.i();
        this.q0 = var10;
        this.L0();
        return;
    }

    private void F0(d p0, k0 p1) {
        int var1 = p0.g();
        if (var1 == 1) {
            // jump to target [offset 17]
        }
        if (this.t0 != null && this.t0 != 0) {
            // jump to target [offset 13]
        }
        if (this.u0 == TextEditorActivity$b.q) {
            // jump to target [offset 7]
        }
        this.J0(TextEditorActivity$b.Y);
        return;
    }

    private void G0() {
        boolean var1 = this.isDestroyed();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        this.X.i0();
        return;
    }

    public static void I(TextEditorActivity p0) {
        p0.G0();
        return;
    }

    private void I0() {
        float var1 = this.X.getTextSizePx();
        Resources var2 = this.getResources();
        DisplayMetrics var3 = var2.getDisplayMetrics();
        if (Build$VERSION.SDK_INT < 34) {
            // jump to target [offset 8]
        }
        float var7 = h.a(2, var1, var3);
        if (34 != null && 34 != 0) {
            // jump to target [offset 4]
        }
        int var11 = Math.round(0);
        this.E0 = var11;
        int var13 = k.c(this);
        if (var11 == var13) {
            // jump to target [offset 7]
        }
        k.f(this, this.E0);
        return;
    }

    public static void J(TextEditorActivity p0, y p1, k0 p2) {
        p0.E0(p1, p2);
        return;
    }

    private void J0(TextEditorActivity$b p0) {
        this.u0 = p0;
        int var2 = p0.ordinal();
        if (var2 == 2) {
            // jump to target [offset 14]
        }
        if (var2 == 3) {
            // jump to target [offset 3]
        }
        this.q.setTitle(this.x0);
        this.v0 = this.v0;
        StringBuilder var11 = new StringBuilder("* ");
        StringBuilder var12 = var11.append(this.x0);
        String var13 = var11.toString();
        this.q.setTitle(var13);
        this.invalidateOptionsMenu();
        return;
    }

    private void K0() {
        i0 var1 = new i0();
        this.G0 = var1;
        FragmentManager var3 = this.getSupportFragmentManager();
        v.e0(var3, this.G0, "save_progress", 1);
        return;
    }

    public static void L(TextEditorActivity p0, z p1, k0 p2) {
        p0.D0(p1, p2);
        return;
    }

    private void L0() {
        boolean var1 = this.isFinishing();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 66]
        }
        boolean var5 = this.isDestroyed();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        if (this.u0 == TextEditorActivity$b.q) {
            // jump to target [offset 9]
        }
        if (this.n0 == null || this.n0 == 0) {
            // jump to target [offset 3]
        }
        if (1 == null || 1 == 0) {
            // jump to target [offset 31]
        }
        if (this.u0 == TextEditorActivity$b.q) {
            // jump to target [offset 8]
        }
        if (this.q0 > 0) {
            // jump to target [offset 3]
        }
        this.s0.setIndeterminate(0);
        if (0 != null && 0 != 0) {
            // jump to target [offset 16]
        }
        this.s0.setMax(this.q0);
        this.s0.setProgress(this.p0);
        if (1 == null || 1 == 0) {
            // jump to target [offset 3]
        }
        this.s0.setVisibility(8);
        return;
    }

    public static void M(TextEditorActivity p0, d p1, k0 p2) {
        p0.F0(p1, p2);
        return;
    }

    private void M0() {
        boolean var1 = k.d(this);
        boolean var2 = this.X.f1();
        if (var2 == var1) {
            // jump to target [offset 7]
        }
        this.X.setLineNumberEnabled(var1);
        ViewParent var7 = this.X.getParent();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        int var11 = var7.getPaddingStart();
        if (var11 == this.Y) {
            // jump to target [offset 17]
        }
        int var15 = var7.getPaddingTop();
        int var16 = var7.getPaddingEnd();
        int var17 = var7.getPaddingBottom();
        var7.setPaddingRelative(this.Y, var15, var16, var17);
        return;
    }

    public static g N(TextEditorActivity p0) {
        g var1 = p0.w0();
        return var1;
    }

    private void N0(long p0, long p1) {
        TextEditorActivity$c var1 = new TextEditorActivity$c(p0, r3, p1, r5);
        this.z0 = var1;
        return;
    }

    private void O0(j p0) {
        long var1 = p0.i();
        long var2 = p0.j();
        this.N0(var1, r1, var2, r3);
        return;
    }

    public static Charset P(TextEditorActivity p0) {
        return p0.A0;
    }

    private void P0() {
        if (this.t0 != null && this.t0 != 0) {
            // jump to target [offset 61]
        }
        if (this.u0 != TextEditorActivity$b.Y) {
            // jump to target [offset 55]
        }
        if (this.y0 == null || this.y0 == 0) {
            // jump to target [offset 51]
        }
        if (this.X == null || this.X == 0) {
            // jump to target [offset 47]
        }
        boolean var13 = this.isDestroyed();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 41]
        }
        if (this.A0 == null || this.A0 == 0) {
            // jump to target [offset 37]
        }
        if (this.B0 == null || this.B0 == 0) {
            // jump to target [offset 33]
        }
        TextEditorActivity$c var23 = this.y0();
        if (r3 == null || r3 == 0) {
            // jump to target [offset 21]
        }
        if (var23 == null || var23 == 0) {
            // jump to target [offset 15]
        }
        g var30 = this.w0();
        this.y0.v(this.A0, this.B0, var23.a, r5, var23.b, r7, var30);
        return;
    }

    public static void Q(TextEditorActivity p0, long p1, long p2) {
        p0.N0(p1, r2, p2, r4);
        return;
    }

    public static void Q0(OutputStream p0, Charset p1, String p2, g p3) {
        OutputStreamWriter var1 = new OutputStreamWriter(p0, p1);
        BufferedWriter var2 = new BufferedWriter(var1);
        boolean var3 = "\r\n".equals(p2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 65]
        }
        int var7 = p3.A();
        if (0 >= var7) {
            // jump to target [offset 57]
        }
        i var11 = p3.z(0);
        int var12 = var11.length();
        if (0 >= var12) {
            // jump to target [offset 23]
        }
        int var16 = var11.length();
        int var17 = Math.min(var12, var16);
        var11.getChars(0, var17, new char[1024], 0);
        var2.write(new char[1024], 0, var17);
        q var20 = var11.k();
        if (var20 != q.n0) {
            // jump to target [offset 4]
        }
        char[] var24 = q.p0.g();
        var2.write(var24);
        h.d(p3, var2, 0);
        var2.close();
        return;
        var2.close();
        new char[1024].addSuppressed(0);
        throw new char[1024];
    }

    public static Charset R(TextEditorActivity p0, Charset p1) {
        p0.A0 = p1;
        return p1;
    }

    public static void T(TextEditorActivity p0) {
        p0.z0();
        return;
    }

    public static TextEditorActivity$b U(TextEditorActivity p0) {
        return p0.u0;
    }

    public static k V(TextEditorActivity p0) {
        return p0.y0;
    }

    public static void W(TextEditorActivity p0, TextEditorActivity$b p1) {
        p0.J0(p1);
        return;
    }

    public static void X(TextEditorActivity p0) {
        p0.P0();
        return;
    }

    public static TextEditorActivity$e Y(TextEditorActivity p0) {
        return p0.F0;
    }

    public static TextEditorActivity$e Z(TextEditorActivity p0, TextEditorActivity$e p1) {
        p0.F0 = p1;
        return p1;
    }

    public static ProgressBar a0(TextEditorActivity p0) {
        return p0.s0;
    }

    public static boolean b0(TextEditorActivity p0) {
        return p0.t0;
    }

    public static TextEditorActivity$c c0(TextEditorActivity p0) {
        TextEditorActivity$c var1 = p0.y0();
        return var1;
    }

    public static String d0(TextEditorActivity p0) {
        return p0.B0;
    }

    public static TextEditorActivity$d e0(TextEditorActivity p0, TextEditorActivity$d p1) {
        p0.r0 = p1;
        return p1;
    }

    public static String f0(TextEditorActivity p0, String p1) {
        p0.B0 = p1;
        return p1;
    }

    public static b g0(TextEditorActivity p0) {
        return p0.X;
    }

    public static void h0(TextEditorActivity p0) {
        p0.L0();
        return;
    }

    public static String i0(TextEditorActivity p0) {
        return p0.H0;
    }

    public static String j0(TextEditorActivity p0) {
        return p0.I0;
    }

    public static int k0(TextEditorActivity p0) {
        return p0.J0;
    }

    public static int l0(TextEditorActivity p0, int p1) {
        p0.J0 = p1;
        return p1;
    }

    public static Logger m0() {
        return TextEditorActivity.K0;
    }

    public static long n0(TextEditorActivity p0) {
        return p0.v0;
    }

    public static k o0(TextEditorActivity p0) {
        return p0.C0;
    }

    public static boolean p0(TextEditorActivity p0) {
        boolean var1 = p0.C0();
        return var1;
    }

    public static void q0(TextEditorActivity p0) {
        p0.K0();
        return;
    }

    public static k r0(TextEditorActivity p0) {
        return p0.D0;
    }

    public static String s0(TextEditorActivity p0) {
        return p0.w0;
    }

    public static void t0(TextEditorActivity p0, j p1) {
        p0.O0(p1);
        return;
    }

    public static int u0(String p0, String p1) {
        boolean var1 = TextUtils.isEmpty(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 26]
        }
        boolean var5 = TextUtils.isEmpty(p1);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        int var9 = p0.indexOf(p1, 0);
        if (var9 == -1) {
            // jump to target [offset 10]
        }
        int var13 = p1.length();
        return 0;
        return var9;
    }

    private Drawable v0(a p0, boolean p1) {
        GradientDrawable var1 = new GradientDrawable();
        Resources var2 = this.getResources();
        DisplayMetrics var3 = var2.getDisplayMetrics();
        var1.setCornerRadius(var3.density);
        new int[][2][0] = void;
        new int[][2][1] = new int[0];
        int var7 = p0.e(12);
        int var8 = p0.e(11);
        ColorStateList var9 = new ColorStateList(new int[][2], var8);
        var1.setColor(var9);
        Resources var11 = this.getResources();
        DisplayMetrics var12 = var11.getDisplayMetrics();
        int var13 = Math.round(var12.density);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 11]
        }
        InsetDrawable var17 = new InsetDrawable(var1, var13, 0, var13, 0);
        return var17;
        InsetDrawable var19 = new InsetDrawable(var1, 0, var13, 0, var13);
        return var19;
    }

    private g w0() {
        g var1 = this.X.getText();
        g var2 = var1.j();
        return var2;
    }

    private void x0(boolean p0) {
        boolean var1 = this.m();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        if (this.F0 == null || this.F0 == 0) {
            // jump to target [offset 8]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 5]
        }
        this.F0.n = 1;
        return;
        TextEditorActivity$e var13 = new TextEditorActivity$e(this, 1);
        this.F0 = var13;
        o var15 = var13.h(new Void[0]);
        this.invalidateOptionsMenu();
        return;
    }

    private TextEditorActivity$c y0() {
        return this.z0;
    }

    private void z0() {
        if (this.G0 == null || this.G0 == 0) {
            // jump to target [offset 13]
        }
        boolean var4 = this.G0.Z0();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 7]
        }
        this.G0.R2();
        return;
    }

    public void H0(String p0) {
        boolean var1 = "text_editor_word_wrap".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 13]
        }
        boolean var5 = k.e(this);
        this.X.h2(var5, 1);
        return;
        boolean var8 = "text_editor_line_numbers".equals(this.X);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 6]
        }
        this.M0();
        return;
        boolean var14 = "text_editor_font_size".equals(this.X);
        if (var14 == null || var14 == 0) {
            // jump to target [offset 15]
        }
        int var18 = k.c(this);
        this.E0 = var18;
        this.X.setTextSize(var18);
        return;
        boolean var22 = "text_editor_auto_indent".equals(var18);
        if (var22 == null || var22 == 0) {
            // jump to target [offset 14]
        }
        d var26 = this.X.getProps();
        boolean var27 = k.b(this);
        var26.p0 = var27;
        return;
    }

    public void O(p p0) {
        this.J0(TextEditorActivity$b.n0);
        this.y0.j();
        this.finish();
        return;
    }

    public void S(p p0) {
        a var1 = a.i();
        a$b var2 = var1.m("menu_text_editor", "text_save");
        String var3 = h1.j(this.x0);
        a$b var4 = var2.c("ext", var3);
        var4.e();
        this.x0(1);
        return;
    }

    public boolean dispatchKeyEvent(KeyEvent p0) {
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 40]
        }
        if (this.u0 == TextEditorActivity$b.q) {
            // jump to target [offset 34]
        }
        int var7 = p0.getKeyCode();
        if (var7 != 34) {
            // jump to target [offset 26]
        }
        boolean var11 = p0.isCtrlPressed();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 20]
        }
        int var15 = p0.getAction();
        if (var15 != null && var15 != 0) {
            // jump to target [offset 13]
        }
        int var19 = p0.getRepeatCount();
        if (var19 != null && var19 != 0) {
            // jump to target [offset 7]
        }
        this.Z.z();
        return 1;
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 28]
        }
        boolean var28 = this.Z.m();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 22]
        }
        int var32 = this.Z.getKeyCode();
        if (var32 != 111) {
            // jump to target [offset 14]
        }
        int var36 = this.Z.getAction();
        if (var36 != null && var36 != 0) {
            // jump to target [offset 7]
        }
        this.Z.j();
        return 1;
        if (this.t0 != null && this.t0 != 0) {
            // jump to target [offset 39]
        }
        if (this.u0 == TextEditorActivity$b.q) {
            // jump to target [offset 33]
        }
        int var48 = this.Z.getKeyCode();
        if (var48 != 47) {
            // jump to target [offset 25]
        }
        boolean var52 = this.Z.isCtrlPressed();
        if (var52 == null || var52 == 0) {
            // jump to target [offset 19]
        }
        int var56 = this.Z.getAction();
        if (var56 != null && var56 != 0) {
            // jump to target [offset 12]
        }
        int var60 = this.Z.getRepeatCount();
        if (var60 != null && var60 != 0) {
            // jump to target [offset 6]
        }
        this.x0(0);
        return 1;
        boolean var66 = super.dispatchKeyEvent(0);
        return var66;
    }

    public boolean isContentClipToPadding(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean m() {
        FragmentManager var1 = this.getSupportFragmentManager();
        boolean var2 = var1.M();
        return var2;
    }

    public void onApplyWindowsInsets(b p0, boolean p1) {
        if (this.X == null || this.X == 0) {
            // jump to target [offset 21]
        }
        ViewGroup$LayoutParams var4 = this.X.getLayoutParams();
        if (p1 == null || p1 == 0) {
            // jump to target [offset 4]
        }
        var4.bottomMargin = 0.d;
        this.X.setLayoutParams(var4);
        return;
    }

    public void onBackPressed() {
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 14]
        }
        boolean var4 = this.Z.m();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 8]
        }
        this.Z.j();
        return;
        boolean var10 = this.m();
        if (var10 != null && var10 != 0) {
            // jump to target [offset 37]
        }
        if (this.u0 != TextEditorActivity$b.Y) {
            // jump to target [offset 28]
        }
        p var17 = p.n3(2131951791, 2131951795, 2131952310, 2131952267);
        FragmentManager var18 = this.getSupportFragmentManager();
        var17.f3(var18, "dialog");
        return;
        super.onBackPressed();
        return;
    }

    public void onCreate(Bundle p0) {
        b.f(this, 1);
        super.onCreate(p0);
        this.setContentView(2131558438);
        this.B0();
        this.A0();
        Intent var6 = this.getIntent();
        Uri var7 = var6.getData();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 19]
        }
        b var11 = c.h();
        b var12 = var11.d("TextEditor DataUri == null");
        var12.h();
        this.finish();
        return;
        this.onSetContentView(0);
        this.u0 = TextEditorActivity$b.q;
        StringBuilder var18 = new StringBuilder("TextEditor open : ");
        StringBuilder var19 = var18.append(var7);
        String var20 = var18.toString();
        TextEditorActivity.K0.fine(var20);
        Intent var22 = this.getIntent();
        boolean var23 = var22.getBooleanExtra("read_only", 0);
        this.t0 = var23;
        String var25 = var7.getScheme();
        boolean var26 = "file".equals(var25);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 158]
        }
        String var30 = var7.getPath();
        this.w0 = var30;
        k var32 = z.g(var30);
        this.C0 = var32;
        String var34 = h1.h(this.w0);
        this.x0 = var34;
        Intent var36 = this.getIntent();
        String var37 = var36.getStringExtra("original_file_location_uri");
        boolean var38 = TextUtils.isEmpty(var37);
        if (var38 != null && var38 != 0) {
            // jump to target [offset 119]
        }
        Uri var42 = Uri.parse(var37);
        k var43 = k.a(var42);
        this.D0 = var43;
        o0 var45 = var43.e();
        if (var45 != o0.h) {
            // jump to target [offset 12]
        }
        k var49 = z.e(o0.h);
        this.C0 = var49;
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 23]
        }
        i var54 = this.D0.c();
        String var55 = var54.A();
        String var56 = this.D0.f();
        String var57 = h1.k(var56);
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 290]
        }
        if (var12 == null || var12 == 0) {
            // jump to target [offset 288]
        }
        String var64 = var12.getString("file_open_path");
        long var65 = var12.getLong("file_open_last_modified", -1L, r6);
        if (var64 == null || var64 == 0) {
            // jump to target [offset 272]
        }
        String var69 = this.D0.f();
        boolean var70 = var64.equals(var69);
        if (var70 == null || var70 == 0) {
            // jump to target [offset 260]
        }
        if (var70 == null || var70 == 0) {
            // jump to target [offset 256]
        }
        c var77 = c.b();
        o0 var78 = this.D0.e();
        String var79 = this.D0.f();
        var77.i(var78, var79, var65, r8);
        String var81 = var78.getScheme();
        boolean var82 = "content".equals(var81);
        if (var82 == null || var82 == 0) {
            // jump to target [offset 79]
        }
        boolean var86 = MyFileProvider.B(var78);
        if (var86 != null && var86 != 0) {
            // jump to target [offset 20]
        }
        boolean var90 = MyFileProvider.A(var78);
        if (var90 == null || var90 == 0) {
            // jump to target [offset 3]
        }
        Toast var94 = Toast.makeText(this, 2131951941, var57);
        var94.show();
        this.finish();
        return;
        k var98 = MyFileProvider.e(var78);
        String var99 = var98.f();
        this.w0 = var99;
        o0 var101 = var98.e();
        k var102 = z.e(var101);
        this.C0 = var102;
        String var104 = h1.h(this.w0);
        this.x0 = var104;
        if (var101 == null || var101 == 0) {
            // jump to target [offset 21]
        }
        if (this.w0 == null || this.w0 == 0) {
            // jump to target [offset 17]
        }
        i var112 = var101.d();
        String var113 = var112.A();
        String var114 = h1.k(this.w0);
        k var115 = k.a(var78);
        String var116 = var115.f();
        this.w0 = var116;
        o0 var118 = var115.e();
        k var119 = z.e(var118);
        this.C0 = var119;
        // ... (97 additional opcodes)
    }

    public boolean onCreateOptionsMenu(Menu p0) {
        MenuInflater var1 = this.getMenuInflater();
        var1.inflate(2131689513, p0);
        if ((p0 instanceof f) == null || (p0 instanceof f) == 0) {
            // jump to target [offset 7]
        }
        p0.b0(1);
        return 1;
    }

    public void onDestroy() {
        if (this.Z == null || this.Z == 0) {
            // jump to target [offset 5]
        }
        this.Z.k();
        if (this.r0 == null || this.r0 == 0) {
            // jump to target [offset 6]
        }
        boolean var8 = this.r0.f(1);
        if (this.X == null || this.X == 0) {
            // jump to target [offset 5]
        }
        this.X.O1();
        super.onDestroy();
        return;
    }

    public void onIMEVisibilityChanged(boolean p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 15]
        }
        if (this.X == null || this.X == 0) {
            // jump to target [offset 11]
        }
        q0 var7 = new q0(this, 5);
        boolean var8 = this.X.post(var7);
        return;
    }

    public boolean onOptionsItemSelected(MenuItem p0) {
        int var1 = p0.getItemId();
        if (var1 == 2131362559) {
            // jump to target [offset 41]
        }
        if (var1 == 2131362561) {
            // jump to target [offset 30]
        }
        if (var1 == 2131362568) {
            // jump to target [offset 7]
        }
        boolean var11 = super.onOptionsItemSelected(p0);
        return var11;
        this.I0();
        FragmentManager var14 = this.getSupportFragmentManager();
        g1 var15 = new g1();
        v.e0(var14, var15, "text_editor_settings", 1);
        return 1;
        this.Z.z();
        return 1;
        a var20 = a.i();
        a$b var21 = var20.m("menu_text_editor", "text_save");
        String var22 = h1.j(this.x0);
        a$b var23 = var21.c("ext", var22);
        var23.e();
        this.x0(0);
        return 1;
    }

    public void onPause() {
        this.I0();
        this.P0();
        super.onPause();
        return;
    }

    public boolean onPrepareOptionsMenu(Menu p0) {
        MenuItem var1 = p0.findItem(2131362559);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 40]
        }
        MenuItem var5 = var1.setVisible(1);
        if (this.t0 != null && this.t0 != 0) {
            // jump to target [offset 14]
        }
        if (this.u0 != TextEditorActivity$b.Y) {
            // jump to target [offset 8]
        }
        if (this.F0 != null && this.F0 != 0) {
            // jump to target [offset 4]
        }
        MenuItem var15 = var1.setEnabled(0);
        Drawable var16 = var1.getIcon();
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        var16.setAlpha(85);
        b var21 = c.h();
        b var22 = var21.f();
        b var23 = var22.d("not created options menu!!");
        b var24 = var23.j();
        var24.h();
        MenuItem var26 = p0.findItem(2131362561);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 12]
        }
        if (this.u0 == TextEditorActivity$b.q) {
            // jump to target [offset 3]
        }
        MenuItem var33 = var26.setEnabled(1);
        boolean var34 = super.onPrepareOptionsMenu(p0);
        return var34;
    }

    public void onSaveInstanceState(Bundle p0) {
        super.onSaveInstanceState(p0);
        if (this.D0 == null || this.D0 == 0) {
            // jump to target [offset 44]
        }
        c var5 = c.b();
        o0 var6 = this.D0.e();
        String var7 = this.D0.f();
        long var8 = var5.c(var6, var7);
        if (r4 == null || r4 == 0) {
            // jump to target [offset 18]
        }
        String var12 = this.D0.f();
        p0.putString("file_open_path", var12);
        p0.putLong("file_open_last_modified", var8, var6);
        return;
    }

    public void onStart() {
        super.onStart();
        a var2 = a.i();
        Class var3 = this.getClass();
        String var4 = var3.getSimpleName();
        var2.q(var4);
        return;
    }

    public void x(p p0) {
        return;
    }
}
