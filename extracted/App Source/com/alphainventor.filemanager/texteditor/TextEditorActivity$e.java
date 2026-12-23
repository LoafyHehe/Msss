// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.texteditor.TextEditorActivity$e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import ax.q7.o;
import ax.vn.g;
import java.io.File;
import java.io.OutputStream;
import java.nio.charset.Charset;

class TextEditorActivity$e extends o {

    private final g h;
    private final Charset i;
    private final String j;
    private final long k;
    private long l;
    private boolean m;
    boolean n;
    boolean o;
    Throwable p;
    final TextEditorActivity q;

    public TextEditorActivity$e(TextEditorActivity p0, boolean p1) {
        this.q = p0;
        super(o$e.Y);
        this.l = -1L;
        this.n = p1;
        g var5 = TextEditorActivity.N(p0);
        this.h = var5;
        Charset var7 = TextEditorActivity.P(p0);
        this.i = var7;
        String var9 = TextEditorActivity.d0(p0);
        this.j = var9;
        long var11 = TextEditorActivity.n0(p0);
        this.k = var11;
        return;
    }

    private boolean A(File p0) {
        k var1 = TextEditorActivity.o0(this.q);
        String var2 = TextEditorActivity.s0(this.q);
        j var3 = var1.A(var2);
        if (r6 < 0) {
            // jump to target [offset 32]
        }
        boolean var7 = var3.h();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 26]
        }
        long var11 = var3.i();
        long var12 = p0.length();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 14]
        }
        long var16 = var3.j();
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean C(File p0) {
        FileInputStream var1 = new FileInputStream(p0);
        String var2 = TextEditorActivity.s0(this.q);
        OutputStream var3 = this.z(var2);
        long var4 = j0.b(var1, var3);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 8]
        }
        var3.close();
        var1.close();
        this.D();
        return 1;
        if (1 == null || 1 == 0) {
            // jump to target [offset 10]
        }
        1.close();
        r1.addSuppressed(1);
        throw r1;
        var1.close();
        1.addSuppressed(var1);
        throw 1;
        b var21 = c.q("TextEditor save restore failed");
        String var22 = 1.getMessage();
        String var23 = String.valueOf(var22);
        b var24 = var21.g(var23);
        var24.h();
        return 0;
    }

    private void D() {
        k var1 = TextEditorActivity.o0(this.q);
        i var2 = var1.u();
        if (r5 < 0) {
            // jump to target [offset 30]
        }
        if ((var2 instanceof m1) != null && (var2 instanceof m1) != 0) {
            // jump to target [offset 3]
        }
        k var9 = TextEditorActivity.o0(this.q);
        String var10 = TextEditorActivity.s0(this.q);
        j var11 = var9.A(var10);
        boolean var12 = var2.d(var11, this.l, 0L);
        return;
    }

    private void E() {
        File var1 = this.w();
        String var2 = TextEditorActivity.s0(this.q);
        OutputStream var3 = this.z(var2);
        TextEditorActivity.Q0(var3, this.i, this.j, this.h);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 5]
        }
        boolean var8 = var1.delete();
        return;
        if (0 != null && 0 != 0) {
            // jump to target [offset 10]
        }
        if (var1 == null || var1 == 0) {
            // jump to target [offset 8]
        }
        boolean var16 = this.A(var1);
        if (var16 != null && var16 != 0) {
            // jump to target [offset 12]
        }
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        boolean var23 = this.C(var1);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 3]
        }
        throw var3;
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        boolean var34 = var1.delete();
        throw 0;
    }

    private File w() {
        k var1 = TextEditorActivity.o0(this.q);
        String var2 = TextEditorActivity.s0(this.q);
        j var3 = var1.A(var2);
        boolean var4 = var3.h();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        File var9 = this.q.getCacheDir();
        File var10 = new File(var9, "text-editor-save-backup");
        boolean var11 = var10.isDirectory();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 15]
        }
        boolean var15 = var10.mkdirs();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 3]
        }
        e.g("Could not create save backup directory");
        return 0;
        long var21 = "Could not create save backup directory".j();
        this.l = var21;
        File var23 = File.createTempFile("save", ".bak", var10);
        k var24 = TextEditorActivity.o0(this.q);
        InputStream var25 = var24.H("Could not create save backup directory", 0L, r5);
        FileOutputStream var26 = new FileOutputStream(var23);
        long var27 = j0.b(var25, var26);
        var26.close();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 12]
        }
        var25.close();
        return var23;
        return var23;
        var26.close();
        0L.addSuppressed(var26);
        throw 0L;
        if (var25 == null || var25 == 0) {
            // jump to target [offset 10]
        }
        var25.close();
        var26.addSuppressed(var25);
        throw var26;
        boolean var44 = var23.delete();
        throw 0;
        boolean var46 = var23.delete();
        y5.p(var25);
        return 0;
        y5.p(var25);
        return 0;
    }

    private void x() {
        TextEditorActivity$e var1 = TextEditorActivity.Y(this.q);
        if (var1 != this) {
            // jump to target [offset 13]
        }
        TextEditorActivity$e var5 = TextEditorActivity.Z(this.q, 0);
        this.q.invalidateOptionsMenu();
        return;
    }

    private OutputStream z(String p0) {
        k var1 = TextEditorActivity.o0(this.q);
        i var2 = var1.u();
        if ((var2 instanceof s) == null || (var2 instanceof s) == 0) {
            // jump to target [offset 9]
        }
        OutputStream var6 = var2.c(p0, 0);
        return var6;
        if ((var2 instanceof f) == null || (var2 instanceof f) == 0) {
            // jump to target [offset 9]
        }
        OutputStream var11 = var2.c(var6, 0);
        return var11;
        e.g("Unsupported file helper for text save");
        return 0;
    }

    public void B(Boolean p0) {
        this.h.R();
        if (this.m != null && this.m != 0) {
            // jump to target [offset 13]
        }
        k var5 = TextEditorActivity.o0(this.q);
        var5.k0(1);
        this.m = 1;
        if (this.o != null && this.o != 0) {
            // jump to target [offset 7]
        }
        TextEditorActivity.T(this.q);
        this.x();
        boolean var13 = p0.booleanValue();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 68]
        }
        TextEditorActivity$b var17 = TextEditorActivity.U(this.q);
        if (var17 != TextEditorActivity$b.n0) {
            // jump to target [offset 3]
        }
        long var21 = TextEditorActivity.n0(this.q);
        if (this.q != null && this.q != 0) {
            // jump to target [offset 3]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 17]
        }
        k var28 = TextEditorActivity.V(this.q);
        var28.j();
        TextEditorActivity.W(this.q, TextEditorActivity$b.Z);
        TextEditorActivity.X(this.q);
        if (this.n == null || this.n == 0) {
            // jump to target [offset 10]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        this.q.finish();
        return;
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        this.G(2131952359);
        return;
        boolean var45 = j.o(TextEditorActivity$b.Z);
        if (var45 == null || var45 == 0) {
            // jump to target [offset 39]
        }
        if (this.p == null || this.p == 0) {
            // jump to target [offset 35]
        }
        StringBuilder var52 = new StringBuilder();
        String var53 = this.q.getString(2131951943);
        StringBuilder var54 = var52.append(var53);
        StringBuilder var55 = var52.append(" : ");
        String var56 = this.p.getMessage();
        StringBuilder var57 = var52.append(var56);
        String var58 = var52.toString();
        String var59 = this.q.getString(var56);
        this.F(var59);
        TextEditorActivity.X(this.q);
        return;
    }

    public void F(String p0) {
        StringBuilder var1 = new StringBuilder("<font color='red'>");
        StringBuilder var2 = var1.append(p0);
        StringBuilder var3 = var1.append("</font>");
        String var4 = var1.toString();
        Spanned var5 = Html.fromHtml(var4);
        View var6 = this.q.findViewById(16908290);
        Snackbar var7 = v.U(var6, var5, 0);
        var7.l();
        return;
    }

    public void G(int p0) {
        View var1 = this.q.findViewById(16908290);
        Resources var2 = var1.getResources();
        CharSequence var3 = var2.getText(p0);
        Snackbar var4 = Snackbar.i(var1, var3, -1);
        var4.l();
        return;
    }

    public Object g(Object[] p0) {
        Boolean var1 = this.y(p0);
        return var1;
    }

    public void o() {
        this.h.R();
        if (this.m != null && this.m != 0) {
            // jump to target [offset 14]
        }
        k var5 = TextEditorActivity.o0(this.q);
        var5.k0(1);
        this.m = 1;
        if (this.o != null && this.o != 0) {
            // jump to target [offset 7]
        }
        TextEditorActivity.T(this.q);
        this.x();
        return;
    }

    public void q(Object p0) {
        this.B(p0);
        return;
    }

    public void r() {
        k var1 = TextEditorActivity.o0(this.q);
        var1.n0();
        boolean var3 = TextEditorActivity.p0(this.q);
        this.o = var3;
        if (var3 != null && var3 != 0) {
            // jump to target [offset 7]
        }
        TextEditorActivity.q0(this.q);
        return;
    }

    public Boolean y(Void[] p0) {
        this.E();
        k var2 = TextEditorActivity.r0(this.q);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 121]
        }
        if (this.o != null && this.o != 0) {
            // jump to target [offset 117]
        }
        k var9 = TextEditorActivity.r0(this.q);
        o0 var10 = var9.e();
        k var11 = z.e(var10);
        boolean var12 = var11.a();
        if (var12 != null && var12 != 0) {
            // jump to target [offset 28]
        }
        boolean var16 = var11.i(10000L, r1);
        if (var16 == null || var16 == 0) {
            // jump to target [offset 3]
        }
        IOException var20 = new IOException("Not connected to network storage");
        throw var20;
        k var22 = TextEditorActivity.r0(this.q);
        String var23 = var22.f();
        j var24 = var11.A(var23);
        k var25 = TextEditorActivity.o0(this.q);
        String var26 = TextEditorActivity.s0(this.q);
        j var27 = var25.A(var26);
        File var28 = var24.E();
        long var29 = var28.lastModified();
        k var30 = TextEditorActivity.o0(this.q);
        TextEditorActivity$e$a var31 = new TextEditorActivity$e$a(this);
        var30.t0(var27, var11, var24, this, var31);
        c var33 = c.b();
        var33.j(var24, var29, r7);
        this.p = var33;
        IOException var36 = new IOException(var33);
        throw var36;
        boolean var38 = t.b2();
        if (var38 == null || var38 == 0) {
            // jump to target [offset 24]
        }
        k var42 = TextEditorActivity.o0(this.q);
        boolean var43 = var42.Y();
        if (var43 == null || var43 == 0) {
            // jump to target [offset 12]
        }
        k var47 = TextEditorActivity.o0(this.q);
        var47.n(0);
        k var49 = TextEditorActivity.o0(this.q);
        String var50 = TextEditorActivity.s0(this.q);
        j var51 = var49.A(var50);
        TextEditorActivity.t0(this.q, var51);
        TextEditorActivity.Q(this.q, -1L, var50, -1L, var50);
        return Boolean.TRUE;
        if (this.p != null && this.p != 0) {
            // jump to target [offset 4]
        }
        this.p = Boolean.TRUE;
        k var59 = TextEditorActivity.o0(this.q);
        String var60 = TextEditorActivity.s0(this.q);
        j var61 = var59.A(var60);
        TextEditorActivity.t0(this.q, var61);
        return Boolean.FALSE;
    }
}
