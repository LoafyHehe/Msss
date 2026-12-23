// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.x (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import ax.km.a;
import ax.q7.o;
import ax.x6.g1;
import ax.x6.s1;
import java.util.logging.Logger;

public class x extends l0 {

    private static final Logger x;
    static x$c y;
    private String w;

    static {
        Logger var1 = Logger.getLogger("FileManager.NextCloudFileHelper");
        x.x = var1;
        return;
    }

    public x() {
        super();
        return;
    }

    private static int C0(int p0) {
        if (p0 != 3) {
            if (p0 == 4) {
            } else {
                if (p0 == 2) {
                    return 2;
                }
                if (p0 <= 1) {
                    return 0;
                }
                StringBuilder var1 = new StringBuilder("invalid pref version:");
                var1.append(p0);
                String var2 = var1.toString();
                b.g(var2);
                return 0;
            }
        }
        return 3;
    }

    public static Logger Y0() {
        return x.x;
    }

    public static String Z0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = x.j1(p0, p1, p2);
        return var1;
    }

    public static int a1(int p0) {
        int var1 = x.C0(p0);
        return var1;
    }

    public static String b1(SharedPreferences p0, g1 p1, int p2) {
        String var1 = x.r1(p0, p1, p2);
        return var1;
    }

    public static String c1(a p0, String p1) {
        String var1 = x.m1(p0, p1);
        return var1;
    }

    public static String d1(String p0, String p1) {
        String var1 = x.s1(p0, p1);
        return var1;
    }

    public static void e1(x p0, String p1) {
        p0.t1(p1);
        return;
    }

    public static a1$d f1(Context p0, String p1, boolean p2) {
        l0.O0(p0);
        a var1 = b.a(p2, 15000L, r1);
        String var2 = x.n1(var1, p1);
        i var3 = n.d(var2);
        l var4 = var3.h();
        o var5 = var4.u("installed");
        o var6 = var4.u("version");
        o var7 = var4.u("versionstring");
        if (var5 != null) {
            if (var6 != null) {
            } else {
            }
            if (var7 != null) {
            }
            if ((0 & 1) != 0) {
                return a1$d.q;
            }
        }
        return a1$d.Y;
        throw var8;
        j var10 = d.b("test", var9);
        if ((var10 instanceof q)) {
            return a1$d.X;
        }
        if ((var9 instanceof a)) {
            int var11 = var9.b();
            if (var11 == 403) {
                return a1$d.Z;
            }
            return a1$d.Y;
        }
        return a1$d.Y;
    }

    public static String g1(String p0) {
        if (p0 == null) {
            return null;
        }
        int var1 = p0.indexOf("/remote.php");
        if (var1 < 0) {
            return null;
        }
        String var2 = p0.substring(0, var1);
        return var2;
    }

    private static String h1(SharedPreferences p0, g1 p1, int p2, String p3) {
        StringBuilder var1 = new StringBuilder();
        var1.append(p3);
        var1.append(p2);
        String var2 = var1.toString();
        String var3 = p0.getString(var2, null);
        int var4 = i.d("version_", p2, p0, 0);
        if (var4 < 4) {
            return var3;
        }
        int var5 = x.C0(var4);
        a var6 = a.a();
        String var7 = var6.b(i.b1);
        String var8 = p1.a(var5, var7, var3);
        return var8;
    }

    private static String i1(String p0) {
        String var1 = l.l(p0, "/index.php/login/flow");
        return var1;
    }

    private static String j1(SharedPreferences p0, g1 p1, int p2) {
        String var1 = x.h1(p0, p1, p2, "login_name_");
        return var1;
    }

    public static x$c k1(Context p0) {
        if (x.y == null) {
            Context var1 = p0.getApplicationContext();
            x$c var2 = new x$c(var1);
            x.y = var2;
        }
        return var2;
    }

    public static s1 l1(a p0, String p1) {
        String var1 = x.m1(p0, p1);
        n var2 = new n();
        i var3 = var2.a(var1);
        l var4 = var3.h();
        i var5 = var4.s("ocs");
        l var6 = var5.h();
        i var7 = var6.s("data");
        l var8 = var7.h();
        i var9 = var8.s("quota");
        l var10 = var9.h();
        i var11 = var10.s("total");
        o var12 = var11.i();
        long var13 = var12.s();
        i var14 = var10.s("used");
        o var15 = var14.i();
        long var16 = var15.s();
        s1 var17 = new s1(var13, r1, var16, "used");
        return var17;
        var18.printStackTrace();
        j var19 = d.b("nextcloud getStorageSpace", var18);
        throw var19;
    }

    private static String m1(a p0, String p1) {
        HashMap var1 = new HashMap();
        Object var2 = var1.put("OCS-APIRequest", "true");
        String var3 = x.q1(p1);
        InputStream var4 = p0.h(var3, var1);
        byte[] var5 = j0.h(var4, 2048);
        String var6 = new String(var5);
        return var6;
    }

    private static String n1(a p0, String p1) {
        HashMap var1 = new HashMap();
        Object var2 = var1.put("OCS-APIRequest", "true");
        String var3 = x.o1(p1);
        InputStream var4 = p0.h(var3, var1);
        byte[] var5 = j0.h(var4, 2048);
        String var6 = new String(var5);
        return var6;
    }

    private static String o1(String p0) {
        String var1 = l.l(p0, "/status.php");
        return var1;
    }

    public static String p1(String p0, int p1, String p2) {
        if (p0 == null) {
            return null;
        }
        StringBuilder var1 = new StringBuilder(p0);
        var1.append("/apps/files/api/v1/thumbnail/");
        var1.append(p1);
        var1.append("/");
        var1.append(p1);
        String var2 = Uri.encode(p2, "/");
        var1.append(var2);
        String var3 = var1.toString();
        return var3;
    }

    private static String q1(String p0) {
        String var1 = l.l(p0, "/ocs/v1.php/cloud/user?format=json");
        return var1;
    }

    private static String r1(SharedPreferences p0, g1 p1, int p2) {
        String var1 = x.h1(p0, p1, p2, "user_name_");
        return var1;
    }

    private static String s1(String p0, String p1) {
        String var1 = d.s(p0, "/remote.php/dav/files/", p1);
        return var1;
    }

    private void t1(String p0) {
        this.w = p0;
        return;
    }

    public static void u1(Activity p0, String p1, b$d p2) {
        String var1 = x.i1(p1);
        l0.O0(p0);
        a var2 = a.F(p0, var1, "nc://login/server", p2);
        var2.show();
        return;
        b var4 = c.h();
        b var5 = var4.d("WEBVIEW CREATE");
        b var6 = var5.l(var3);
        var6.h();
        Toast var7 = Toast.makeText(p0, 2131951934, 1);
        var7.show();
        Toast var8 = Toast.makeText(var7, 2131951934, 1);
        var8.show();
        return;
    }

    public String F0() {
        return this.w;
    }

    public o v0(Activity p0, Fragment p1, l0 p2, int p3, c$a p4) {
        Context var1 = this.p();
        int var2 = this.t();
        x$b var3 = new x$b(var1, p0, p1, this, var2, p4);
        return var3;
    }

    public void v1(Activity p0, Fragment p1, String p2, int p3, c$a p4) {
        CookieSyncManager var1 = CookieSyncManager.createInstance(p0);
        x$a var2 = new x$a(this, p0, p2, p3, p1, p4);
        v.Y(var2);
        return;
    }
}
