// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.texteditor.TextEditorActivity$d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import ax.q7.o;
import ax.vn.g;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.k;

class TextEditorActivity$d extends o {

    private boolean h;
    private boolean i;
    private k j;
    private k k;
    private String l;
    private g m;
    final TextEditorActivity n;

    public TextEditorActivity$d(TextEditorActivity p0) {
        this.n = p0;
        super(o$e.Y);
        return;
    }

    private int B(k p0, j p1) {
        InputStream var1 = p0.H(p1, 0L);
        Charset var2 = TextEditorActivity.P(this.n);
        InputStreamReader var3 = new InputStreamReader(var1, var2);
        e var4 = new e(this);
        a var5 = new a(var3, 200000, 10, var4);
        g var6 = h.b(var5);
        var5.close();
        boolean var7 = this.isCancelled();
        if (var7) {
            if (var6 == null) { break; }
            var6.R();
            return -10;
        }
        int var8 = var6.A();
        int var9 = TextEditorActivity.l0(this.n, var8);
        this.m = var6;
        return 0;
        var5.close();
        var12.addSuppressed(var13);
        throw var12;
        b var14 = c.h();
        b var15 = var14.d("TEXT EDITOR OOM");
        String var16 = var11.getMessage();
        b var17 = var15.g(var16);
        var17.h();
        if (var6 != null) {
            var6.R();
        }
        return -1;
        if (var6 != null) {
            var6.R();
        }
        throw var10;
        if (var6 != null) {
            var6.R();
        }
        return -10;
        if (var6 != null) {
            var6.R();
        }
        return -3;
    }

    private void C() {
        if (this.h) {
            return;
        }
        k var1 = TextEditorActivity.o0(this.n);
        var1.k0(false);
        if (this.j != null) {
            k var2 = TextEditorActivity.o0(this.n);
            if (this.j != var2) {
                this.j.k0(false);
            }
        }
        this.h = true;
        return;
    }

    public void A(Integer p0) {
        this.C();
        TextEditorActivity$d var1 = TextEditorActivity.e0(this.n, null);
        boolean var2 = this.n.isFinishing();
        if (!var2) {
            boolean var3 = this.n.isDestroyed();
            if (!(var3)) {
                int var4 = p0.intValue();
                if (var4 != 0) {
                    ProgressBar var5 = TextEditorActivity.a0(this.n);
                    var5.setVisibility(8);
                }
                int var6 = p0.intValue();
                if (var6 == 0) {
                    b var7 = TextEditorActivity.g0(this.n);
                    var7.setLineSeparator(q.n0);
                    b var8 = TextEditorActivity.g0(this.n);
                    var8.setText(this.m);
                    this.m = null;
                    b var9 = TextEditorActivity.g0(this.n);
                    boolean var10 = TextEditorActivity.b0(this.n);
                    var9.setEditable((var10 ^ 1));
                    if (!(this.i)) {
                    }
                    TextEditorActivity.W(this.n, TextEditorActivity$b.X);
                    TextEditorActivity.h0(this.n);
                    String var11 = TextEditorActivity.i0(this.n);
                    if (var11 == null) { break; }
                    String var12 = TextEditorActivity.j0(this.n);
                    if (var12 == null) { break; }
                    a var13 = a.i();
                    a$d var14 = var13.o("text_editor_open");
                    String var15 = TextEditorActivity.i0(this.n);
                    a$d var16 = var14.b("loc", var15);
                    String var17 = TextEditorActivity.j0(this.n);
                    a$d var18 = var16.b("ext", var17);
                    int var19 = TextEditorActivity.k0(this.n);
                    String var20 = a$f.a(var19);
                    a$d var21 = var18.b("range", var20);
                    var21.c();
                    return;
                }
                int var22 = p0.intValue();
                if (var22 == -1) {
                    Toast var23 = Toast.makeText(this.n, 2131951974, 1);
                    var23.show();
                    this.n.finish();
                    return;
                }
                int var24 = p0.intValue();
                if (var24 == -3) {
                    Toast var25 = Toast.makeText(this.n, 2131951960, 1);
                    var25.show();
                    this.n.finish();
                    return;
                }
                Toast var26 = Toast.makeText(this.n, 2131951941, 1);
                var26.show();
                this.n.finish();
                return;
            }
        }
        if (this.m != null) {
            this.m.R();
        }
        return;
    }

    public Object g(Object[] p0) {
        Integer var1 = this.y(p0);
        return var1;
    }

    public void o() {
        super.o();
        this.C();
        if (this.m != null) {
            this.m.R();
        }
        TextEditorActivity$d var1 = TextEditorActivity.e0(this.n, null);
        return;
    }

    public void q(Object p0) {
        this.A(p0);
        return;
    }

    public void r() {
        ProgressBar var1 = TextEditorActivity.a0(this.n);
        var1.setIndeterminate(true);
        ProgressBar var2 = TextEditorActivity.a0(this.n);
        var2.setVisibility(0);
        String var3 = TextEditorActivity.s0(this.n);
        this.l = var3;
        k var4 = TextEditorActivity.o0(this.n);
        this.k = var4;
        k var5 = TextEditorActivity.o0(this.n);
        var5.n0();
        return;
    }

    public void w(k p0, j p1) {
        InputStream var1 = p0.H(p1, 0L);
        BufferedInputStream var2 = new BufferedInputStream(var1);
        c var3 = new c(null);
        int var4 = var2.read(new byte[4096]);
        if (var4 != -1) {
            var3.d(new byte[4096], 0, var4);
            String var5 = var3.c();
            if (var5 == null) { continue; }
            continue;
            continue;
            continue;
        }
        var3.a();
        String var11 = var3.c();
        if (var11 != null) {
            boolean var12 = "US-ASCII".equals(var11);
            if (var12) {
                Charset var13 = Charset.defaultCharset();
                Charset var14 = TextEditorActivity.R(this.n, var13);
            } else {
                Charset var15 = Charset.forName(var11);
                Charset var16 = TextEditorActivity.R(this.n, var15);
            }
        }
        Charset var17 = TextEditorActivity.P(this.n);
        if (var17 == null) {
            Charset var18 = Charset.defaultCharset();
            Charset var19 = TextEditorActivity.R(this.n, var18);
        }
        var2.close();
        var7.printStackTrace();
        Charset var25 = TextEditorActivity.P(this.n);
        if (var25 == null) {
            Charset var26 = Charset.defaultCharset();
            Charset var27 = TextEditorActivity.R(this.n, var26);
        }
        if (var2 != null) {
            var2.close();
        }
        Logger var28 = TextEditorActivity.m0();
        StringBuilder var29 = new StringBuilder("DETECTED ENCODING : ");
        Charset var30 = TextEditorActivity.P(this.n);
        String var31 = var30.name();
        var29.append(var31);
        String var32 = var29.toString();
        var28.fine(var32);
        return;
        Charset var33 = TextEditorActivity.P(this.n);
        if (var33 == null) {
            Charset var34 = Charset.defaultCharset();
            Charset var35 = TextEditorActivity.R(this.n, var34);
        }
        if (var2 != null) {
            var2.close();
        }
        throw var6;
    }

    public void x(k p0, j p1) {
        InputStream var1 = p0.H(p1, 0L);
        Charset var2 = TextEditorActivity.P(this.n);
        InputStreamReader var3 = new InputStreamReader(var1, var2);
        a var4 = new a(var3);
        int var5 = var4.read(new char[2048]);
        if (var5 != -1) {
            String var6 = new String(new char[2048], 0, var5);
            int var7 = TextEditorActivity.u0(var6, "\n");
            int var8 = TextEditorActivity.u0(var6, "\r\n");
            if (false) {
                if (var5 > 0) {
                    if (new char[2048][0] == 10) {
                        continue;
                    }
                }
            }
            if (var5 > 0) {
                if (new char[2048][(var5 + -1)] != 13) {
                }
            }
            if (var7 == 0) { continue; }
            if (var7 <= (var8 * 2)) { break; }
        }
        String var12 = TextEditorActivity.f0(this.n, "\r\n");
        String var13 = TextEditorActivity.d0(this.n);
        if (var13 == null) {
            String var14 = TextEditorActivity.f0(this.n, "\n");
        }
        var4.close();
        var10.printStackTrace();
        String var18 = TextEditorActivity.d0(this.n);
        if (var18 == null) {
            String var19 = TextEditorActivity.f0(this.n, "\n");
        }
        if (var4 != null) {
            var4.close();
        }
        Logger var20 = TextEditorActivity.m0();
        String var21 = TextEditorActivity.d0(this.n);
        boolean var22 = "\r\n".equals(var21);
        if (!(var22)) {
        }
        String var23 = "DETECTED NEWLINE : ".concat("LF");
        var20.fine(var23);
        return;
        String var24 = TextEditorActivity.d0(this.n);
        if (var24 == null) {
            String var25 = TextEditorActivity.f0(this.n, "\n");
        }
        if (var4 != null) {
            var4.close();
        }
        throw var9;
    }

    public Integer y(Void[] p0) {
        k var1 = TextEditorActivity.o0(this.n);
        String var2 = TextEditorActivity.s0(this.n);
        j var3 = var1.A(var2);
        TextEditorActivity.t0(this.n, var3);
        boolean var4 = TextEditorActivity.b0(this.n);
        if (!var4) {
            k var5 = TextEditorActivity.V(this.n);
            var5.f();
            k var6 = TextEditorActivity.V(this.n);
            var6.g();
            k var7 = TextEditorActivity.V(this.n);
            boolean var8 = var7.l();
            this.i = var8;
        }
        if (this.i) {
            k var9 = TextEditorActivity.V(this.n);
            k$b var10 = var9.t();
        }
        TextEditorActivity$c var11 = TextEditorActivity.c0(this.n);
        if (this.i) {
            k var12 = TextEditorActivity.V(this.n);
            boolean var13 = var12.o(null, var11.a, var11.b);
            if (var13) {
                k var14 = TextEditorActivity.V(this.n);
                File var15 = var14.m();
                String var16 = var15.getAbsolutePath();
                this.l = var16;
                k var17 = TextEditorActivity.V(this.n);
                File var18 = var17.m();
                k var19 = z.f(var18);
                this.j = var19;
                k var20 = TextEditorActivity.o0(this.n);
                if (var19 != var20) {
                    this.j.n0();
                }
                this.k = this.j;
            } else {
                if (this.i) {
                    k var21 = TextEditorActivity.V(this.n);
                    var21.j();
                    this.i = false;
                }
            }
        }
        if (this.i) {
            j var22 = this.k.A(this.l);
        }
        boolean var23 = this.z(var22);
        if (var23) {
            Integer var24 = Integer.valueOf(-1);
            return var24;
        }
        if (false) {
            Charset var25 = TextEditorActivity.R(this.n, 0.b);
            String var26 = TextEditorActivity.f0(this.n, 0.c);
        } else {
            this.w(this.k, var22);
            this.x(this.k, var22);
        }
        int var27 = this.B(this.k, var22);
        Integer var28 = Integer.valueOf(var27);
        return var28;
        Integer var29 = Integer.valueOf(-10);
        return var29;
    }

    public boolean z(j p0) {
        long var1 = p0.i();
        if (Long.compare(var1, 102400L) < 0) {
            return false;
        }
        long var2 = p0.i();
        if (Long.compare((var2 / 1048576L), 30L) > 0) {
            return true;
        }
        Context var3 = this.n.getApplicationContext();
        Object var4 = var3.getSystemService("activity");
        int var5 = var4.getMemoryClass();
        if (Long.compare((var2 / 1048576L), ((long) ((var5 * 4) / 10))) > 0) {
            return true;
        }
        Runtime var6 = Runtime.getRuntime();
        long var7 = var6.totalMemory();
        Runtime var8 = Runtime.getRuntime();
        long var9 = var8.freeMemory();
        long var10 = Debug.getNativeHeapAllocatedSize();
        Runtime var11 = Runtime.getRuntime();
        long var12 = var11.maxMemory();
        if (Long.compare((var2 / 1048576L), (((((var12 - (var7 - var9)) - var10) / 1048576L) * 4L) / 10L)) > 0) {
            return true;
        }
        return false;
    }
}
