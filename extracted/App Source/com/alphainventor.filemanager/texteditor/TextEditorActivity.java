// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
import ax.cn.k0;
import ax.cn.y;
import ax.cn.z;
import ax.lo.a;
import ax.v6.p;
import ax.vn.g;
import com.alphainventor.filemanager.file.j;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.logging.Logger;

public class TextEditorActivity extends ax.m6.d implements p$c {

    private static final Logger K0;
    private Charset A0;
    private String B0;
    private com.alphainventor.filemanager.file.k C0;
    private ax.u6.k D0;
    private int E0;
    private TextEditorActivity$e F0;
    private m G0;
    private String H0;
    private String I0;
    private int J0;
    private ax.eo.b X;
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
        this.n0 = true;
        this.o0 = -1L;
        this.u0 = TextEditorActivity$b.q;
        TextEditorActivity$c var1 = new TextEditorActivity$c(-1L, r1, -1L, r1);
        this.z0 = var1;
        return;
    }

    private void A0() {
        this.setSupportActionBar(this.q);
        a var1 = this.getSupportActionBar();
        var1.r(true);
        TextEditorActivity$a var2 = new TextEditorActivity$a(this);
        this.q.setNavigationOnClickListener(var2);
        return;
    }

    private void B0() {
        View var1 = this.findViewById(2131363058);
        this.q = var1;
        View var2 = this.findViewById(2131363022);
        this.X = var2;
        ViewParent var3 = var2.getParent();
        int var4 = var3.getPaddingStart();
        this.Y = var4;
        View var5 = this.findViewById(2131362773);
        this.s0 = var5;
        s var6 = new s(this, this.X);
        this.Z = var6;
        o0 var7 = new o0(this, 1);
        i0 var8 = this.X.n2(z.class, var7);
        p0 var9 = new p0(this, 1);
        i0 var10 = this.X.n2(y.class, var9);
        d var11 = new d(this, this.X);
        this.X.Q1(a1.class, var11);
        this.X.setEditable(false);
        this.X.j2(false, false);
        boolean var12 = ax.p7.k.e(this);
        this.X.h2(var12, true);
        this.X.setInputType(655361);
        this.M0();
        this.X.setDisplayLnPanel(false);
        this.X.setHighlightCurrentLine(false);
        this.X.setHighlightCurrentBlock(false);
        ax.eo.d var13 = this.X.getProps();
        boolean var14 = ax.p7.k.b(this);
        var13.p0 = var14;
        this.X.setNonPrintablePaintingFlags(0);
        ax.eo.d var15 = this.X.getProps();
        var15.n0 = false;
        z var16 = this.X.q0(y.class);
        var16.setEnabled(false);
        Resources var17 = this.getResources();
        DisplayMetrics var18 = var17.getDisplayMetrics();
        float var19 = TypedValue.applyDimension(2, 1090938471, var18);
        Resources var20 = this.getResources();
        DisplayMetrics var21 = var20.getDisplayMetrics();
        float var22 = TypedValue.applyDimension(2, 1113587712, var21);
        this.X.X1(var19, var22);
        boolean var23 = this.isRestricted();
        if (var23) {
        } else {
            TypedValue var24 = new TypedValue();
            Typeface var25 = g.b(this, 2131296257, var24, 0, null, false, false);
        }
        this.X.setTypefaceText(var25);
        ax.jm.b var27 = c.h();
        ax.jm.b var28 = var27.f();
        ax.jm.b var29 = var28.b("FONT LOAD ERROR");
        ax.jm.b var30 = var29.l(var26);
        var30.h();
        a var31 = this.X.getColorScheme();
        int var32 = u.o(this, 16842801);
        var31.h(4, var32);
        int var33 = u.o(this, 16842801);
        var31.h(3, var33);
        int var34 = u.o(this, 16842808);
        var31.h(2, var34);
        int var35 = u.o(this, 16842806);
        var31.h(45, var35);
        int var36 = u.o(this, 16842806);
        int var37 = a.d(var36, 63);
        var31.h(1, var37);
        int var38 = u.o(this, 16842808);
        var31.h(31, var38);
        int var39 = u.o(this, 16842905);
        var31.h(29, var39);
        int var40 = u.o(this, 16842806);
        var31.h(5, var40);
        int var41 = u.o(this, 16842806);
        var31.h(30, var41);
        int var42 = u.o(this, 16842905);
        var31.h(6, var42);
        int var43 = u.o(this, 2130968856);
        var31.h(7, var43);
        var31.h(8, var43);
        int var44 = u.o(this, 2130968857);
        var31.h(16, var44);
        int var45 = u.o(this, 16842806);
        var31.h(17, var45);
        int var46 = u.o(this, 2130968857);
        var31.h(65, var46);
        int var47 = u.o(this, 16842806);
        var31.h(66, var47);
        Drawable var48 = this.v0(var31, true);
        this.X.setVerticalScrollbarThumbDrawable(var48);
        Drawable var49 = this.v0(var31, false);
        this.X.setHorizontalScrollbarThumbDrawable(var49);
        ax.m7.b var50 = new ax.m7.b(this);
        i0 var51 = this.X.n2(ax.cn.d.class, var50);
        return;
    }

    private boolean C0() {
        if (this.D0 != null) {
            i var1 = this.D0.c();
            boolean var2 = i.R(var1);
            return var2;
        }
        return true;
    }

    private void D0(z p0, k0 p1) {
        boolean var1 = p0.g();
        this.n0 = var1;
        this.Z.v(var1);
        if (this.n0) {
            this.p0 = 0;
            this.q0 = 0;
        }
        this.L0();
        return;
    }

    private void E0(y p0, k0 p1) {
        long var1 = p0.h();
        if (p1 < 0) {
            return;
        }
        long var2 = p0.h();
        this.o0 = var2;
        int var3 = p0.g();
        this.p0 = var3;
        int var4 = p0.i();
        this.q0 = var4;
        this.L0();
        return;
    }

    private void F0(ax.cn.d p0, k0 p1) {
        int var1 = p0.g();
        if (var1 != 1) {
            if (!this.t0) {
                if (this.u0 != TextEditorActivity$b.q) {
                    this.J0(TextEditorActivity$b.Y);
                }
            }
        }
        return;
    }

    private void G0() {
        boolean var1 = this.isDestroyed();
        if (!var1) {
            this.X.i0();
        }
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
        if (Build$VERSION.SDK_INT >= 34) {
            float var4 = h.a(2, var1, var3);
        } else {
            if (34 == 0) {
            } else {
            }
        }
        int var5 = Math.round((var1 / var3.scaledDensity));
        this.E0 = var5;
        int var6 = ax.p7.k.c(this);
        if (var5 != var6) {
            ax.p7.k.f(this, this.E0);
        }
        return;
    }

    public static void J(TextEditorActivity p0, y p1, k0 p2) {
        p0.E0(p1, p2);
        return;
    }

    private void J0(TextEditorActivity$b p0) {
        this.u0 = p0;
        int var1 = p0.ordinal();
        if (var1 != 2) {
            if (var1 != 3) {
            } else {
                this.q.setTitle(this.x0);
                this.v0 = (this.v0 + 1L);
                StringBuilder var2 = new StringBuilder("* ");
                var2.append(this.x0);
                String var3 = var2.toString();
                this.q.setTitle(var3);
            }
        }
        this.invalidateOptionsMenu();
        return;
    }

    private void K0() {
        i0 var1 = new i0();
        this.G0 = var1;
        FragmentManager var2 = this.getSupportFragmentManager();
        v.e0(var2, this.G0, "save_progress", true);
        return;
    }

    public static void L(TextEditorActivity p0, z p1, k0 p2) {
        p0.D0(p1, p2);
        return;
    }

    private void L0() {
        boolean var1 = this.isFinishing();
        if (!var1) {
            boolean var2 = this.isDestroyed();
            if (var2) {
            } else {
                if (this.u0 != TextEditorActivity$b.q) {
                    if (this.n0) {
                    } else {
                    }
                }
                if (1 != 0) {
                    if (this.u0 != TextEditorActivity$b.q) {
                        if (this.q0 <= 0) {
                        } else {
                        }
                    }
                    this.s0.setIndeterminate(false);
                    if (0 == 0) {
                        this.s0.setMax(this.q0);
                        this.s0.setProgress(this.p0);
                    }
                }
                if (1 != 0) {
                } else {
                }
                this.s0.setVisibility(8);
            }
        }
        return;
    }

    public static void M(TextEditorActivity p0, ax.cn.d p1, k0 p2) {
        p0.F0(p1, p2);
        return;
    }

    private void M0() {
        boolean var1 = ax.p7.k.d(this);
        boolean var2 = this.X.f1();
        if (var2 != var1) {
            this.X.setLineNumberEnabled(var1);
        }
        ViewParent var3 = this.X.getParent();
        if (var1) {
        } else {
        }
        int var4 = var3.getPaddingStart();
        if (var4 != this.Y) {
            int var5 = var3.getPaddingTop();
            int var6 = var3.getPaddingEnd();
            int var7 = var3.getPaddingBottom();
            var3.setPaddingRelative(this.Y, var5, var6, var7);
        }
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
        if (!this.t0) {
            if (this.u0 == TextEditorActivity$b.Y) {
                if (this.y0 != null) {
                    if (this.X != null) {
                        boolean var1 = this.isDestroyed();
                        if (!var1) {
                            if (this.A0 != null) {
                                if (this.B0 == null) { break; }
                                TextEditorActivity$c var2 = this.y0();
                                if (r3 == 0) { break; }
                                if (var2 == null) { break; }
                                g var3 = this.w0();
                                this.y0.v(this.A0, this.B0, var2.a, r5, var2.b, r7, var3);
                            }
                        }
                    }
                }
            }
        }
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
        if (var3) {
            int var4 = p3.A();
            if (0 >= var4) { break; }
            i var5 = p3.z(0);
            int var6 = var5.length();
            if (0 < var6) {
                int var7 = var5.length();
                int var8 = Math.min((var6 + 0), var7);
                var5.getChars(0, var8, new char[1024], 0);
                var2.write(new char[1024], 0, (var8 - 0));
                continue;
            } else {
                q var10 = var5.k();
                if (var10 == q.n0) {
                }
                char[] var11 = q.p0.g();
                var2.write(var11);
                continue;
                h.d(p3, var2, false);
                var2.close();
                return;
            }
        }
        var2.close();
        var9.addSuppressed(var12);
        throw var9;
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

    public static ax.eo.b g0(TextEditorActivity p0) {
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

    public static com.alphainventor.filemanager.file.k o0(TextEditorActivity p0) {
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

    public static ax.u6.k r0(TextEditorActivity p0) {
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
        if (!var1) {
            boolean var2 = TextUtils.isEmpty(p1);
            if (var2) {
            } else {
                int var3 = p0.indexOf(p1, 0);
                if (var3 != -1) {
                    int var4 = p1.length();
                    continue;
                }
                return 0;
            }
        }
        return 0;
    }

    private Drawable v0(a p0, boolean p1) {
        GradientDrawable var1 = new GradientDrawable();
        Resources var2 = this.getResources();
        DisplayMetrics var3 = var2.getDisplayMetrics();
        var1.setCornerRadius((var3.density * 1082130432));
        new int[][2][0] = void;
        new int[][2][1] = new int[0];
        int var4 = p0.e(12);
        int var5 = p0.e(11);
        ColorStateList var6 = new ColorStateList(new int[][2], var5);
        var1.setColor(var6);
        Resources var7 = this.getResources();
        DisplayMetrics var8 = var7.getDisplayMetrics();
        int var9 = Math.round((var8.density * 1065353216));
        if (p1) {
            InsetDrawable var10 = new InsetDrawable(var1, var9, 0, var9, 0);
            return var10;
        }
        InsetDrawable var11 = new InsetDrawable(var1, 0, var9, 0, var9);
        return var11;
    }

    private g w0() {
        g var1 = this.X.getText();
        g var2 = var1.j();
        return var2;
    }

    private void x0(boolean p0) {
        boolean var1 = this.m();
        if (var1) {
        } else {
            if (this.F0 == null) { break; }
            if (p0) {
                this.F0.n = true;
            }
        }
        return;
        TextEditorActivity$e var2 = new TextEditorActivity$e(this, p0);
        this.F0 = var2;
        o var3 = var2.h(new Void[0]);
        this.invalidateOptionsMenu();
        return;
    }

    private TextEditorActivity$c y0() {
        return this.z0;
    }

    private void z0() {
        if (this.G0 != null) {
            boolean var1 = this.G0.Z0();
            if (var1) {
                this.G0.R2();
            }
        }
        return;
    }

    public void H0(String p0) {
        boolean var1 = "text_editor_word_wrap".equals(p0);
        if (var1) {
            boolean var2 = ax.p7.k.e(this);
            this.X.h2(var2, true);
            return;
        }
        boolean var3 = "text_editor_line_numbers".equals(p0);
        if (var3) {
            this.M0();
            return;
        }
        boolean var4 = "text_editor_font_size".equals(p0);
        if (var4) {
            int var5 = ax.p7.k.c(this);
            this.E0 = var5;
            this.X.setTextSize(var5);
            return;
        }
        boolean var6 = "text_editor_auto_indent".equals(p0);
        if (var6) {
            ax.eo.d var7 = this.X.getProps();
            boolean var8 = ax.p7.k.b(this);
            var7.p0 = var8;
        }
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
        this.x0(true);
        return;
    }

    public boolean dispatchKeyEvent(KeyEvent p0) {
        if (this.Z != null) {
            if (this.u0 != TextEditorActivity$b.q) {
                int var1 = p0.getKeyCode();
                if (var1 == 34) {
                    boolean var2 = p0.isCtrlPressed();
                    if (var2) {
                        int var3 = p0.getAction();
                        if (var3 == 0) {
                            int var4 = p0.getRepeatCount();
                            if (var4 == 0) {
                                this.Z.z();
                            }
                        }
                        return true;
                    }
                }
            }
        }
        if (this.Z != null) {
            boolean var5 = this.Z.m();
            if (var5) {
                int var6 = p0.getKeyCode();
                if (var6 == 111) {
                    int var7 = p0.getAction();
                    if (var7 == 0) {
                        this.Z.j();
                    }
                    return true;
                }
            }
        }
        if (!this.t0) {
            if (this.u0 != TextEditorActivity$b.q) {
                int var8 = p0.getKeyCode();
                if (var8 == 47) {
                    boolean var9 = p0.isCtrlPressed();
                    if (var9) {
                        int var10 = p0.getAction();
                        if (var10 == 0) {
                            int var11 = p0.getRepeatCount();
                            if (var11 == 0) {
                                this.x0(false);
                            }
                        }
                        return true;
                    }
                }
            }
        }
        boolean var12 = super.dispatchKeyEvent(p0);
        return var12;
    }

    public boolean isContentClipToPadding(boolean p0) {
        if (p0) {
            return true;
        }
        return false;
    }

    public boolean m() {
        FragmentManager var1 = this.getSupportFragmentManager();
        boolean var2 = var1.M();
        return var2;
    }

    public void onApplyWindowsInsets(ax.q0.b p0, boolean p1) {
        if (this.X != null) {
            ViewGroup$LayoutParams var1 = this.X.getLayoutParams();
            if (p1) {
            } else {
            }
            var1.bottomMargin = p0.d;
            this.X.setLayoutParams(var1);
        }
        return;
    }

    public void onBackPressed() {
        if (this.Z != null) {
            boolean var1 = this.Z.m();
            if (var1) {
                this.Z.j();
                return;
            }
        }
        boolean var2 = this.m();
        if (!var2) {
            if (this.u0 == TextEditorActivity$b.Y) {
                p var3 = p.n3(2131951791, 2131951795, 2131952310, 2131952267);
                FragmentManager var4 = this.getSupportFragmentManager();
                var3.f3(var4, "dialog");
                return;
            }
            super.onBackPressed();
        }
        return;
    }

    public void onCreate(Bundle p0) {
        ax.l6.b.f(this, true);
        super.onCreate(p0);
        this.setContentView(2131558438);
        this.B0();
        this.A0();
        Intent var1 = this.getIntent();
        Uri var2 = var1.getData();
        if (var2 == null) {
            ax.jm.b var3 = c.h();
            ax.jm.b var4 = var3.d("TextEditor DataUri == null");
            var4.h();
            this.finish();
            return;
        }
        this.onSetContentView(false);
        this.u0 = TextEditorActivity$b.q;
        StringBuilder var5 = new StringBuilder("TextEditor open : ");
        var5.append(var2);
        String var6 = var5.toString();
        TextEditorActivity.K0.fine(var6);
        Intent var7 = this.getIntent();
        boolean var8 = var7.getBooleanExtra("read_only", false);
        this.t0 = var8;
        String var9 = var2.getScheme();
        boolean var10 = "file".equals(var9);
        if (var10) {
            String var11 = var2.getPath();
            this.w0 = var11;
            com.alphainventor.filemanager.file.k var12 = z.g(var11);
            this.C0 = var12;
            String var13 = h1.h(this.w0);
            this.x0 = var13;
            Intent var14 = this.getIntent();
            String var15 = var14.getStringExtra("original_file_location_uri");
            boolean var16 = TextUtils.isEmpty(var15);
            if (!var16) {
                Uri var17 = Uri.parse(var15);
                ax.u6.k var18 = ax.u6.k.a(var17);
                this.D0 = var18;
                o0 var19 = var18.e();
                if (var19 == o0.h) {
                    com.alphainventor.filemanager.file.k var20 = z.e(o0.h);
                    this.C0 = var20;
                } else {
                    if (this.D0 != null) {
                        i var21 = this.D0.c();
                        String var22 = var21.A();
                        String var23 = this.D0.f();
                        String var24 = h1.k(var23);
                    } else {
                    }
                }
                if (this.D0 == null) { break; }
                if (p0 == null) { break; }
                String var25 = p0.getString("file_open_path");
                long var26 = p0.getLong("file_open_last_modified", -1L, r6);
                if (var25 == null) { break; }
                String var27 = this.D0.f();
                boolean var28 = var25.equals(var27);
                if (!var28) { break; }
                if (!var28) { break; }
                c var29 = c.b();
                o0 var30 = this.D0.e();
                String var31 = this.D0.f();
                var29.i(var30, var31, var26, r8);
            } else {
                String var32 = var2.getScheme();
                boolean var33 = "content".equals(var32);
                if (var33) {
                    boolean var34 = MyFileProvider.B(var2);
                    if (!var34) {
                        boolean var35 = MyFileProvider.A(var2);
                        if (var35) {
                        } else {
                            Toast var36 = Toast.makeText(this, 2131951941, 1);
                            var36.show();
                            this.finish();
                            return;
                        }
                    }
                    ax.u6.k var37 = MyFileProvider.e(var2);
                    String var38 = var37.f();
                    this.w0 = var38;
                    o0 var39 = var37.e();
                    com.alphainventor.filemanager.file.k var40 = z.e(var39);
                    this.C0 = var40;
                    String var41 = h1.h(this.w0);
                    this.x0 = var41;
                    if (var39 != null) {
                        if (this.w0 != null) {
                            i var42 = var39.d();
                            String var43 = var42.A();
                            String var44 = h1.k(this.w0);
                        } else {
                        }
                    }
                } else {
                    ax.u6.k var45 = ax.u6.k.a(var2);
                    String var46 = var45.f();
                    this.w0 = var46;
                    o0 var47 = var45.e();
                    com.alphainventor.filemanager.file.k var48 = z.e(var47);
                    this.C0 = var48;
                    String var49 = h1.h(this.w0);
                    this.x0 = var49;
                    if (var47 != null) {
                        if (this.w0 != null) {
                            i var50 = var47.d();
                            String var51 = var50.A();
                            String var52 = h1.k(this.w0);
                        } else {
                        }
                    }
                    boolean var53 = this.C0.a();
                    if (!var53) {
                        i var54 = this.C0.S();
                        boolean var55 = i.X(var54);
                        if (!var55) {
                            i var56 = this.C0.S();
                            boolean var57 = i.i0(var56);
                            if (!var57) { break; }
                        }
                        this.C0.h(null);
                        boolean var58 = this.C0.a();
                        if (!var58) {
                            ax.jm.b var59 = c.q("TextEditor : FileOperator not connected");
                            StringBuilder var60 = new StringBuilder("location:");
                            i var61 = this.C0.S();
                            String var62 = var61.A();
                            var60.append(var62);
                            String var63 = var60.toString();
                            ax.jm.b var64 = var59.g(var63);
                            var64.h();
                            this.finish();
                            return;
                        }
                    }
                }
            }
        }
        if (0 != 0) {
            if (0 != 0) {
                this.H0 = null;
                this.I0 = null;
            }
        }
        if (this.D0 != null) {
            String var65 = this.D0.toString();
        } else {
            o0 var66 = this.C0.T();
            String var67 = e0.Z(var66, this.w0);
        }
        k var68 = new k(this, var67, this.x0);
        this.y0 = var68;
        int var69 = ax.p7.k.c(this);
        this.E0 = var69;
        this.X.setTextSize(var69);
        this.setTitle(this.x0);
        TextEditorActivity$d var70 = new TextEditorActivity$d(this);
        this.r0 = var70;
        o var71 = var70.i(new Void[0]);
        return;
        Toast var72 = Toast.makeText(this, 2131951941, new Void[0]);
        var72.show();
        this.finish();
        return;
    }

    public boolean onCreateOptionsMenu(Menu p0) {
        MenuInflater var1 = this.getMenuInflater();
        var1.inflate(2131689513, p0);
        if ((p0 instanceof f)) {
            p0.b0(true);
        }
        return true;
    }

    public void onDestroy() {
        if (this.Z != null) {
            this.Z.k();
        }
        if (this.r0 != null) {
            boolean var1 = this.r0.f(true);
        }
        if (this.X != null) {
            this.X.O1();
        }
        super.onDestroy();
        return;
    }

    public void onIMEVisibilityChanged(boolean p0) {
        if (p0) {
            if (this.X != null) {
                q0 var1 = new q0(this, 5);
                boolean var2 = this.X.post(var1);
            }
        }
        return;
    }

    public boolean onOptionsItemSelected(MenuItem p0) {
        int var1 = p0.getItemId();
        if (var1 != 2131362559) {
            if (var1 != 2131362561) {
                if (var1 != 2131362568) {
                    boolean var2 = super.onOptionsItemSelected(p0);
                    return var2;
                }
                this.I0();
                FragmentManager var3 = this.getSupportFragmentManager();
                g1 var4 = new g1();
                v.e0(var3, var4, "text_editor_settings", true);
                return true;
            }
            this.Z.z();
            return true;
        }
        a var5 = a.i();
        a$b var6 = var5.m("menu_text_editor", "text_save");
        String var7 = h1.j(this.x0);
        a$b var8 = var6.c("ext", var7);
        var8.e();
        this.x0(false);
        return true;
    }

    public void onPause() {
        this.I0();
        this.P0();
        super.onPause();
        return;
    }

    public boolean onPrepareOptionsMenu(Menu p0) {
        MenuItem var1 = p0.findItem(2131362559);
        if (var1 != null) {
            MenuItem var2 = var1.setVisible(true);
            if (!this.t0) {
                if (this.u0 == TextEditorActivity$b.Y) {
                    if (this.F0 == null) {
                    } else {
                    }
                }
            }
            MenuItem var3 = var1.setEnabled(false);
            Drawable var4 = var1.getIcon();
            if (0 != 0) {
            } else {
            }
            var4.setAlpha(85);
        } else {
            ax.jm.b var5 = c.h();
            ax.jm.b var6 = var5.f();
            ax.jm.b var7 = var6.d("not created options menu!!");
            ax.jm.b var8 = var7.j();
            var8.h();
        }
        MenuItem var9 = p0.findItem(2131362561);
        if (var9 != null) {
            if (this.u0 != TextEditorActivity$b.q) {
            }
            MenuItem var10 = var9.setEnabled(true);
        }
        boolean var11 = super.onPrepareOptionsMenu(p0);
        return var11;
    }

    public void onSaveInstanceState(Bundle p0) {
        super.onSaveInstanceState(p0);
        if (this.D0 != null) {
            c var1 = c.b();
            o0 var2 = this.D0.e();
            String var3 = this.D0.f();
            long var4 = var1.c(var2, var3);
            if (r4 != 0) {
                String var5 = this.D0.f();
                p0.putString("file_open_path", var5);
                p0.putLong("file_open_last_modified", var4, var2);
            }
        }
        return;
    }

    public void onStart() {
        super.onStart();
        a var1 = a.i();
        Class var2 = this.getClass();
        String var3 = var2.getSimpleName();
        var1.q(var3);
        return;
    }

    public void x(p p0) {
        return;
    }
}
