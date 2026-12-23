// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        g var1 = TextEditorActivity.N(p0);
        this.h = var1;
        Charset var2 = TextEditorActivity.P(p0);
        this.i = var2;
        String var3 = TextEditorActivity.d0(p0);
        this.j = var3;
        long var4 = TextEditorActivity.n0(p0);
        this.k = var4;
        return;
    }

    private boolean A(File p0) {
        k var1 = TextEditorActivity.o0(this.q);
        String var2 = TextEditorActivity.s0(this.q);
        j var3 = var1.A(var2);
        if (r6 >= 0) {
            boolean var4 = var3.h();
            if (var4) {
                long var5 = var3.i();
                long var6 = p0.length();
                if (p0 == null) {
                    long var7 = var3.j();
                    if (p0 == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private boolean C(File p0) {
        FileInputStream var1 = new FileInputStream(p0);
        String var2 = TextEditorActivity.s0(this.q);
        OutputStream var3 = this.z(var2);
        long var4 = j0.b(var1, var3);
        if (var3 != null) {
            var3.close();
        } else {
            var1.close();
            this.D();
            return true;
            if (var7 != null) {
                var7.close();
                var8.addSuppressed(var9);
            }
            throw var8;
        }
        var1.close();
        var5.addSuppressed(var10);
        throw var5;
        b var11 = c.q("TextEditor save restore failed");
        String var12 = var6.getMessage();
        String var13 = String.valueOf(var12);
        b var14 = var11.g(var13);
        var14.h();
        return false;
    }

    private void D() {
        k var1 = TextEditorActivity.o0(this.q);
        i var2 = var1.u();
        if (r5 >= 0) {
            if (!(var2 instanceof m1)) {
            } else {
                k var3 = TextEditorActivity.o0(this.q);
                String var4 = TextEditorActivity.s0(this.q);
                j var5 = var3.A(var4);
                boolean var6 = var2.d(var5, this.l, 0L);
            }
        }
        return;
    }

    private void E() {
        File var1 = this.w();
        String var2 = TextEditorActivity.s0(this.q);
        OutputStream var3 = this.z(var2);
        TextEditorActivity.Q0(var3, this.i, this.j, this.h);
        if (var1 != null) {
            boolean var4 = var1.delete();
        }
        return;
        continue;
        continue;
        continue;
        continue;
        if (1 == 0) {
            if (var1 != null) {
                boolean var12 = this.A(var1);
                if (var12) { break; }
            }
        }
        if (var1 != null) {
            boolean var13 = this.C(var1);
            if (var13) {
            } else {
            }
        }
        throw var6;
        if (var1 != null) {
            if (0 != 0) {
                boolean var15 = var1.delete();
            }
        }
        throw var5;
    }

    private File w() {
        k var1 = TextEditorActivity.o0(this.q);
        String var2 = TextEditorActivity.s0(this.q);
        j var3 = var1.A(var2);
        boolean var4 = var3.h();
        if (!var4) {
            return null;
        }
        File var5 = this.q.getCacheDir();
        File var6 = new File(var5, "text-editor-save-backup");
        boolean var7 = var6.isDirectory();
        if (!var7) {
            boolean var8 = var6.mkdirs();
            if (var8) {
            } else {
                e.g("Could not create save backup directory");
                return null;
            }
        }
        long var9 = var3.j();
        this.l = var9;
        File var10 = File.createTempFile("save", ".bak", var6);
        k var11 = TextEditorActivity.o0(this.q);
        InputStream var12 = var11.H(var3, 0L, r5);
        FileOutputStream var13 = new FileOutputStream(var10);
        long var14 = j0.b(var12, var13);
        var13.close();
        if (var12 != null) {
            var12.close();
            return var10;
        } else {
            return var10;
            var18.close();
            var19.addSuppressed(var20);
            throw var19;
            if (var12 != null) {
                var12.close();
                var18.addSuppressed(var21);
            }
            throw var18;
            boolean var22 = var10.delete();
            throw var15;
        }
        boolean var23 = var10.delete();
        y5.p(var17);
        return var16;
        y5.p(var24);
        return var16;
    }

    private void x() {
        TextEditorActivity$e var1 = TextEditorActivity.Y(this.q);
        if (var1 == this) {
            TextEditorActivity$e var2 = TextEditorActivity.Z(this.q, null);
            this.q.invalidateOptionsMenu();
        }
        return;
    }

    private OutputStream z(String p0) {
        k var1 = TextEditorActivity.o0(this.q);
        i var2 = var1.u();
        if ((var2 instanceof s)) {
            OutputStream var3 = var2.c(p0, false);
            return var3;
        }
        if ((var2 instanceof f)) {
            OutputStream var4 = var2.c(p0, false);
            return var4;
        }
        e.g("Unsupported file helper for text save");
        return null;
    }

    public void B(Boolean p0) {
        this.h.R();
        if (!this.m) {
            k var1 = TextEditorActivity.o0(this.q);
            var1.k0(true);
            this.m = true;
        }
        if (!this.o) {
            TextEditorActivity.T(this.q);
        }
        this.x();
        boolean var2 = p0.booleanValue();
        if (var2) {
            TextEditorActivity$b var3 = TextEditorActivity.U(this.q);
            if (var3 == TextEditorActivity$b.n0) {
            } else {
                long var4 = TextEditorActivity.n0(this.q);
                if (this.q == null) {
                } else {
                }
                if (0 != 0) {
                    k var5 = TextEditorActivity.V(this.q);
                    var5.j();
                    TextEditorActivity.W(this.q, TextEditorActivity$b.Z);
                } else {
                    TextEditorActivity.X(this.q);
                }
                if (this.n) {
                    if (0 != 0) {
                        this.q.finish();
                        return;
                    }
                }
                if (0 != 0) {
                    this.G(2131952359);
                }
            }
            return;
        }
        boolean var6 = j.o(this.q);
        if (var6) {
            if (this.p != null) {
                StringBuilder var7 = new StringBuilder();
                String var8 = this.q.getString(2131951943);
                var7.append(var8);
                var7.append(" : ");
                String var9 = this.p.getMessage();
                var7.append(var9);
                String var10 = var7.toString();
            } else {
                String var11 = this.q.getString(2131951943);
            }
        }
        this.F(var11);
        TextEditorActivity.X(this.q);
        return;
    }

    public void F(String p0) {
        StringBuilder var1 = new StringBuilder("<font color='red'>");
        var1.append(p0);
        var1.append("</font>");
        String var2 = var1.toString();
        Spanned var3 = Html.fromHtml(var2);
        View var4 = this.q.findViewById(16908290);
        Snackbar var5 = v.U(var4, var3, 0);
        var5.l();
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
        if (!this.m) {
            k var1 = TextEditorActivity.o0(this.q);
            var1.k0(true);
            this.m = true;
        }
        if (!this.o) {
            TextEditorActivity.T(this.q);
        }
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
        boolean var2 = TextEditorActivity.p0(this.q);
        this.o = var2;
        if (!var2) {
            TextEditorActivity.q0(this.q);
        }
        return;
    }

    public Boolean y(Void[] p0) {
        this.E();
        k var1 = TextEditorActivity.r0(this.q);
        if (var1 != null) {
            if (!this.o) {
                k var2 = TextEditorActivity.r0(this.q);
                o0 var3 = var2.e();
                k var4 = z.e(var3);
                boolean var5 = var4.a();
                if (!var5) {
                    boolean var6 = var4.i(10000L, r1);
                    if (var6) {
                    } else {
                        IOException var7 = new IOException("Not connected to network storage");
                        throw var7;
                        continue;
                    }
                }
                k var11 = TextEditorActivity.r0(this.q);
                String var12 = var11.f();
                j var13 = var4.A(var12);
                k var14 = TextEditorActivity.o0(this.q);
                String var15 = TextEditorActivity.s0(this.q);
                j var16 = var14.A(var15);
                File var17 = var13.E();
                long var18 = var17.lastModified();
                k var19 = TextEditorActivity.o0(this.q);
                TextEditorActivity$e$a var20 = new TextEditorActivity$e$a(this);
                var19.t0(var16, var4, var13, this, var20);
                c var21 = c.b();
                var21.j(var13, var18, r7);
                this.p = var9;
                IOException var22 = new IOException(var9);
                throw var22;
            }
        }
        boolean var23 = t.b2();
        if (var23) {
            k var24 = TextEditorActivity.o0(this.q);
            boolean var25 = var24.Y();
            if (var25) {
                k var26 = TextEditorActivity.o0(this.q);
                var26.n(null);
            }
        }
        k var27 = TextEditorActivity.o0(this.q);
        String var28 = TextEditorActivity.s0(this.q);
        j var29 = var27.A(var28);
        TextEditorActivity.t0(this.q, var29);
        TextEditorActivity.Q(this.q, -1L, var28, -1L, var28);
        return Boolean.TRUE;
        if (this.p == null) {
            this.p = var8;
        }
        k var30 = TextEditorActivity.o0(this.q);
        String var31 = TextEditorActivity.s0(this.q);
        j var32 = var30.A(var31);
        TextEditorActivity.t0(this.q, var32);
        return Boolean.FALSE;
    }
}
