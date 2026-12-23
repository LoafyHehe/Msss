// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.service.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

import android.content.Context;
import android.net.Uri;
import ax.l6.i;
import ax.x6.o0;
import com.alphainventor.filemanager.file.j;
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
        CopyOnWriteArrayList var1 = new CopyOnWriteArrayList();
        this.c = var1;
        CopyOnWriteArraySet var2 = new CopyOnWriteArraySet();
        this.d = var2;
        CopyOnWriteArraySet var3 = new CopyOnWriteArraySet();
        this.e = var3;
        Context var4 = p0.getApplicationContext();
        this.a = var4;
        return;
    }

    private boolean e(String p0) {
        String var1 = h1.q(p0);
        boolean var2 = this.e.add(var1);
        return var2;
    }

    public static b i(Context p0) {
        if (b.g == null) {
            b var1 = new b(p0);
            b.g = var1;
        } else {
            return b.g;
        }
        throw var2;
    }

    public static boolean o(Context p0, Uri p1) {
        b var1 = b.i(p0);
        int var2 = var1.l();
        String var3 = p1.getScheme();
        boolean var4 = "http".equals(var3);
        if (var4) {
            String var5 = p1.getHost();
            boolean var6 = "127.0.0.1".equals(var5);
            if (var6) {
                int var7 = p1.getPort();
                if (var2 == var7) {
                    return true;
                }
            }
        }
        return false;
    }

    private void t() {
        int var1 = this.l();
        b var2 = new b(this, var1);
        var2.w(5000, false);
        int var3 = var2.m();
        b$b var4 = new b$b(var2, var3);
        this.b = var4;
        return;
        this.b = b$b.c;
        var2.x();
        b var7 = c.h();
        b var8 = var7.d("HTTP SERVER START FAILED");
        b var9 = var8.l(var6);
        StringBuilder var10 = new StringBuilder(var5);
        var10.append(var1);
        String var11 = var10.toString();
        b var12 = var9.g(var11);
        var12.h();
        IOException var13 = new IOException(var6);
        throw var13;
        throw var5;
    }

    private void u() {
        this.b = b$b.c;
        if (this.b.a != null) {
            this.b.a.x();
        } else {
            this.d.clear();
            return;
        }
        throw var1;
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
        if (var3) {
            Object var4 = var2.next();
            String var5 = var4.H();
            String var6 = h1.q(var5);
            boolean var7 = var1.add(var6);
            continue;
        }
        boolean var8 = this.e.addAll(var1);
        return;
    }

    public boolean c(ax.u6.k p0) {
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
        if (!var1) {
            boolean var2 = this.d.add(p0);
        }
        return;
    }

    public void g(com.alphainventor.filemanager.file.k p0) {
        this.h();
        p0.n0();
        boolean var1 = this.c.add(p0);
        StringBuilder var2 = new StringBuilder("Http server operator added : ");
        i var3 = p0.S();
        String var4 = var3.A();
        var2.append(var4);
        var2.append(":");
        int var5 = p0.y();
        var2.append(var5);
        var2.append(",port:");
        var2.append(this.b.b);
        String var6 = var2.toString();
        b.f.fine(var6);
        return;
        throw var7;
    }

    public void h() {
        if (this.b.a != null) {
            boolean var1 = this.b.a.o();
            if (var1) {
                return;
            } else {
                if (this.b.a != null) {
                    this.b = b$b.c;
                    this.b.a.x();
                }
                this.t();
                this.t();
                return;
            }
        }
        throw var2;
    }

    public int j() {
        if (this.b.a != null) {
            boolean var1 = this.b.a.o();
            if (var1) {
                return this.b.b;
            }
        }
        return -1;
    }

    public com.alphainventor.filemanager.file.k k(i p0, int p1) {
        Iterator var1 = this.c.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            i var4 = var3.S();
            if (var4 != p0) { continue; }
            int var5 = var3.y();
            if (var5 != p1) { continue; }
            return var3;
        } else {
            return null;
        }
        throw var6;
    }

    public int l() {
        if (this.b.b > 0) {
            return this.b.b;
        }
        if (this.b.b <= 0) {
            int var1 = e.d(this.a);
            b$b var2 = new b$b(null, var1);
            this.b = var2;
        } else {
            return this.b.b;
        }
        throw var3;
    }

    public boolean m() {
        int var1 = this.c.size();
        if (var1 != 0) {
        } else {
        }
        return false;
        throw var2;
    }

    public boolean n(String p0) {
        Iterator var1 = this.e.iterator();
        boolean var2 = var1.hasNext();
        if (var2) {
            Object var3 = var1.next();
            boolean var4 = p0.startsWith(var3);
            if (!var4) { continue; }
            return true;
        }
        return false;
    }

    public void p(boolean p0, o0 p1) {
        StringBuilder var1 = new StringBuilder("Keep Http Server : ");
        var1.append(p1);
        String var2 = var1.toString();
        b.f.fine(var2);
        com.alphainventor.filemanager.file.k var3 = z.e(p1);
        if (p0) {
            this.g(var3);
            return;
        }
        this.s(var3);
        return;
    }

    public void q(int p0) {
        StringBuilder var1 = new StringBuilder("runner count changed : ");
        var1.append(p0);
        String var2 = var1.toString();
        b.f.fine(var2);
        Iterator var3 = this.d.iterator();
        boolean var4 = var3.hasNext();
        if (var4) {
            Object var5 = var3.next();
            var5.a(p0);
            continue;
        }
        return;
    }

    public void r(b$a p0) {
        boolean var1 = this.d.remove(p0);
        return;
    }

    public void s(com.alphainventor.filemanager.file.k p0) {
        boolean var1 = this.c.remove(p0);
        if (var1) {
            p0.k0(false);
            StringBuilder var2 = new StringBuilder("Http server operator removed : ");
            i var3 = p0.S();
            String var4 = var3.A();
            var2.append(var4);
            var2.append(":");
            int var5 = p0.y();
            var2.append(var5);
            var2.append(",port:");
            var2.append(this.b.b);
            String var6 = var2.toString();
            b.f.fine(var6);
        } else {
            boolean var8 = this.m();
            if (!var8) {
                this.u();
            }
            return;
        }
        throw var7;
    }
}
