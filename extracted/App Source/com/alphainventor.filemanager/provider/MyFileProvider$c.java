// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        String var1 = p0.getEncodedPath();
        if (var1 != null) {
            int var2 = var1.indexOf(47, 1);
            String var3 = var1.substring(1, var2);
            String var4 = Uri.decode(var3);
            this.c = var4;
            String var5 = var1.substring(var2);
            String var6 = Uri.decode(var5);
            this.d = var6;
            boolean var7 = "root".equals(this.c);
            if (!var7) {
                boolean var8 = "external_files".equals(this.c);
                if (var8) {
                } else {
                }
            }
            this.b = false;
            if (0 != 0) {
                k var9 = z.g(this.d);
                o0 var10 = var9.T();
                this.a = var10;
                return;
            }
            o0 var11 = o0.h(this.c);
            this.a = var11;
        }
        return;
    }

    private static String a(o0 p0, String p1) {
        StringBuilder var1 = new StringBuilder();
        String var2 = p0.k();
        String var3 = Uri.encode(var2);
        var1.append(var3);
        String var4 = Uri.encode(p1, "/");
        var1.append(var4);
        String var5 = var1.toString();
        return var5;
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
        if (var1 == null) {
            b.f();
            return null;
        }
        k var2 = new k(var1, this.d);
        return var2;
    }

    public o0 e() {
        return this.a;
    }

    public String f() {
        if (this.d != null) {
            String var1 = h1.k(this.d);
            String var2 = x.f(var1);
            if (var2 != null) {
                return var2;
            }
        }
        return "application/octet-stream";
    }

    public boolean i() {
        if (!this.b) {
            if (this.a == null) {
            } else {
                i var1 = this.a.d();
                boolean var2 = i.U(var1);
                if (!var2) {
                    i var3 = this.a.d();
                    boolean var4 = i.i0(var3);
                    if (var4) {
                    } else {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public boolean j() {
        if (!this.b) {
            if (this.a == null) {
            } else {
                i var1 = this.a.d();
                boolean var2 = i.d0(var1);
                return var2;
            }
        }
        return false;
    }

    public boolean k() {
        return this.b;
    }

    public boolean l() {
        if (!this.b) {
            if (this.a == null) {
            } else {
                i var1 = this.a.d();
                boolean var2 = i.h0(var1);
                return var2;
            }
        }
        return false;
    }
}
