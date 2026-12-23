// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.alphainventor.filemanager.file.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import ax.a8.b;
import ax.a8.d;
import ax.a8.e;
import ax.c7.h;
import ax.c7.i;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.k0;
import ax.x6.s1;
import com.box.androidsdk.content.BoxException;
import com.box.androidsdk.content.models.BoxItem;
import com.box.androidsdk.content.models.BoxSession;
import java.io.InputStream;
import java.util.List;
import java.util.logging.Logger;

public class d extends i {

    private static final Logger q;
    private static d$f r;
    private BoxSession h;
    private b i;
    private ax.a8.c j;
    private d k;
    private e l;
    private ConcurrentHashMap m;
    private ConcurrentHashMap n;
    private ConcurrentHashMap o;
    private final Object p;

    static {
        Logger var1 = Logger.getLogger("FileManager.BoxFileHelper");
        d.q = var1;
        return;
    }

    public d() {
        super();
        ConcurrentHashMap var1 = new ConcurrentHashMap();
        this.m = var1;
        ConcurrentHashMap var2 = new ConcurrentHashMap();
        this.n = var2;
        ConcurrentHashMap var3 = new ConcurrentHashMap();
        this.o = var3;
        Object var4 = new Object();
        this.p = var4;
        return;
    }

    private void A0(ax.x6.c p0) {
        String var1 = p0.v();
        Object var2 = this.m.put(var1, p0);
        String var3 = p0.n();
        String var4 = p0.v();
        Object var5 = this.n.put(var3, var4);
        String var6 = p0.v();
        String var7 = p0.n();
        Object var8 = this.o.put(var6, var7);
        return;
    }

    private void B0(BoxSession p0) {
        this.h = p0;
        b var1 = new b(p0);
        this.i = var1;
        ax.a8.c var2 = new ax.a8.c(p0);
        this.j = var2;
        d var3 = new d(p0);
        this.k = var3;
        e var4 = new e(p0);
        this.l = var4;
        return;
        throw var5;
    }

    private void C0(j p0, k0 p1, long p2, Long p3, boolean p4, ax.q7.c p5, i p6) {
        String var1 = this.v0(p0);
        if (var1 != null) {
            InputStream var2 = p1.b();
            if (p4) {
                String var3 = p0.W();
                if (var3 != null) {
                    String var4 = p0.n();
                    BoxRequestsFile$UploadNewVersion var5 = this.i.o(var2, var4);
                } else {
                    String var7 = p0.s();
                    BoxRequestsFile$UploadFile var8 = this.i.p(var2, var7, var1);
                    String var9 = p0.s();
                    BoxRequestsFile$UploadFile var10 = this.i.p(var2, var9, var1);
                    continue;
                    if (p3 != null) {
                        long var11 = p3.longValue();
                        if (var8 >= 0) {
                            long var12 = p3.longValue();
                            Date var13 = new Date(var12, var3);
                            BoxRequest var14 = var8.H(var13);
                        }
                    }
                    d$c var15 = new d$c(this, p6, p2, var12, p5, var2);
                    BoxRequest var16 = var8.I(var15);
                    BoxObject var17 = var8.x();
                    return;
                    j var18 = new j("Target parent does not exist");
                    throw var18;
                }
            }
        }
        j var19 = this.q0("writeFile", var6);
        throw var19;
    }

    public static Logger n0() {
        return d.q;
    }

    public static void o0(d p0, BoxSession p1) {
        p0.B0(p1);
        return;
    }

    public static void p0(Context p0) {
        d.x0(p0);
        return;
    }

    private j q0(String p0, BoxException p1) {
        BoxException$ErrorType var1 = p1.c();
        BoxError var2 = p1.b();
        if (var2 != null) {
            String var3 = var2.E();
        } else {
        }
        if (var2 != null) {
            String var4 = var2.D();
        }
        int var5 = p1.e();
        if (var1 == BoxException$ErrorType.x0) {
            q var6 = new q(p1);
            return var6;
        }
        if (var1 == BoxException$ErrorType.Z) {
            e var7 = new e(p1);
            return var7;
        }
        if (var5 == 404) {
            boolean var8 = "not_found".equals(var4);
            if (var8) {
                t var9 = new t(p1);
                return var9;
            }
        }
        if (var5 == 403) {
            boolean var10 = "access_denied_insufficient_permissions".equals(var4);
            if (var10) {
                e var11 = new e(p0, p1);
                return var11;
            }
        }
        if (var5 == 403) {
            boolean var12 = "storage_limit_exceeded".equals(var4);
            if (var12) {
                s var13 = new s(p0, p1);
                return var13;
            }
        }
        if (var5 == 403) {
            boolean var14 = "file_size_limit_exceeded".equals(var4);
            if (var14) {
                d0 var15 = new d0(p0, p1);
                return var15;
            }
        }
        if (var5 == 409) {
            boolean var16 = "conflict".equals(var4);
            if (!var16) {
                boolean var17 = "item_name_in_use".equals(var4);
                if (!var17) { break; }
            }
            f var18 = new f(false);
            return var18;
        }
        String var19 = p1.getMessage();
        boolean var20 = "Couldn't connect to the Box API due to a network error".equals(var19);
        if (var20) {
            q var21 = new q(p1);
            return var21;
        }
        if (var4 != null) {
            String var22 = " code:".concat(var4);
        } else {
        }
        if (0 != 0) {
            String var23 = e.b("", " error:", null);
        }
        if (var5 != 0) {
            StringBuilder var24 = new StringBuilder(var23);
            var24.append(" responseCode:");
            var24.append(var5);
            String var25 = var24.toString();
        }
        StringBuilder var26 = new StringBuilder();
        var26.append(p0);
        var26.append(var25);
        String var27 = var26.toString();
        j var28 = d.b(var27, p1);
        return var28;
    }

    private void r0(j p0, boolean p1) {
        boolean var1 = p0.h();
        if (var1) {
            String var2 = p0.v();
            this.z0(var2);
            boolean var3 = p0.isDirectory();
            if (var3) {
                String var4 = p0.n();
                BoxRequestsFolder$DeleteFolder var5 = this.j.d(var4);
                if (p1) {
                    BoxRequestsFolder$DeleteFolder var6 = var5.E(true);
                } else {
                    BoxRequestsFolder$DeleteFolder var8 = var5.E(false);
                    BoxObject var9 = var5.x();
                    return;
                    String var10 = p0.n();
                    BoxRequestsFile$DeleteFile var11 = this.i.d(var10);
                    BoxObject var12 = var11.x();
                    return;
                }
            }
            j var13 = this.q0("deleteFile", var7);
            throw var13;
        }
        e.n();
        return;
    }

    private BoxItem s0(String p0, String p1) {
        long var1 = System.currentTimeMillis();
        BoxRequestsFolder$GetFolderItems var2 = this.j.h(p0);
        String[] var3 = this.t0();
        BoxRequest var4 = var2.E(var3);
        BoxRequestsFolder$GetFolderItems var5 = var2.F(1000);
        if (0 > 0) {
            BoxRequestsFolder$GetFolderItems var6 = var2.G(0);
        } else {
            BoxObject var9 = var2.x();
            Iterator var10 = var9.iterator();
            boolean var11 = var10.hasNext();
            if (var11) {
                Object var12 = var10.next();
                String var13 = var12.L();
                boolean var14 = p1.equals(var13);
                if (!var14) { continue; }
                return var12;
            }
            Long var15 = var9.J();
            long var16 = var15.longValue();
            Long var17 = var9.D();
            long var18 = var17.longValue();
            if (r5 < 0) {
                return null;
            }
            continue;
            throw var7;
        }
        j var19 = this.q0("getChildItem", var8);
        throw var19;
    }

    private String[] t0() {
        return tmp;
    }

    public static d$f u0(Context p0) {
        if (d.r == null) {
            Context var1 = p0.getApplicationContext();
            d$f var2 = new d$f(var1);
            d.r = var2;
        }
        return var2;
    }

    private String v0(ax.x6.c p0) {
        String var1 = p0.X();
        if (var1 != null) {
            return var1;
        }
        String var2 = p0.K();
        j var3 = this.A(var2);
        boolean var4 = var3.h();
        if (var4) {
            String var5 = var3.n();
            return var5;
        }
        return null;
    }

    private String[] w0() {
        return tmp;
    }

    private static void x0(Context p0) {
        g var1 = g.c(p0);
        String var2 = var1.a(i.a1);
        g.c = var2;
        g var3 = g.c(p0);
        String var4 = var3.b(i.a1);
        g.d = var4;
        return;
    }

    private List y0(String p0, String[] p1) {
        ArrayList var1 = new ArrayList();
        BoxRequestsFolder$GetFolderItems var2 = this.j.h(p0);
        BoxRequest var3 = var2.E(p1);
        BoxRequestsFolder$GetFolderItems var4 = var2.F(1000);
        if (0 > 0) {
            BoxRequestsFolder$GetFolderItems var5 = var2.G(0);
        }
        BoxObject var6 = var2.x();
        Iterator var7 = var6.iterator();
        boolean var8 = var7.hasNext();
        if (var8) {
            Object var9 = var7.next();
            boolean var10 = var1.add(var9);
            continue;
        }
        Long var11 = var6.J();
        long var12 = var11.longValue();
        Long var13 = var6.D();
        long var14 = var13.longValue();
        if (r6 < 0) {
            return var1;
        }
        continue;
    }

    private void z0(String p0) {
        Set var1 = this.m.keySet();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            boolean var5 = var4.startsWith(p0);
            if (!var5) { continue; }
            Object var6 = this.m.remove(var4);
            Object var7 = this.o.remove(var4);
            if (var7 == null) { continue; }
            Object var8 = this.n.remove(var7);
            continue;
        }
        return;
    }

    public j A(String p0) {
        boolean var1 = this.a();
        if (var1) {
            boolean var2 = this.m.containsKey(p0);
            if (var2) {
                Object var3 = this.m.get(p0);
                return var3;
            }
            boolean var4 = h1.a.equals(p0);
            if (var4) {
                ax.x6.c var5 = new ax.x6.c(this, p0);
                return var5;
            }
            String var6 = h1.s(p0);
            j var7 = this.A(var6);
            String var8 = h1.h(p0);
            boolean var9 = var7.h();
            if (var9) {
                boolean var10 = var7.isDirectory();
                if (var10) {
                    String var11 = var7.n();
                    BoxItem var12 = this.s0(var11, var8);
                    if (var12 != null) {
                        String var13 = var7.n();
                        ax.x6.c var14 = new ax.x6.c(this, var13, var12, p0);
                        boolean var15 = var14.isDirectory();
                        if (var15) {
                            this.A0(var14);
                        }
                        return var14;
                    }
                    ax.x6.c var16 = new ax.x6.c(this, var7, p0);
                    return var16;
                }
            }
            ax.x6.c var17 = new ax.x6.c(this, p0);
            return var17;
        }
        h var18 = new h("Box is not connected!");
        throw var18;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (p2 != null) {
            boolean var1 = p2.startsWith("fileid=");
            if (!var1) {
            } else {
                String var2 = p2.substring(7);
            }
        }
        j var3 = this.A(p1);
        if (var3 != null) {
            boolean var4 = var3.h();
            if (!var4) {
                return null;
            }
        }
        String var5 = var3.n();
        d$g var6 = new d$g(16384);
        b var7 = new b(var6);
        BoxRequestsFile$DownloadThumbnail var8 = this.i.f(var7, var5);
        BoxRequestsFile$DownloadThumbnail var9 = var8.O(128);
        h var10 = var8.D();
        d$a var11 = new d$a(this, var7, var6);
        h var12 = var10.a(var11);
        Executor var13 = t.f(o$e.n0);
        var13.execute(var10);
        return var6;
        return null;
    }

    public boolean C(j p0) {
        return true;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1) {
            if (this.j == null) {
                boolean var2 = this.a();
                if (this.j == null) {
                } else {
                }
                StringBuilder var3 = new StringBuilder("FolderApi == null:connected = ");
                var3.append(var2);
                var3.append(":");
                var3.append(false);
                String var4 = var3.toString();
                j var5 = new j(var4);
                d.c(var5);
                throw var5;
            }
            boolean var6 = p0.isDirectory();
            b.c(var6);
            ArrayList var7 = new ArrayList();
            String var8 = p0.n();
            String[] var9 = this.t0();
            List var10 = this.y0(var8, var9);
            Iterator var11 = var10.iterator();
            boolean var12 = var11.hasNext();
            if (var12) {
                Object var13 = var11.next();
                if ((var13 instanceof BoxBookmark)) {
                    continue;
                }
                String var14 = p0.v();
                String var15 = var13.L();
                String var16 = h1.R(var14, var15);
                String var17 = p0.n();
                ax.x6.c var18 = new ax.x6.c(this, var17, var13, var16);
                boolean var19 = var7.add(var18);
                continue;
            } else {
                return var7;
            }
            j var21 = this.q0("listChildren", var20);
            throw var21;
        }
        e.n();
        return null;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        boolean var1 = d0.N(p0);
        if (var1) {
            StringBuilder var2 = new StringBuilder("fileid=");
            String var3 = p0.n();
            String var4 = Uri.encode(var3);
            var2.append(var4);
            String var5 = var2.toString();
            String var6 = e0.g0(p0, var5);
            return var6;
        }
        return null;
    }

    public void G(j p0) {
        this.r0(p0, true);
        return;
    }

    public InputStream H(j p0, long p1) {
        boolean var1 = p0.h();
        if (var1) {
            boolean var2 = this.a();
            if (var2) {
                d$g var3 = new d$g(16384);
                b var4 = new b(var3);
                String var5 = p0.n();
                BoxRequestsFile$DownloadFile var6 = this.i.e(var4, var5);
                if (r6 > 0) {
                    long var7 = p0.i();
                    BoxRequest var8 = var6.H(p1, r10, var7, r5);
                } else {
                    h var10 = var6.D();
                    d$b var11 = new d$b(this, var4, var3);
                    h var12 = var10.a(var11);
                    Executor var13 = t.f(o$e.n0);
                    var13.execute(var10);
                    return var3;
                }
                var9.printStackTrace();
                g.m(var9);
                return null;
            }
            h var14 = new h("Box is not connected!");
            throw var14;
        }
        e.n();
        return null;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        int var1 = this.t();
        AtomicBoolean var2 = new AtomicBoolean(false);
        AtomicInteger var3 = new AtomicInteger(0);
        Context var4 = this.p();
        SharedPreferences var5 = var4.getSharedPreferences("BoxCloudPrefs", 0);
        String var6 = d.q("accountid_", var1, var5, null);
        String var7 = d.q("email_", var1, var5, null);
        d.x0(p0);
        Context var8 = this.p();
        BoxSession var9 = new BoxSession(var8, var6);
        var9.N(var7);
        d$d var10 = new d$d(this, var9, var2, var3, p2);
        var9.R(var10);
        Context var11 = this.p();
        h var12 = var9.k(var11);
        d$e var13 = new d$e(this, var2, var3, p2);
        h var14 = var12.a(var13);
        p2.H();
        return;
        d.d("box init", var15);
        var13.W(this, p2);
        return;
    }

    public boolean J() {
        return false;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, ax.q7.c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        this.C0(p0, p1, p3, r4, p4, null, p7, p8);
        return;
    }

    public void L(j p0, j p1, ax.q7.c p2, i p3) {
        boolean var1 = p0.h();
        if (var1) {
            String var2 = p0.s();
            String var3 = p1.s();
            boolean var4 = var2.equals(var3);
            String var5 = this.v0(p1);
            if (var5 != null) {
                long var6 = p0.i();
                String var7 = p0.n();
                BoxRequestsFile$CopyFile var8 = this.i.c(var7, var5);
                if (!var4) {
                    String var9 = p1.s();
                    BoxRequest var10 = var8.F(var9);
                } else {
                    BoxObject var12 = var8.x();
                    if (p3 != null) {
                        p3.a(var6, r2, var6, r2);
                    }
                    return;
                    j var13 = new j("Target parent does not exist");
                    throw var13;
                }
            }
            j var14 = this.q0("copyFile", var11);
            throw var14;
        }
        e.n();
        return;
    }

    public void M(j p0, j p1, ax.q7.c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        boolean var2 = p0.h();
        if (var2) {
            String var3 = p0.K();
            String var4 = p1.K();
            boolean var5 = var3.equals(var4);
            String var6 = p0.s();
            String var7 = p1.s();
            boolean var8 = var6.equals(var7);
            boolean var9 = p0.isDirectory();
            if (var9) {
                String var10 = p0.v();
                this.z0(var10);
            }
            boolean var11 = p0.isDirectory();
            if (var11) {
                String var12 = p0.n();
                BoxRequestsFolder$UpdateFolder var13 = this.j.i(var12);
            } else {
                String var15 = p0.n();
                BoxRequestsFile$UpdateFile var16 = this.i.n(var15);
                if (!var5) {
                    String var17 = this.v0(p1);
                    BoxRequest var18 = var16.G(var17);
                }
                if (!var8) {
                    String var19 = p1.s();
                    BoxRequest var20 = var16.F(var19);
                }
                BoxObject var21 = var16.x();
                return;
            }
            j var22 = this.q0("moveFile", var14);
            throw var22;
        }
        e.n();
        return;
    }

    public boolean N(j p0) {
        String var1 = p0.K();
        String var2 = p0.s();
        j var3 = this.A(var1);
        boolean var4 = var3.h();
        if (!var4) {
            return false;
        }
        String var5 = var3.n();
        BoxRequestsFolder$CreateFolder var6 = this.j.c(var5, var2);
        BoxObject var7 = var6.x();
        return true;
        return false;
    }

    public boolean O(j p0) {
        boolean var1 = this.l(p0);
        return var1;
    }

    public boolean P() {
        return true;
    }

    public void Q(j p0) {
        this.r0(p0, false);
        return;
    }

    public boolean R(j p0, j p1) {
        return true;
    }

    public boolean a() {
        if (this.h != null) {
        } else {
        }
        return false;
        throw var1;
    }

    public void b() {
        this.m.clear();
        this.o.clear();
        this.n.clear();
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
        String var1 = this.v0(p0);
        BoxRequestsSearch$Search var2 = this.k.c(p1);
        BoxRequestsSearch$Search var3 = var2.G(var2);
        BoxRequestsSearch$Search var4 = var2.F(var3);
        String[] var5 = this.w0();
        BoxRequest var6 = var2.E(var5);
        BoxRequestsSearch$Search var7 = var2.I(200);
        BoxObject var8 = var2.x();
        ArrayList var9 = new ArrayList();
        Iterator var10 = var8.iterator();
        boolean var11 = var10.hasNext();
        if (var11) {
            Object var12 = var10.next();
            BoxIterator var13 = var12.N();
            Iterator var14 = var13.iterator();
            boolean var15 = var14.hasNext();
            if (var15) {
                Object var16 = var14.next();
                String var17 = var16.G();
                if (var17 == "0") {
                    continue;
                }
                String var18 = var16.L();
                String var19 = h1.R("/", var18);
                continue;
            } else {
                String var21 = var12.L();
                String var22 = h1.R("/", var21);
                BoxFolder var23 = var12.M();
                String var24 = var23.G();
                ax.x6.c var25 = new ax.x6.c(this, var24, var12, var22);
                boolean var26 = var9.add(var25);
                continue;
                if (p4 != null) {
                    p4.c0(var9, true);
                }
                return;
            }
        }
        j var27 = this.q0("search", var20);
        throw var27;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, ax.q7.c p7, i p8) {
        this.C0(p0, p1, p3, r5, p4, 1, p7, p8);
        return;
    }

    public s1 z() {
        BoxRequestsUser$GetUserInfo var1 = this.l.d();
        BoxObject var2 = var1.x();
        Long var3 = var2.K();
        if (var3 != null) {
            Long var4 = var2.L();
            if (var4 != null) {
                Long var5 = var2.K();
                long var6 = var5.longValue();
                Long var7 = var2.L();
                long var8 = var7.longValue();
                s1 var9 = new s1(var6, r3, var8, r5);
                return var9;
            } else {
                return null;
            }
        }
        BoxUser var11 = this.h.E();
        if (var11 != null) {
            BoxUser var12 = this.h.E();
            Long var13 = var12.K();
            if (var13 != null) {
                BoxUser var14 = this.h.E();
                Long var15 = var14.L();
                if (var15 != null) {
                    BoxUser var16 = this.h.E();
                    Long var17 = var16.K();
                    long var18 = var17.longValue();
                    BoxUser var19 = this.h.E();
                    Long var20 = var19.L();
                    long var21 = var20.longValue();
                    s1 var22 = new s1(var18, var6, var21, var8);
                    return var22;
                }
            }
        }
        j var23 = this.q0("getStorageSpace", var10);
        throw var23;
    }
}
