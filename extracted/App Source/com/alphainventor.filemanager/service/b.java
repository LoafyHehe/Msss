// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.service.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

import android.content.Context;
import android.net.Uri;
import ax.l6.i;
import ax.u6.k;
import ax.x6.o0;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.k;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.logging.Logger;

public class b {

    private static final Logger f;
    private static b g;
    private Context a;
    private b$b b;
    private CopyOnWriteArrayList c;
    private CopyOnWriteArraySet d;
    private CopyOnWriteArraySet e;

    static {
        Logger var1 = j.a(b.class);
        b.f = var1;
        return;
    }

    private b(Context p0) {
        super();
        this.b = b$b.c;
        CopyOnWriteArrayList var3 = new CopyOnWriteArrayList();
        this.c = var3;
        CopyOnWriteArraySet var5 = new CopyOnWriteArraySet();
        this.d = var5;
        CopyOnWriteArraySet var7 = new CopyOnWriteArraySet();
        this.e = var7;
        Context var9 = p0.getApplicationContext();
        this.a = var9;
        return;
    }

    private boolean e(String p0) {
        String var1 = h1.q(p0);
        boolean var2 = this.e.add(var1);
        return var2;
    }

    public static b i(Context p0) {
        if (b.g != null && b.g != 0) {
            // jump to target [offset 12]
        }
        b var4 = new b(p0);
        b.g = var4;
        return var4;
        throw p0;
    }

    public static boolean o(Context p0, Uri p1) {
        b var1 = b.i(p0);
        int var2 = var1.l();
        String var3 = p1.getScheme();
        boolean var4 = "http".equals(var3);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 22]
        }
        String var8 = p1.getHost();
        boolean var9 = "127.0.0.1".equals(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 10]
        }
        int var13 = p1.getPort();
        if (var2 != var13) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void t() {
        int var1 = this.l();
        b var2 = new b(this, var1);
        var2.w(5000, 0);
        int var4 = var2.m();
        b$b var5 = new b$b(var2, var4);
        this.b = var5;
        return;
        this.b = b$b.c;
        var2.x();
        b var10 = c.h();
        b var11 = var10.d("HTTP SERVER START FAILED");
        b var12 = var11.l(var5);
        StringBuilder var13 = new StringBuilder("port:");
        StringBuilder var14 = var13.append(var1);
        String var15 = var13.toString();
        b var16 = var12.g(var15);
        var16.h();
        IOException var18 = new IOException(var5);
        throw var18;
        throw var18;
    }

    private void u() {
        this.b = b$b.c;
        if (this.b.a == null || this.b.a == 0) {
            // jump to target [offset 8]
        }
        this.b.a.x();
        this.d.clear();
        return;
        throw this.d;
    }

    public boolean a(String p0) {
        String var1 = h1.u(p0);
        boolean var2 = this.e.add(var1);
        return var2;
    }

    public void b(List p0) {
        ArrayList var1 = new ArrayList();
        Iterator var2 = p0.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 20]
        }
        Object var7 = var2.next();
        String var8 = var7.H();
        String var9 = h1.q(var8);
        boolean var10 = var1.add(var9);
        boolean var11 = this.e.addAll(var1);
        return;
    }

    public boolean c(k p0) {
        String var1 = p0.toString();
        boolean var2 = this.e(var1);
        return var2;
    }

    public boolean d(j p0) {
        String var1 = p0.H();
        boolean var2 = this.e(var1);
        return var2;
    }

    public void f(b$a p0) {
        boolean var1 = this.d.contains(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 7]
        }
        boolean var5 = this.d.add(p0);
        return;
    }

    public void g(k p0) {
        this.h();
        p0.n0();
        boolean var3 = this.c.add(p0);
        StringBuilder var4 = new StringBuilder("Http server operator added : ");
        i var5 = p0.S();
        String var6 = var5.A();
        StringBuilder var7 = var4.append(var6);
        StringBuilder var8 = var4.append(":");
        int var9 = p0.y();
        StringBuilder var10 = var4.append(var9);
        StringBuilder var11 = var4.append(",port:");
        StringBuilder var12 = var4.append(this.b.b);
        String var13 = var4.toString();
        b.f.fine(var13);
        return;
        throw var13;
    }

    public void h() {
        if (this.b.a == null || this.b.a == 0) {
            // jump to target [offset 12]
        }
        boolean var4 = this.b.a.o();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 6]
        }
        return;
        if (this.b.a == null || this.b.a == 0) {
            // jump to target [offset 11]
        }
        this.b = b$b.c;
        this.b.a.x();
        this.t();
        this.t();
        return;
        throw this.b.a;
    }

    public int j() {
        if (this.b.a == null || this.b.a == 0) {
            // jump to target [offset 11]
        }
        boolean var4 = this.b.a.o();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 5]
        }
        return this.b.b;
        return -1;
    }

    public k k(i p0, int p1) {
        Iterator var1 = this.c.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 24]
        }
        Object var6 = var1.next();
        i var7 = var6.S();
        if (var7 != p0) {
            // jump to target [offset -16]
        }
        int var11 = var6.y();
        if (var11 != p1) {
            // jump to target [offset -22]
        }
        return var6;
        return 0;
        throw 0;
    }

    public int l() {
        if (this.b.b <= 0) {
            // jump to target [offset 3]
        }
        return this.b.b;
        if (this.b.b > 0) {
            // jump to target [offset 20]
        }
        int var8 = e.d(this.a);
        b$b var9 = new b$b(0, var8);
        this.b = var9;
        return var9.b;
        throw var9.b;
    }

    public boolean m() {
        int var1 = this.c.size();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        throw 0;
    }

    public boolean n(String p0) {
        Iterator var1 = this.e.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 16]
        }
        Object var6 = var1.next();
        boolean var7 = p0.startsWith(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset -16]
        }
        return 1;
        return 0;
    }

    public void p(boolean p0, o0 p1) {
        StringBuilder var1 = new StringBuilder("Keep Http Server : ");
        StringBuilder var2 = var1.append(p1);
        String var3 = var1.toString();
        b.f.fine(var3);
        k var5 = z.e(p1);
        if (p0 == null || p0 == 0) {
            // jump to target [offset 6]
        }
        this.g(var5);
        return;
        this.s(var5);
        return;
    }

    public void q(int p0) {
        StringBuilder var1 = new StringBuilder("runner count changed : ");
        StringBuilder var2 = var1.append(p0);
        String var3 = var1.toString();
        b.f.fine(var3);
        Iterator var5 = this.d.iterator();
        boolean var6 = var5.hasNext();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 12]
        }
        Object var10 = var5.next();
        var10.a(p0);
        return;
    }

    public void r(b$a p0) {
        boolean var1 = this.d.remove(p0);
        return;
    }

    public void s(k p0) {
        boolean var1 = this.c.remove(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 58]
        }
        p0.k0(0);
        StringBuilder var6 = new StringBuilder("Http server operator removed : ");
        i var7 = p0.S();
        String var8 = var7.A();
        StringBuilder var9 = var6.append(var8);
        StringBuilder var10 = var6.append(":");
        int var11 = p0.y();
        StringBuilder var12 = var6.append(var11);
        StringBuilder var13 = var6.append(",port:");
        StringBuilder var14 = var6.append(this.b.b);
        String var15 = var6.toString();
        b.f.fine(var15);
        boolean var17 = this.m();
        if (var17 != null && var17 != 0) {
            // jump to target [offset 5]
        }
        this.u();
        return;
        throw var17;
    }
}
