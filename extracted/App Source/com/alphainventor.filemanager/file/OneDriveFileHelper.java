// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.OneDriveFileHelper (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import androidx.fragment.app.Fragment;
import ax.c7.h;
import ax.c7.i;
import ax.ok.d;
import ax.pk.a1;
import ax.pk.d1;
import ax.pk.t0;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.g1;
import ax.x6.k0;
import ax.x6.s1;
import ax.x6.y0;
import com.microsoft.graph.extensions.Drive;
import com.microsoft.graph.extensions.DriveItem;
import com.microsoft.graph.extensions.ItemReference;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;

public class OneDriveFileHelper extends i {

    private static final Logger l;
    static OneDriveFileHelper$j m;
    static int n;
    static int o;
    private final AtomicReference h;
    private final Map i;
    private final Map j;
    private Drive k;

    static {
        Logger var1 = Logger.getLogger("FileManager.OneDriveFileHelper");
        OneDriveFileHelper.l = var1;
        OneDriveFileHelper.n = 1048576;
        OneDriveFileHelper.o = 5242880;
        return;
    }

    public OneDriveFileHelper() {
        super();
        AtomicReference var1 = new AtomicReference();
        this.h = var1;
        HashMap var2 = new HashMap();
        this.i = var2;
        HashMap var3 = new HashMap();
        this.j = var3;
        this.x0("/", "/drive/root");
        return;
    }

    private static d1 A0(Context p0) {
        g var1 = g.c(p0);
        String var2 = var1.a(i.X0);
        OneDriveFileHelper$g var3 = new OneDriveFileHelper$g(p0, var2);
        g var4 = ax.x6.x0.f(p0, var3);
        a0$a var5 = new a0$a();
        a0$a var6 = var5.d(var4);
        d1 var7 = var6.b();
        return var7;
    }

    private d1 D0() {
        Object var1 = this.h.get();
        if (var1 != null) {
            return var1;
        }
        h var2 = new h("OneDrive client is null");
        throw var2;
    }

    private String E0(String p0, boolean p1) {
        String var1 = this.S0(p0);
        if (var1 == null) {
        } else {
            String var2 = this.L0(var1);
        }
        if (var2 == null) {
            boolean var3 = this.V0(p0);
            if (var3) {
                if (p1) {
                    return "/drive/root";
                }
            }
            String var4 = this.h1(p0);
            return var4;
        }
        return var2;
    }

    private static String F0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = d.q("email_", p2, p0, null);
        int var2 = i.d("version_", p2, p0, 0);
        if (var2 < 4) {
            return var1;
        }
        int var3 = OneDriveFileHelper.G0(var2);
        a var4 = a.a();
        String var5 = var4.b(i.X0);
        String var6 = p1.a(var3, var5, var1);
        return var6;
    }

    private static int G0(int p0) {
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

    private String H0(String p0) {
        Object var1 = this.i.get(p0);
        return var1;
        throw var2;
    }

    private ItemReference I0(String p0) {
        ItemReference var1 = new ItemReference();
        String var2 = this.E0(p0, false);
        boolean var3 = "/drive/root".equals(var2);
        if (var3) {
            String var4 = this.O0();
            var1.c = var4;
            StringBuilder var5 = new StringBuilder("/drives/");
            String var6 = d.e(var5, var1.c, "/root:");
            StringBuilder var7 = new StringBuilder(var6);
            boolean var8 = "/".equals(p0);
            if (var8) {
            }
            var7.append("");
            String var9 = var7.toString();
            var1.g = var9;
            return var1;
        }
        String var10 = this.B0(var2);
        var1.c = var10;
        String var11 = this.U0(p0);
        String var12 = d.s(var2, ":", var11);
        var1.g = var12;
        return var1;
    }

    private t0 J0(y0 p0, boolean p1, boolean p2) {
        DriveItem var1 = p0.W();
        if (var1 == null) {
            if (!p1) {
                String var2 = p0.v();
                t0 var3 = this.K0(var2, true);
                return var3;
            } else {
                t var5 = new t("item not exist");
                throw var5;
                if (var1.D != null) {
                    if (p2) {
                        d1 var6 = this.D0();
                        a1 var7 = var6.e(var1.D.m.c);
                        t0 var8 = var7.l(var1.D.h);
                        return var8;
                    }
                }
                d1 var9 = this.D0();
                a1 var10 = var9.e(var1.m.c);
                t0 var11 = var10.l(var1.c);
                return var11;
            }
        }
        b var12 = ax.jm.c.h();
        b var13 = var12.f();
        b var14 = var13.b("Item request builder");
        b var15 = var14.l(var4);
        var15.h();
        j var16 = new j("no onedrive item", var4);
        throw var16;
    }

    private t0 K0(String p0, boolean p1) {
        String var1 = this.E0(p0, p1);
        boolean var2 = "/drive/root".equals(var1);
        if (var2) {
            t0 var3 = this.R0();
        } else {
            String var4 = this.B0(var1);
            String var5 = this.C0(var1);
            d1 var6 = this.D0();
            a1 var7 = var6.e(var4);
            t0 var8 = var7.l(var5);
            String var9 = this.U0(p0);
        }
        boolean var10 = var9.isEmpty();
        if (!var10) {
            boolean var11 = "/".equals(var9);
            if (!var11) {
                boolean var12 = h1.C(var9);
                if (var12) {
                    String var13 = var9.substring(1);
                }
                String var14 = Uri.encode(var13);
                t0 var15 = var8.g(var14);
                return var15;
            }
        }
        return var8;
    }

    private String L0(String p0) {
        Object var1 = this.j.get(p0);
        return var1;
        throw var2;
    }

    public static OneDriveFileHelper$j M0(Context p0) {
        if (OneDriveFileHelper.m == null) {
            Context var1 = p0.getApplicationContext();
            OneDriveFileHelper$j var2 = new OneDriveFileHelper$j(var1);
            OneDriveFileHelper.m = var2;
        }
        return var2;
    }

    private a1 Q0() {
        d1 var1 = this.D0();
        String var2 = this.O0();
        a1 var3 = var1.e(var2);
        return var3;
    }

    private t0 R0() {
        a1 var1 = this.Q0();
        t0 var2 = var1.getRoot();
        return var2;
    }

    private String S0(String p0) {
        boolean var1 = h1.C(p0);
        b.c(var1);
        String[] var2 = p0.split("/");
        if (var2.length < 2) {
            return null;
        }
        return var2[1];
    }

    private String U0(String p0) {
        boolean var1 = h1.C(p0);
        b.c(var1);
        int var2 = p0.indexOf("/", 1);
        if (var2 < 0) {
            return "";
        }
        String var3 = p0.substring(var2);
        return var3;
    }

    private boolean V0(String p0) {
        String[] var1 = p0.split("/");
        if (var1.length == 2) {
            return true;
        }
        return false;
    }

    private boolean W0(DriveItem p0) {
        if (p0.m == null) {
            boolean var1 = p0.l.equals("root");
            if (!var1) {
                if (p0.E == null) {
                    StringBuilder var2 = new StringBuilder("no parent not root? : ");
                    var2.append(p0.l);
                    String var3 = var2.toString();
                    b.e(var3);
                }
            }
            return true;
        }
        if (p0.m.g == null) {
            String var4 = this.O0();
            boolean var5 = var4.equals(p0.m.c);
            return var5;
        }
        boolean var6 = p0.m.g.startsWith("/drive/root:");
        if (var6) {
            return true;
        }
        boolean var7 = p0.m.g.startsWith("/drives/");
        if (var7) {
            boolean var8 = p0.m.g.contains("/root:");
            if (var8) {
                return true;
            }
        }
        return false;
    }

    private List X0(y0 p0) {
        ArrayList var1 = new ArrayList();
        boolean var2 = h1.F(p0);
        t0 var3 = this.J0(p0, true, true);
        n0 var4 = var3.b();
        m0 var5 = var4.a();
        m0 var6 = var5.f("thumbnails");
        IDriveItemCollectionPage var7 = var6.get();
        if (var7 != null) {
        } else {
        }
        b.c(false);
        List var8 = var7.b();
        Iterator var9 = var8.iterator();
        boolean var10 = var9.hasNext();
        if (var10) {
            Object var11 = var9.next();
            String var12 = p0.v();
            String var13 = h1.R(var12, var11.l);
            y0 var14 = new y0(this, var11, var13);
            boolean var15 = var1.add(var14);
            if (!var2) { continue; }
            String var16 = this.y0(var11);
            continue;
        } else {
            p var20 = var7.a();
            if (var20 != null) {
                p var21 = var7.a();
                m0 var22 = var21.a();
                IDriveItemCollectionPage var23 = var22.get();
            } else {
            }
            if (0 != 0) { continue; }
            return var1;
            int var24 = var1.size();
            var1.clear();
            b var25 = ax.jm.c.h();
            b var26 = var25.f();
            b var27 = var26.b("!! OneDrive listChildren OOM");
            b var28 = var27.l(var17);
            StringBuilder var29 = new StringBuilder("children:");
            var29.append(var24);
            String var30 = var29.toString();
            b var31 = var28.g(var30);
            var31.h();
            g.m(var17);
            return null;
            b var32 = ax.jm.c.h();
            b var33 = var32.f();
            b var34 = var33.d("!! OneDrive listChildren NullPointError");
            b var35 = var34.l(var18);
            StringBuilder var36 = new StringBuilder("path:");
            String var37 = var17.v();
            var36.append(var37);
            String var38 = var36.toString();
            b var39 = var35.g(var38);
            var39.h();
            g.m(var18);
            return null;
        }
        j var40 = this.z0("listchildren", var19);
        throw var40;
    }

    private void Y0(String p0) {
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("OneDrivePrefs", 0);
        g1 var3 = new g1(i.X0);
        int var4 = this.t();
        int var5 = i.d("version_", var4, var2, 0);
        String var6 = d.q("refresh_token_", var4, var2, null);
        if (var5 == 0) {
        } else {
            int var7 = OneDriveFileHelper.G0(var5);
            a var8 = a.a();
            String var9 = var8.b(i.X0);
            String var10 = var3.a(var7, var9, var6);
        }
        if (var5 < 4) {
            if (var5 != 0) {
                if (var6 != null) {
                    boolean var11 = v.j(var6, var10);
                    if (var11) { break; }
                }
            }
            SharedPreferences$Editor var12 = var2.edit();
            OneDriveFileHelper.a1(var12, var3, var4, var10, p0);
            var12.apply();
        }
        Context var13 = this.p();
        SharedPreferences var14 = var13.getSharedPreferences("com.microsoft.live", 0);
        SharedPreferences$Editor var15 = var14.edit();
        SharedPreferences$Editor var16 = var15.putString("refresh_token", var10);
        boolean var17 = var16.commit();
        return;
    }

    private static void Z0(Context p0, Activity p1, String p2, ax.nk.c p3) {
        Context var1 = p0.getApplicationContext();
        d1 var2 = OneDriveFileHelper.A0(var1);
        a var3 = var2.c();
        OneDriveFileHelper$h var4 = new OneDriveFileHelper$h(p3, var2, var1, p1, p2);
        var3.j(var4);
        return;
        throw var5;
    }

    private static void a1(SharedPreferences$Editor p0, g1 p1, int p2, String p3, String p4) {
        a var1 = a.a();
        String var2 = var1.b(i.X0);
        StringBuilder var3 = new StringBuilder("version_");
        var3.append(p2);
        String var4 = var3.toString();
        SharedPreferences$Editor var5 = p0.putInt(var4, 4);
        String var6 = d.c(p2, "refresh_token_");
        String var7 = p1.e(var2, p3);
        SharedPreferences$Editor var8 = var5.putString(var6, var7);
        String var9 = d.c(p2, "email_");
        String var10 = p1.e(var2, p4);
        SharedPreferences$Editor var11 = var8.putString(var9, var10);
        return;
    }

    private String b1(String p0, String p1) {
        d1 var1 = this.D0();
        a1 var2 = var1.e(p0);
        t0 var3 = var2.l(p1);
        s0 var4 = var3.a();
        DriveItem var5 = var4.get();
        return var5.m.g;
    }

    private void c1(d1 p0, g1 p1, ax.y6.x0 p2) {
        d2 var1 = p0.d();
        c2 var2 = var1.a();
        OneDriveFileHelper$a var3 = new OneDriveFileHelper$a(this, p1, p2);
        var2.b(var3);
        return;
    }

    private void d1(String p0) {
        if (p0 == null) {
            return;
        }
        Object var1 = this.j.remove(p0);
        if (var1 != null) {
            Object var2 = this.i.remove(var1);
        } else {
            return;
        }
        throw var3;
    }

    private static void e1(Context p0) {
        SharedPreferences var1 = p0.getSharedPreferences("com.microsoft.live", 0);
        SharedPreferences$Editor var2 = var1.edit();
        SharedPreferences$Editor var3 = var2.remove("refresh_token");
        SharedPreferences$Editor var4 = var2.remove("cookies");
        boolean var5 = var2.commit();
        Context var6 = p0.getApplicationContext();
        CookieSyncManager var7 = CookieSyncManager.createInstance(var6);
        CookieManager var8 = CookieManager.getInstance();
        var8.removeAllCookies(null);
        var7.sync();
        return;
    }

    private void f1(d1 p0, String p1) {
        a var1 = p0.c();
        String var2 = var1.f();
        int var3 = this.t();
        g1 var4 = new g1(i.X0);
        Context var5 = this.p();
        SharedPreferences var6 = var5.getSharedPreferences("OneDrivePrefs", 0);
        SharedPreferences$Editor var7 = var6.edit();
        OneDriveFileHelper.a1(var7, var4, var3, var2, p1);
        var7.apply();
        return;
    }

    private void g1(y0 p0, long p1) {
        DriveItem var1 = new DriveItem();
        FileSystemInfo var2 = new FileSystemInfo();
        Calendar var3 = Calendar.getInstance();
        var3.setTimeInMillis(p1, r9);
        var2.e = var3;
        var1.w = var2;
        t0 var4 = this.J0(p0, false, true);
        s0 var5 = var4.a();
        DriveItem var6 = var5.j(var1);
        return;
        String var8 = var7.getMessage();
        if (var8 != null) {
            String var9 = var7.getMessage();
            boolean var10 = var9.contains("409 :");
            if (var10) {
                if ((0 + 1) < 3) {
                    Thread.sleep((var10 * 500L), "409 :");
                    continue;
                }
            }
        }
        j var11 = this.z0("setLastModified", var7);
        throw var11;
    }

    private String h1(String p0) {
        String var1 = this.S0(p0);
        if (var1 == null) {
            b.f();
            return "/drive/root";
        }
        t0 var2 = this.R0();
        String var3 = Uri.encode(var1);
        t0 var4 = var2.g(var3);
        s0 var5 = var4.a();
        DriveItem var6 = var5.get();
        String var7 = this.y0(var6);
        return var7;
    }

    private void i1(t0 p0, k0 p1, long p2, Long p3, boolean p4, ax.q7.c p5, i p6) {
        AtomicReference var1 = new AtomicReference();
        OneDriveFileHelper$MyDriveItemUploadableProperties var2 = new OneDriveFileHelper$MyDriveItemUploadableProperties();
        if (p4) {
            var2.h = "replace";
        } else {
            var2.h = "fail";
        }
        if (p3 != null) {
            FileSystemInfo var3 = new FileSystemInfo();
            Calendar var4 = Calendar.getInstance();
            long var5 = p3.longValue();
            var4.setTimeInMillis(var5, r6);
            var3.e = var4;
            var2.d = var3;
        }
        r0 var6 = p0.k(var2);
        q0 var7 = var6.a();
        UploadSession var8 = var7.e();
        d1 var9 = this.D0();
        y var10 = new y(var8, var9, p1, p2, r7, DriveItem.class);
        ArrayList var11 = new ArrayList();
        OneDriveFileHelper$f var12 = new OneDriveFileHelper$f(this, p6, var1);
        var10.a(var11, p5, var12, var12);
        if (p5 != null) {
            boolean var13 = p5.isCancelled();
            if (!var13) {
            } else {
                a var14 = new a();
                throw var14;
            }
        }
        Object var16 = var1.get();
        if (var16 == null) {
            return;
        }
        Object var17 = var1.get();
        j var18 = this.z0("onedrive uploadFile 2", var17);
        throw var18;
        var15.printStackTrace();
        j var19 = d.b("onedrive chunked upload", var15);
        throw var19;
        j var21 = this.z0("uploadChunk", var20);
        throw var21;
    }

    private void j1(ax.pk.x0 p0, k0 p1, long p2, boolean p3, ax.q7.c p4, i p5) {
        f var1 = new f();
        AtomicReference var2 = new AtomicReference();
        AtomicBoolean var3 = new AtomicBoolean(false);
        if (p3) {
            d var4 = new d("@microsoft.graph.conflictBehavior", "replace");
            List var5 = Collections.singletonList(var4);
        } else {
            d var6 = new d("@microsoft.graph.conflictBehavior", "fail");
            List var7 = Collections.singletonList(var6);
            continue;
        }
        InputStream var8 = p1.b();
        OneDriveFileHelper$d var9 = new OneDriveFileHelper$d(this, p5, var1, var3, var2);
        String var10 = p0.d();
        f var11 = p0.h();
        OneDriveFileHelper$e var12 = new OneDriveFileHelper$e(this, var10, var11, var5, DriveItem.class);
        var12.s(k.n0);
        f var13 = var12.l();
        n var14 = var13.b();
        Class var15 = var12.p();
        OneDriveFileHelper$i var16 = new OneDriveFileHelper$i(var8, p2, var3, p4);
        var14.a(var12, var9, var15, var16);
        var1.b();
        if (p4 != null) {
            boolean var17 = p4.isCancelled();
            if (!var17) {
            } else {
                a var18 = new a();
                throw var18;
            }
        }
        boolean var20 = var3.get();
        if (!var20) {
            if (0 < 3) {
                boolean var21 = p1.a();
                if (var21) {
                    Object var22 = var2.get();
                    if (!(var22 instanceof j)) {
                        Thread.sleep(var12, var15);
                        d var23 = new d("@microsoft.graph.conflictBehavior", "replace");
                        List var24 = Collections.singletonList(var23);
                    } else {
                        Object var25 = var2.get();
                        if (var25 != null) {
                            Object var26 = var2.get();
                            j var27 = this.z0("onedrive uploadFile", var26);
                            throw var27;
                            continue;
                        }
                        j var29 = new j("onedrive uploadFile");
                        throw var29;
                        boolean var30 = var3.get();
                        if (!var30) { continue; }
                        if (var8 != null) {
                            var8.close();
                            b var32 = ax.jm.c.h();
                            b var33 = var32.f();
                            b var34 = var33.b("Onedrive close");
                            b var35 = var34.l(var31);
                            var35.h();
                        }
                        return;
                    }
                }
            }
        }
        if (var8 != null) {
            var8.close();
            b var37 = ax.jm.c.h();
            b var38 = var37.f();
            b var39 = var38.b("Onedrive close");
            b var40 = var39.l(var36);
            var40.h();
        }
        continue;
        continue;
        continue;
        if (var8 != null) {
            var8.close();
            b var45 = ax.jm.c.h();
            b var46 = var45.f();
            b var47 = var46.b("Onedrive close");
            b var48 = var47.l(var44);
            var48.h();
        }
        throw var19;
    }

    private void k1(String p0, long p1, i p2) {
        URL var1 = new URL(p0);
        URLConnection var2 = var1.openConnection();
        InputStream var3 = var2.getInputStream();
        String var4 = j0.i(var3, 256);
        i var5 = n.d(var4);
        l var6 = var5.h();
        o var7 = var6.u("percentageComplete");
        if (var7 == null) {
            var2.disconnect();
        } else {
            int var12 = var7.q();
            if (p2 != null) {
                p2.a((("percentageComplete" * p1) / 100L), r3, p1, r9);
            } else {
                if (var12 >= 100) {
                    var2.disconnect();
                } else {
                    if (var12 < 50) {
                        Thread.sleep(250L, 50);
                    }
                    var2.disconnect();
                    continue;
                    var2.disconnect();
                    throw var13;
                    var8.printStackTrace();
                    Thread.sleep(1250L, var7);
                    if (p2 != null) {
                        p2.a(p1, r9, p1, r9);
                    }
                }
            }
        }
        return;
    }

    private void l1(j p0, k0 p1, String p2, long p3, Long p4, boolean p5, boolean p6, ax.q7.c p7, i p8) {
        String var1 = p0.K();
        y0 var2 = this.n0(var1, false);
        boolean var3 = var2.h();
        if (var3) {
            t0 var4 = this.J0(p0, false, true);
            if (r5 == 0) {
                InputStream var5 = p1.b();
                Context var6 = this.p();
                File var7 = a.m(var6, p0);
                StringBuilder var8 = new StringBuilder();
                String var9 = p0.s();
                var8.append(var9);
                long var10 = System.currentTimeMillis();
                var8.append(var10, r12);
                var8.append(".tmp");
                String var11 = var8.toString();
                File var12 = new File(var7, var11);
                j0.f(var5, var12, -1L, r4, p7);
                k var13 = z.f(var12);
                String var14 = var12.getAbsolutePath();
                j var15 = var13.A(var14);
                long var16 = var15.i();
                k0 var17 = var13.x(var15);
                if (var13 == null) {
                    ax.pk.x0 var18 = var4.getContent();
                    this.j1(var18, var17, var16, var5, p6, p7, p8);
                    if (p4 == null) { break; }
                    long var19 = p4.longValue();
                    this.g1(p0, var19, var17);
                } else {
                    this.i1(var4, var17, var16, var5, p4, p6, p7, p8);
                    j0.a(null);
                    boolean var21 = var12.exists();
                    if (!var21) { break; }
                    boolean var22 = var12.delete();
                    return;
                    continue;
                }
                j0.a(null);
                if (var12 != null) {
                    boolean var29 = var12.exists();
                    if (var29) {
                        boolean var30 = var12.delete();
                    }
                }
                throw var20;
            }
            if (-1L < 0) {
                ax.pk.x0 var31 = var4.getContent();
                this.j1(var31, p1, p3, r5, p6, p7, p8);
                if (p4 != null) {
                    long var32 = p4.longValue();
                    this.g1(p0, var32, p1);
                }
                return;
            }
            this.i1(var4, p1, p3, r5, p4, p6, p7, p8);
            return;
        }
        j var33 = new j("parentPath doesn't exist");
        throw var33;
        throw var23;
        j var34 = this.z0("writeFileInternal", var24);
        throw var34;
        j var35 = d.b("onedrive upload", var25);
        throw var35;
    }

    private y0 n0(String p0, boolean p1) {
        t0 var1 = this.K0(p0, false);
        s0 var2 = var1.a();
        if (p1) {
            z var3 = var2.f("thumbnails");
        } else {
            DriveItem var5 = var2.get();
            y0 var6 = new y0(this, var5, p0);
            return var6;
        }
        boolean var7 = var4.a(e.s0);
        if (!var7) {
            String var8 = var4.getMessage();
            if (var8 != null) {
                String var9 = var4.getMessage();
                boolean var10 = var9.contains("404 :");
                if (var10) {
                } else {
                    String var11 = var4.getMessage();
                    if (var11 != null) {
                        String var12 = var4.getMessage();
                        boolean var13 = var12.contains("400 :");
                        if (var13) {
                            boolean var14 = p0.endsWith(".");
                            if (var14) {
                                o var15 = new o("onedrive getfileinfo", var4);
                                throw var15;
                            }
                        }
                    }
                    var4.printStackTrace();
                    j var16 = this.z0("onedrive getfileinfo", var4);
                    throw var16;
                }
            }
        }
        y0 var17 = new y0(this, p0);
        return var17;
    }

    public static String o0(SharedPreferences p0, g1 p1, int p2) {
        String var1 = OneDriveFileHelper.F0(p0, p1, p2);
        return var1;
    }

    public static AtomicReference p0(OneDriveFileHelper p0) {
        return p0.h;
    }

    public static void q0(OneDriveFileHelper p0, d1 p1, String p2) {
        p0.f1(p1, p2);
        return;
    }

    public static Drive r0(OneDriveFileHelper p0, Drive p1) {
        p0.k = p1;
        return p1;
    }

    public static void s0(OneDriveFileHelper p0, d1 p1, g1 p2, ax.y6.x0 p3) {
        p0.c1(p1, p2, p3);
        return;
    }

    public static void t0(Context p0) {
        OneDriveFileHelper.e1(p0);
        return;
    }

    public static d1 u0(Context p0) {
        d1 var1 = OneDriveFileHelper.A0(p0);
        return var1;
    }

    public static void v0(Context p0, Activity p1, String p2, ax.nk.c p3) {
        OneDriveFileHelper.Z0(p0, p1, p2, p3);
        return;
    }

    public static void w0(SharedPreferences$Editor p0, g1 p1, int p2, String p3, String p4) {
        OneDriveFileHelper.a1(p0, p1, p2, p3, p4);
        return;
    }

    private void x0(String p0, String p1) {
        Object var1 = this.j.put(p0, p1);
        Object var2 = this.i.put(p1, p0);
        return;
        throw var3;
    }

    private String y0(DriveItem p0) {
        if (p0.D != null) {
            StringBuilder var1 = new StringBuilder("/drives/");
            var1.append(p0.D.m.c);
            var1.append("/items/");
            var1.append(p0.D.h);
            String var2 = var1.toString();
        } else {
        }
        this.x0(p0.l, "/drive/root");
        return "/drive/root";
    }

    private j z0(String p0, d p1) {
        boolean var1 = p1.a(e.s0);
        if (var1) {
            t var2 = new t(p1);
            return var2;
        }
        boolean var3 = p1.a(e.q);
        if (var3) {
            e var4 = new e(p0, p1);
            return var4;
        }
        boolean var5 = p1.a(e.x0);
        if (var5) {
            s var6 = new s(p0, p1);
            return var6;
        }
        boolean var7 = p1.a(e.u0);
        if (var7) {
            f var8 = new f(false, p1);
            return var8;
        }
        String var9 = p1.getMessage();
        if (var9 != null) {
            String var10 = p1.getMessage();
            boolean var11 = var10.contains("404 :");
            if (var11) {
                t var12 = new t(p1);
                return var12;
            }
        }
        String var13 = p1.getMessage();
        if (var13 != null) {
            String var14 = p1.getMessage();
            boolean var15 = var14.contains("507 :");
            if (var15) {
                s var16 = new s(p0, p1);
                return var16;
            }
        }
        String var17 = p1.getMessage();
        if (var17 != null) {
            String var18 = p1.getMessage();
            boolean var19 = var18.contains("409 :");
            if (var19) {
                f var20 = new f(false, p1);
                return var20;
            }
        }
        String var21 = p1.getMessage();
        if (var21 != null) {
            String var22 = p1.getMessage();
            boolean var23 = var22.contains("403 : Forbidden");
            if (var23) {
                e var24 = new e(p0, p1);
                return var24;
            }
        }
        String var25 = p1.getMessage();
        if (var25 != null) {
            String var26 = p1.getMessage();
            boolean var27 = var26.contains("400 : Bad Request");
            if (var27) {
                String var28 = l.l(p0, ": 400 : Bad Request");
                j var29 = new j(var28, p1);
                return var29;
            }
        }
        j var30 = d.b(p0, p1);
        return var30;
    }

    public j A(String p0) {
        y0 var1 = this.n0(p0, true);
        return var1;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (p2 != null) {
            boolean var1 = p2.startsWith("url=");
            if (!var1) {
            } else {
                String var2 = p2.substring(4);
            }
        }
        j var5 = this.A(p1);
        String var6 = var5.X();
        if (var6 == null) {
            return null;
        }
        String var7 = var5.X();
        URL var8 = new URL(var7);
        InputStream var9 = var8.openStream();
        return var9;
        var3.printStackTrace();
        return null;
    }

    public String B0(String p0) {
        boolean var1 = p0.startsWith("/drives/");
        b.c(var1);
        String var2 = p0.substring(8);
        int var3 = var2.indexOf("/");
        String var4 = var2.substring(0, var3);
        return var4;
    }

    public boolean C(j p0) {
        return true;
    }

    public String C0(String p0) {
        int var1 = p0.indexOf("/items/");
        if (var1 < 0) {
            String var2 = "invalid path:".concat(p0);
            b.g(var2);
            return "";
        }
        String var3 = p0.substring((var1 + var1));
        return var3;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1) {
            boolean var2 = p0.isDirectory();
            b.c(var2);
            DriveItem var3 = p0.W();
            if (var3 != null) {
            } else {
            }
            b.c(false);
            List var4 = this.X0(p0);
            return var4;
        }
        e.n();
        return null;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        String var1 = p0.X();
        if (var1 == null) {
            return null;
        }
        StringBuilder var2 = new StringBuilder("url=");
        String var3 = p0.X();
        String var4 = Uri.encode(var3);
        var2.append(var4);
        String var5 = var2.toString();
        String var6 = e0.g0(p0, var5);
        return var6;
    }

    public void G(j p0) {
        t0 var1 = this.J0(p0, true, false);
        s0 var2 = var1.a();
        var2.delete();
        return;
        j var4 = this.z0("deleteRecursively", var3);
        throw var4;
    }

    public InputStream H(j p0, long p1) {
        t0 var1 = this.J0(p0, true, true);
        ax.pk.x0 var2 = var1.getContent();
        w0 var3 = var2.a();
        if (r3 != 0) {
            StringBuilder var4 = new StringBuilder("bytes=");
            var4.append(p1, r7);
            var4.append("-");
            String var5 = var4.toString();
            var3.addHeader("Range", var5);
        } else {
            InputStream var7 = var3.get();
            return var7;
        }
        j var8 = this.z0("getInputStream", var6);
        throw var8;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        if (p2 != null) {
            p2.H();
        }
        Context var1 = this.p();
        SharedPreferences var2 = var1.getSharedPreferences("OneDrivePrefs", 0);
        g1 var3 = new g1(i.X0);
        int var4 = this.t();
        String var5 = OneDriveFileHelper.F0(var2, var3, var4);
        this.Y0(var5);
        AtomicBoolean var6 = new AtomicBoolean(false);
        AtomicInteger var7 = new AtomicInteger(0);
        Context var8 = this.p();
        OneDriveFileHelper$b var9 = new OneDriveFileHelper$b(this, var5, var3, p1, p2, var6, var7);
        OneDriveFileHelper.Z0(var8, p0, var5, var9);
        return;
    }

    public boolean J() {
        return false;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, ax.q7.c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        this.l1(p0, p1, p2, p3, r6, p4, p6, null, p7, p8);
        return;
    }

    public void L(j p0, j p1, ax.q7.c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        boolean var2 = p0.h();
        if (var2) {
            if (p2 != null) {
                boolean var3 = p2.isCancelled();
                if (!var3) {
                } else {
                    b.j();
                    return;
                }
            }
            long var4 = p0.i();
            String var5 = p1.K();
            ItemReference var6 = this.I0(var5);
            t0 var7 = this.J0(p0, true, true);
            String var8 = p1.s();
            p0 var9 = var7.i(var8, var6);
            o0 var10 = var9.a();
            DriveItem var11 = var10.e();
            if (var11 != null) {
                if (var11.l != null) {
                } else {
                    if (var11.n != null) {
                        this.k1(var11.n, var4, r1, p3);
                        return;
                    } else {
                        b.f();
                        return;
                        Thread.sleep(1250L, var8);
                        if (p3 != null) {
                            p3.a(var4, r1, var4, r1);
                        }
                        return;
                    }
                }
            }
            j var13 = this.z0("copy", var12);
            throw var13;
        }
        t var14 = new t("not existing source file");
        throw var14;
    }

    public void M(j p0, j p1, ax.q7.c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        boolean var2 = p0.h();
        if (var2) {
            if (p2 != null) {
                boolean var3 = p2.isCancelled();
                if (!var3) {
                } else {
                    a.m("Operation cancelled");
                    return;
                }
            }
            DriveItem var4 = new DriveItem();
            String var5 = p0.K();
            String var6 = p1.K();
            boolean var7 = var5.equals(var6);
            if (var7) {
                String var8 = p1.s();
                var4.l = var8;
            } else {
                String var10 = p1.K();
                y0 var11 = this.n0(var10, false);
                boolean var12 = var11.h();
                if (var12) {
                    String var13 = p1.s();
                    var4.l = var13;
                    ItemReference var14 = this.I0(var10);
                    var4.m = var14;
                    t0 var15 = this.J0(p0, true, false);
                    s0 var16 = var15.a();
                    DriveItem var17 = var16.j(var4);
                    if (p3 != null) {
                        long var18 = p0.i();
                        p3.a(var18, var16, var18, var16);
                    }
                    return;
                }
                j var19 = new j("Target parent does not exist");
                throw var19;
            }
            j var20 = this.z0("move", var9);
            throw var20;
        }
        e.n();
        return;
    }

    public boolean N(j p0) {
        String var1 = p0.K();
        y0 var2 = this.n0(var1, false);
        boolean var3 = var2.h();
        if (!var3) {
            return false;
        }
        String var4 = p0.s();
        OneDriveFileHelper$MyDriveItem var5 = new OneDriveFileHelper$MyDriveItem();
        var5.l = var4;
        Folder var6 = new Folder();
        var5.x = var6;
        var5.U = "fail";
        t0 var7 = this.K0(var1, false);
        n0 var8 = var7.b();
        m0 var9 = var8.a();
        DriveItem var10 = var9.c(var5);
        return true;
        var11.printStackTrace();
        return false;
    }

    public Drive N0() {
        if (this.k != null) {
            return this.k;
        }
        b.f();
        h var1 = new h("MyDrive is null");
        throw var1;
    }

    public boolean O(j p0) {
        String var1 = p0.K();
        String var2 = p0.s();
        d var3 = new d("@microsoft.graph.conflictBehavior", "fail");
        t0 var4 = this.K0(var1, false);
        n0 var5 = var4.b();
        String var6 = Uri.encode(var2);
        t0 var7 = var5.e(var6);
        ax.pk.x0 var8 = var7.getContent();
        List var9 = Collections.singletonList(var3);
        w0 var10 = var8.c(var9);
        DriveItem var11 = var10.i(null);
        return true;
        var12.printStackTrace();
        return false;
    }

    public String O0() {
        Drive var1 = this.N0();
        return var1.c;
    }

    public boolean P() {
        return true;
    }

    public String P0(String p0) {
        String var1 = this.H0(p0);
        if (var1 == null) {
            j var2 = this.A("/");
            List var3 = this.e0(var2);
            String var4 = this.H0(p0);
            if (var4 != null) {
            } else {
                b var5 = ax.jm.c.h();
                b var6 = var5.f();
                b var7 = var6.d("ONEDRIVE LOCAL PATH NULL");
                StringBuilder var8 = new StringBuilder("remoteDrivePath : ");
                var8.append(var4);
                String var9 = var8.toString();
                b var10 = var7.g(var9);
                var10.h();
                j0 var11 = new j0();
                throw var11;
            }
        }
        boolean var12 = "/".equals(var1);
        if (var12) {
            return "/";
        }
        String var13 = "/".concat(var1);
        return var13;
        j0 var14 = new j0();
        throw var14;
    }

    public void Q(j p0) {
        this.G(p0);
        String var1 = p0.v();
        boolean var2 = this.V0(var1);
        if (var2) {
            String var3 = p0.v();
            String var4 = this.S0(var3);
            this.d1(var4);
        }
        return;
    }

    public boolean R(j p0, j p1) {
        i var1 = p0.G();
        if (var1 == i.X0) {
            i var2 = p1.G();
            if (var2 != i.X0) {
            } else {
                String var3 = p0.v();
                String var4 = this.E0(var3, false);
                String var5 = p1.v();
                String var6 = this.E0(var5, true);
                boolean var7 = var4.equals(var6);
                return var7;
            }
        }
        return false;
    }

    public String T0(HashMap p0, DriveItem p1) {
        if (p1.m != null) {
            if (p1.m.e != null) { break; }
        }
        boolean var1 = p1.l.equals("root");
        if (var1) {
            return "/";
        }
        if (p1.m != null) {
            boolean var2 = this.W0(p1);
            if (var2) {
                if (p1.m.g == null) {
                    if (p0 != null) {
                        Object var3 = p0.get(p1.m.e);
                        if (var3 != null) { break; }
                        String var4 = this.b1(p1.m.c, p1.c);
                        Object var5 = p0.put(p1.m.e, var4);
                    } else {
                        String var6 = this.b1(p1.m.c, p1.c);
                    }
                }
                if (var6 == null) {
                    b.e("this case is not implemented yet");
                    StringBuilder var7 = new StringBuilder("/");
                    var7.append(p1.l);
                    String var8 = var7.toString();
                    return var8;
                }
                int var9 = var6.indexOf("/root:");
                String var10 = var6.substring((var9 + var9));
                String var11 = Uri.decode(var10);
                StringBuilder var12 = g.k(var11, "/");
                var12.append(p1.l);
                String var13 = var12.toString();
                return var13;
            }
            if (p1.m.g != null) {
                boolean var14 = p1.m.g.startsWith("/drives");
                if (var14) {
                    int var15 = p1.m.g.indexOf(":");
                    String var16 = p1.m.g.substring(0, var15);
                    String var17 = this.P0(var16);
                    String var18 = p1.m.g.substring((var15 + var15));
                    StringBuilder var19 = new StringBuilder();
                    var19.append(var17);
                    var19.append(var18);
                    var19.append("/");
                    var19.append(p1.l);
                    String var20 = var19.toString();
                    return var20;
                }
            }
            if (p1.m.g == null) {
                if (p1.m.e == null) {
                    String var21 = this.O0();
                    boolean var22 = var21.equals(p1.m.c);
                    if (!var22) {
                        StringBuilder var23 = new StringBuilder("/drives/");
                        var23.append(p1.m.c);
                        var23.append("/items/");
                        var23.append(p1.c);
                        String var24 = var23.toString();
                        String var25 = this.P0(var24);
                        return var25;
                    }
                }
            }
            b.e("this case is not implemented yet");
            StringBuilder var26 = new StringBuilder("/");
            var26.append(p1.l);
            String var27 = var26.toString();
            return var27;
        }
        b.e("this case is not implemented yet");
        StringBuilder var28 = new StringBuilder("/");
        var28.append(p1.l);
        String var29 = var28.toString();
        return var29;
    }

    public boolean a() {
        Object var1 = this.h.get();
        if (var1 != null) {
            if (this.k != null) {
                return true;
            }
        }
        return false;
    }

    public void b() {
        Object var1 = this.h.get();
        if (var1 != null) {
            Object var2 = this.h.get();
            a var3 = var2.c();
            OneDriveFileHelper$c var4 = new OneDriveFileHelper$c(this);
            var3.l(var4);
            this.h.set(null);
            this.k = null;
            return;
            b var6 = ax.jm.c.h();
            b var7 = var6.f();
            b var8 = var7.b("ONEDRIVE DISCONNECT");
            b var9 = var8.l(var5);
            var9.h();
        }
        return;
    }

    public boolean b0() {
        return true;
    }

    public boolean j0() {
        return true;
    }

    public boolean k0() {
        return true;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, ax.q7.c p5) {
        if (!p3) {
            this.o(p0, p1, p2, p3, p4, p5);
            return;
        }
        t0 var1 = this.J0(p0, true, true);
        v0 var2 = var1.f(p1);
        u0 var3 = var2.a();
        IDriveItemSearchCollectionPage var4 = var3.get();
        ArrayList var5 = new ArrayList();
        HashMap var6 = new HashMap();
        List var7 = var4.b();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9) {
            Object var10 = var8.next();
            String var11 = this.T0(var6, var10);
            y0 var12 = new y0(this, var10, var11);
            boolean var13 = var5.add(var12);
            continue;
        } else {
            p var15 = var4.a();
            if (var15 != null) {
                p var16 = var4.a();
                u0 var17 = var16.a();
                IDriveItemSearchCollectionPage var18 = var17.get();
            } else {
            }
            if (0 != 0) { continue; }
            p4.c0(var5, true);
            return;
        }
        j var19 = this.z0("search", var14);
        throw var19;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, ax.q7.c p7, i p8) {
        this.l1(p0, p1, p2, p3, r5, p4, p6, 1, p7, p8);
        return;
    }

    public s1 z() {
        a1 var1 = this.Q0();
        z0 var2 = var1.a();
        Drive var3 = var2.get();
        if (var3 != null) {
            if (var3.u == null) {
            } else {
                if (var3.u.f != null) {
                    if (var3.u.d == null) {
                    } else {
                        long var4 = var3.u.f.longValue();
                        long var5 = var3.u.f.longValue();
                        long var6 = var3.u.d.longValue();
                        s1 var7 = new s1(var4, var3.u.f, (var5 - var6), r5);
                        return var7;
                    }
                }
            }
        }
        return null;
        j var9 = this.z0("getStorageSpace", var8);
        throw var9;
    }
}
