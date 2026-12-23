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
        InputStream var1 = p0.H(p1, 0L, r5);
        Charset var2 = TextEditorActivity.P(this.n);
        InputStreamReader var3 = new InputStreamReader(var1, var2);
        e var4 = new e(this);
        a var5 = new a(var3, 200000, 10, var4);
        g var6 = h.b(var5);
        var5.close();
        boolean var8 = this.isCancelled();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 8]
        }
        if (var6 == null || var6 == 0) {
            // jump to target [offset 76]
        }
        var6.R();
        return -10;
        int var17 = var6.A();
        int var18 = TextEditorActivity.l0(this.n, var17);
        this.m = var6;
        return 0;
        var5.close();
        0.addSuppressed(var17);
        throw 0;
        b var24 = c.h();
        b var25 = var24.d("TEXT EDITOR OOM");
        String var26 = 0.getMessage();
        b var27 = var25.g(var26);
        var27.h();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.R();
        return -1;
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.R();
        throw -1;
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.R();
        return "TEXT EDITOR OOM";
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.R();
        return -3;
    }

    private void C() {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 3]
        }
        return;
        k var5 = TextEditorActivity.o0(this.n);
        var5.k0(0);
        if (this.j == null || this.j == 0) {
            // jump to target [offset 15]
        }
        k var10 = TextEditorActivity.o0(this.n);
        if (this.j == var10) {
            // jump to target [offset 7]
        }
        this.j.k0(0);
        this.h = 1;
        return;
    }

    public void A(Integer p0) {
        this.C();
        TextEditorActivity$d var2 = TextEditorActivity.e0(this.n, 0);
        boolean var3 = this.n.isFinishing();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 231]
        }
        boolean var7 = this.n.isDestroyed();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 4]
        }
        int var11 = p0.intValue();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 13]
        }
        ProgressBar var15 = TextEditorActivity.a0(this.n);
        var15.setVisibility(8);
        int var17 = p0.intValue();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 131]
        }
        b var21 = TextEditorActivity.g0(this.n);
        var21.setLineSeparator(q.n0);
        b var23 = TextEditorActivity.g0(this.n);
        var23.setText(this.m);
        this.m = 0;
        b var26 = TextEditorActivity.g0(this.n);
        boolean var27 = TextEditorActivity.b0(this.n);
        var26.setEditable(var27);
        if (this.i == null || this.i == 0) {
            // jump to target [offset 5]
        }
        TextEditorActivity.W(this.n, TextEditorActivity$b.X);
        TextEditorActivity.h0(this.n);
        String var34 = TextEditorActivity.i0(this.n);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 137]
        }
        String var38 = TextEditorActivity.j0(this.n);
        if (var38 == null || var38 == 0) {
            // jump to target [offset 129]
        }
        a var42 = a.i();
        a$d var43 = var42.o("text_editor_open");
        String var44 = TextEditorActivity.i0(this.n);
        a$d var45 = var43.b("loc", var44);
        String var46 = TextEditorActivity.j0(this.n);
        a$d var47 = var45.b("ext", var46);
        int var48 = TextEditorActivity.k0(this.n);
        String var49 = a$f.a(var48);
        a$d var50 = var47.b("range", var49);
        var50.c();
        return;
        int var53 = var50.intValue();
        if (var53 != -1) {
            // jump to target [offset 20]
        }
        Toast var57 = Toast.makeText(this.n, 2131951974, 1);
        var57.show();
        this.n.finish();
        return;
        int var61 = this.n.intValue();
        if (var61 != -3) {
            // jump to target [offset 18]
        }
        Toast var65 = Toast.makeText(this.n, 2131951960, 1);
        var65.show();
        this.n.finish();
        return;
        Toast var69 = Toast.makeText(this.n, 2131951941, 1);
        var69.show();
        this.n.finish();
        return;
        if (this.m == null || this.m == 0) {
            // jump to target [offset 5]
        }
        this.m.R();
        return;
    }

    public Object g(Object[] p0) {
        Integer var1 = this.y(p0);
        return var1;
    }

    public void o() {
        super.o();
        this.C();
        if (this.m == null || this.m == 0) {
            // jump to target [offset 5]
        }
        this.m.R();
        TextEditorActivity$d var7 = TextEditorActivity.e0(this.n, 0);
        return;
    }

    public void q(Object p0) {
        this.A(p0);
        return;
    }

    public void r() {
        ProgressBar var1 = TextEditorActivity.a0(this.n);
        var1.setIndeterminate(1);
        ProgressBar var3 = TextEditorActivity.a0(this.n);
        var3.setVisibility(0);
        String var5 = TextEditorActivity.s0(this.n);
        this.l = var5;
        k var7 = TextEditorActivity.o0(this.n);
        this.k = var7;
        k var9 = TextEditorActivity.o0(this.n);
        var9.n0();
        return;
    }

    public void w(k p0, j p1) {
        InputStream var1 = p0.H(p1, 0L, r3);
        BufferedInputStream var2 = new BufferedInputStream(var1);
        c var3 = new c(0);
        int var4 = var2.read(new byte[4096]);
        if (var4 == -1) {
            // jump to target [offset 26]
        }
        var3.d(new byte[4096], 0, var4);
        String var9 = var3.c();
        if (var9 == null || var9 == 0) {
            // jump to target [offset -15]
        }
        var3.a();
        String var14 = var3.c();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 27]
        }
        boolean var18 = "US-ASCII".equals(var14);
        if (var18 == null || var18 == 0) {
            // jump to target [offset 10]
        }
        Charset var22 = Charset.defaultCharset();
        Charset var23 = TextEditorActivity.R(this.n, var22);
        Charset var24 = Charset.forName(var22);
        Charset var25 = TextEditorActivity.R(this.n, var24);
        Charset var26 = TextEditorActivity.P(this.n);
        if (var26 != null && var26 != 0) {
            // jump to target [offset 11]
        }
        Charset var30 = Charset.defaultCharset();
        Charset var31 = TextEditorActivity.R(this.n, var30);
        var2.close();
        this.n.printStackTrace();
        Charset var34 = TextEditorActivity.P(this.n);
        if (var34 != null && var34 != 0) {
            // jump to target [offset 11]
        }
        Charset var38 = Charset.defaultCharset();
        Charset var39 = TextEditorActivity.R(this.n, var38);
        if (this.n == null || this.n == 0) {
            // jump to target [offset 5]
        }
        this.n.close();
        Logger var44 = TextEditorActivity.m0();
        StringBuilder var45 = new StringBuilder("DETECTED ENCODING : ");
        Charset var46 = TextEditorActivity.P(this.n);
        String var47 = var46.name();
        StringBuilder var48 = var45.append(var47);
        String var49 = var45.toString();
        var44.fine(var49);
        return;
        Charset var52 = TextEditorActivity.P(this.n);
        if (var52 != null && var52 != 0) {
            // jump to target [offset 11]
        }
        Charset var56 = Charset.defaultCharset();
        Charset var57 = TextEditorActivity.R(this.n, var56);
        if (var47 == null || var47 == 0) {
            // jump to target [offset 5]
        }
        var47.close();
        throw var44;
    }

    public void x(k p0, j p1) {
        InputStream var1 = p0.H(p1, 0L, r6);
        Charset var2 = TextEditorActivity.P(this.n);
        InputStreamReader var3 = new InputStreamReader(var1, var2);
        a var4 = new a(var3);
        int var5 = var4.read(new char[2048]);
        if (var5 == -1) {
            // jump to target [offset 56]
        }
        String var9 = new String(new char[2048], 0, var5);
        int var10 = TextEditorActivity.u0(var9, "\n");
        int var11 = TextEditorActivity.u0(var9, "\r\n");
        if (0 == null || 0 == 0) {
            // jump to target [offset 22]
        }
        if (var5 <= 0) {
            // jump to target [offset 20]
        }
        if (new char[2048][0] != 10) {
            // jump to target [offset 14]
        }
        if (var5 <= 0) {
            // jump to target [offset 13]
        }
        if (new char[2048][var5] != 13) {
            // jump to target [offset 4]
        }
        if (var10 == null || var10 == 0) {
            // jump to target [offset -55]
        }
        if (var10 <= var11) {
            // jump to target [offset 4]
        }
        String var33 = TextEditorActivity.f0(this.n, "\r\n");
        String var34 = TextEditorActivity.d0(this.n);
        if (var34 != null && var34 != 0) {
            // jump to target [offset 7]
        }
        String var38 = TextEditorActivity.f0(this.n, "\n");
        var4.close();
        this.n.printStackTrace();
        String var41 = TextEditorActivity.d0(this.n);
        if (var41 != null && var41 != 0) {
            // jump to target [offset 7]
        }
        String var45 = TextEditorActivity.f0(this.n, "\n");
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.close();
        Logger var50 = TextEditorActivity.m0();
        String var51 = TextEditorActivity.d0(this.n);
        boolean var52 = "\r\n".equals(var51);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 5]
        }
        String var56 = "DETECTED NEWLINE : ".concat("LF");
        var50.fine(var56);
        return;
        String var59 = TextEditorActivity.d0(this.n);
        if (var59 != null && var59 != 0) {
            // jump to target [offset 7]
        }
        String var63 = TextEditorActivity.f0(this.n, "\n");
        if (0 == null || 0 == 0) {
            // jump to target [offset 5]
        }
        0.close();
        throw var50;
    }

    public Integer y(Void[] p0) {
        k var1 = TextEditorActivity.o0(this.n);
        String var2 = TextEditorActivity.s0(this.n);
        j var3 = var1.A(var2);
        TextEditorActivity.t0(this.n, var3);
        boolean var5 = TextEditorActivity.b0(this.n);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 32]
        }
        k var9 = TextEditorActivity.V(this.n);
        var9.f();
        k var11 = TextEditorActivity.V(this.n);
        var11.g();
        k var13 = TextEditorActivity.V(this.n);
        boolean var14 = var13.l();
        this.i = var14;
        if (this.i == null || this.i == 0) {
            // jump to target [offset 14]
        }
        k var19 = TextEditorActivity.V(this.n);
        k$b var20 = var19.t();
        TextEditorActivity$c var21 = TextEditorActivity.c0(this.n);
        if (this.i == null || this.i == 0) {
            // jump to target [offset 69]
        }
        k var25 = TextEditorActivity.V(this.n);
        boolean var26 = var25.o(0, var21.a, r5, var21.b, r7);
        if (var26 == null || var26 == 0) {
            // jump to target [offset 53]
        }
        k var30 = TextEditorActivity.V(this.n);
        File var31 = var30.m();
        String var32 = var31.getAbsolutePath();
        this.l = var32;
        k var34 = TextEditorActivity.V(this.n);
        File var35 = var34.m();
        k var36 = z.f(var35);
        this.j = var36;
        k var38 = TextEditorActivity.o0(this.n);
        if (var36 == var38) {
            // jump to target [offset 7]
        }
        this.j.n0();
        this.k = this.j;
        if (this.i == null || this.i == 0) {
            // jump to target [offset 14]
        }
        k var47 = TextEditorActivity.V(this.n);
        var47.j();
        this.i = 0;
        if (this.i == null || this.i == 0) {
            // jump to target [offset 10]
        }
        j var53 = this.k.A(this.l);
        boolean var54 = this.z(var53);
        if (var54 == null || var54 == 0) {
            // jump to target [offset 8]
        }
        Integer var58 = Integer.valueOf(-1);
        return var58;
        if (0 == null || 0 == 0) {
            // jump to target [offset 17]
        }
        Charset var63 = TextEditorActivity.R(this.n, 0.b);
        String var64 = TextEditorActivity.f0(this.n, 0.c);
        this.w(this.k, var58);
        this.x(this.k, var58);
        int var67 = this.B(this.k, var58);
        Integer var68 = Integer.valueOf(var67);
        return var68;
        Integer var70 = Integer.valueOf(-10);
        return var70;
    }

    public boolean z(j p0) {
        long var1 = p0.i();
        if (r5 >= 0) {
            // jump to target [offset 3]
        }
        return 0;
        long var6 = p0.i();
        if (r7 <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        Context var11 = this.n.getApplicationContext();
        Object var12 = var11.getSystemService("activity");
        int var13 = var12.getMemoryClass();
        if (r7 <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        Runtime var18 = Runtime.getRuntime();
        long var19 = var18.totalMemory();
        Runtime var20 = Runtime.getRuntime();
        long var21 = var20.freeMemory();
        long var22 = Debug.getNativeHeapAllocatedSize();
        Runtime var23 = Runtime.getRuntime();
        long var24 = var23.maxMemory();
        if (10L <= 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }
}
