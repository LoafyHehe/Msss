// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.provider.MyFileProvider$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.provider;

import android.net.Uri;
import ax.u6.k;
import ax.x6.o0;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.t;
import java.io.File;

class MyFileProvider$c {

    private o0 a;
    private boolean b;
    String c;
    String d;

    public MyFileProvider$c(Uri p0) {
        super();
        String var2 = p0.getEncodedPath();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 76]
        }
        int var6 = var2.indexOf(47, 1);
        String var7 = var2.substring(1, var6);
        String var8 = Uri.decode(var7);
        this.c = var8;
        String var10 = var2.substring(var6);
        String var11 = Uri.decode(var10);
        this.d = var11;
        boolean var13 = "root".equals(this.c);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 14]
        }
        boolean var17 = "external_files".equals(this.c);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 3]
        }
        this.b = 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 15]
        }
        k var25 = z.g(this.d);
        o0 var26 = var25.T();
        this.a = var26;
        return;
        o0 var29 = o0.h(this.c);
        this.a = var29;
        return;
    }

    private static String a(o0 p0, String p1) {
        StringBuilder var1 = new StringBuilder();
        String var2 = p0.k();
        String var3 = Uri.encode(var2);
        StringBuilder var4 = var1.append(var3);
        String var5 = Uri.encode(p1, "/");
        StringBuilder var6 = var1.append(var5);
        String var7 = var1.toString();
        return var7;
    }

    public static MyFileProvider$c b(Uri p0) {
        MyFileProvider$c var1 = new MyFileProvider$c(p0);
        return var1;
    }

    public static Uri g(j p0) {
        o0 var1 = p0.I();
        String var2 = p0.v();
        String var3 = MyFileProvider$c.a(var1, var2);
        Uri$Builder var4 = new Uri$Builder();
        Uri$Builder var5 = var4.scheme("content");
        Uri$Builder var6 = var5.authority("com.cxinventor.file.explorer.fileprovider");
        Uri$Builder var7 = var6.encodedPath(var3);
        Uri var8 = var7.build();
        return var8;
    }

    public static Uri h(t p0) {
        o0 var1 = p0.s0();
        String var2 = p0.v();
        String var3 = MyFileProvider$c.a(var1, var2);
        Uri$Builder var4 = new Uri$Builder();
        Uri$Builder var5 = var4.scheme("content");
        Uri$Builder var6 = var5.authority("com.cxinventor.file.explorer.fileprovider");
        Uri$Builder var7 = var6.encodedPath(var3);
        Uri var8 = var7.build();
        return var8;
    }

    public File c() {
        File var1 = new File(this.d);
        File var2 = var1.getAbsoluteFile();
        return var2;
    }

    public k d() {
        o0 var1 = this.e();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        b.f();
        return 0;
        k var7 = new k(0, this.d);
        return var7;
    }

    public o0 e() {
        return this.a;
    }

    public String f() {
        if (this.d == null || this.d == 0) {
            // jump to target [offset 13]
        }
        String var4 = h1.k(this.d);
        String var5 = x.f(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return var5;
        return "application/octet-stream";
    }

    public boolean i() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 33]
        }
        if (this.a != null && this.a != 0) {
            // jump to target [offset 3]
        }
        i var7 = this.a.d();
        boolean var8 = i.U(var7);
        if (var8 != null && var8 != 0) {
            // jump to target [offset 16]
        }
        i var12 = this.a.d();
        boolean var13 = i.i0(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        return 1;
        return 0;
    }

    public boolean j() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 16]
        }
        if (this.a != null && this.a != 0) {
            // jump to target [offset 3]
        }
        i var7 = this.a.d();
        boolean var8 = i.d0(var7);
        return var8;
        return 0;
    }

    public boolean k() {
        return this.b;
    }

    public boolean l() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 16]
        }
        if (this.a != null && this.a != 0) {
            // jump to target [offset 3]
        }
        i var7 = this.a.d();
        boolean var8 = i.h0(var7);
        return var8;
        return 0;
    }
}
