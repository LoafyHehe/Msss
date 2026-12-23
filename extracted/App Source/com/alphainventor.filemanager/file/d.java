// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.d (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import ax.a8.b;
import ax.a8.c;
import ax.a8.d;
import ax.a8.e;
import ax.c7.h;
import ax.c7.i;
import ax.q7.c;
import ax.w6.j;
import ax.x6.a0;
import ax.x6.c;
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
    private c j;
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
        ConcurrentHashMap var2 = new ConcurrentHashMap();
        this.m = var2;
        ConcurrentHashMap var4 = new ConcurrentHashMap();
        this.n = var4;
        ConcurrentHashMap var6 = new ConcurrentHashMap();
        this.o = var6;
        Object var8 = new Object();
        this.p = var8;
        return;
    }

    private void A0(c p0) {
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
        b var2 = new b(p0);
        this.i = var2;
        c var4 = new c(p0);
        this.j = var4;
        d var6 = new d(p0);
        this.k = var6;
        e var8 = new e(p0);
        this.l = var8;
        return;
        throw p0;
    }

    private void C0(j p0, k0 p1, long p2, Long p3, boolean p4, c p5, i p6) {
        String var1 = this.v0(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 93]
        }
        InputStream var5 = p1.b();
        if (p4 == null || p4 == 0) {
            // jump to target [offset 35]
        }
        String var9 = p0.W();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 14]
        }
        String var13 = p0.n();
        BoxRequestsFile$UploadNewVersion var14 = this.i.o(var5, var13);
        String var15 = var1.s();
        BoxRequestsFile$UploadFile var16 = this.i.p(var5, var15, var1);
        String var17 = var16.s();
        BoxRequestsFile$UploadFile var18 = this.i.p(var5, var17, var16);
        if (p3 == null || p3 == 0) {
            // jump to target [offset 24]
        }
        long var22 = p3.longValue();
        if (var18 < 0) {
            // jump to target [offset 14]
        }
        long var26 = p3.longValue();
        Date var27 = new Date(var26, this.i);
        BoxRequest var28 = var16.H(var27);
        d$c var29 = new d$c(this, p6, p2, var26, p5, var5);
        BoxRequest var30 = var16.I(var29);
        BoxObject var31 = var16.x();
        return;
        j var33 = new j("Target parent does not exist");
        throw var33;
        j var35 = this.q0("writeFile", var33);
        throw var35;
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
        if (var2 == null || var2 == 0) {
            // jump to target [offset 7]
        }
        String var6 = var2.E();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 6]
        }
        String var10 = var2.D();
        int var11 = p1.e();
        if (var1 != BoxException$ErrorType.x0) {
            // jump to target [offset 8]
        }
        q var15 = new q(p1);
        return var15;
        if (var1 != BoxException$ErrorType.Z) {
            // jump to target [offset 8]
        }
        e var20 = new e(p1);
        return var20;
        if (var11 != 404) {
            // jump to target [offset 16]
        }
        boolean var25 = "not_found".equals(var10);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 8]
        }
        t var29 = new t(p1);
        return var29;
        if (var11 != 403) {
            // jump to target [offset 16]
        }
        boolean var34 = "access_denied_insufficient_permissions".equals(var10);
        if (var34 == null || var34 == 0) {
            // jump to target [offset 8]
        }
        e var38 = new e(var29, p1);
        return var38;
        if (var11 != var38) {
            // jump to target [offset 16]
        }
        boolean var43 = "storage_limit_exceeded".equals(var10);
        if (var43 == null || var43 == 0) {
            // jump to target [offset 8]
        }
        s var47 = new s(var29, p1);
        return var47;
        if (var11 != var47) {
            // jump to target [offset 16]
        }
        boolean var52 = "file_size_limit_exceeded".equals(var10);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 8]
        }
        d0 var56 = new d0(var29, p1);
        return var56;
        if (var11 != 409) {
            // jump to target [offset 25]
        }
        boolean var61 = "conflict".equals(var10);
        if (var61 != null && var61 != 0) {
            // jump to target [offset 10]
        }
        boolean var65 = "item_name_in_use".equals(var10);
        if (var65 == null || var65 == 0) {
            // jump to target [offset 9]
        }
        f var69 = new f(0);
        return var69;
        String var71 = 0.getMessage();
        boolean var72 = "Couldn't connect to the Box API due to a network error".equals(var71);
        if (var72 == null || var72 == 0) {
            // jump to target [offset 8]
        }
        q var76 = new q(0);
        return var76;
        if (var10 == null || var10 == 0) {
            // jump to target [offset 9]
        }
        String var81 = " code:".concat(var10);
        if (0 == null || 0 == 0) {
            // jump to target [offset 8]
        }
        String var85 = e.b("", " error:", 0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 19]
        }
        StringBuilder var89 = new StringBuilder(var85);
        StringBuilder var90 = var89.append(" responseCode:");
        StringBuilder var91 = var89.append(var11);
        String var92 = var89.toString();
        StringBuilder var93 = new StringBuilder();
        StringBuilder var94 = var93.append(var76);
        StringBuilder var95 = var93.append(var92);
        String var96 = var93.toString();
        j var97 = d.b(var96, 0);
        return var97;
    }

    private void r0(j p0, boolean p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 63]
        }
        String var5 = p0.v();
        this.z0(var5);
        boolean var7 = p0.isDirectory();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 29]
        }
        String var11 = p0.n();
        BoxRequestsFolder$DeleteFolder var12 = this.j.d(var11);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 9]
        }
        BoxRequestsFolder$DeleteFolder var16 = var12.E(1);
        BoxRequestsFolder$DeleteFolder var17 = var12.E(0);
        BoxObject var18 = var12.x();
        return;
        String var20 = var12.n();
        BoxRequestsFile$DeleteFile var21 = this.i.d(var20);
        BoxObject var22 = var21.x();
        return;
        j var24 = this.q0("deleteFile", var21);
        throw var24;
        e.n();
        return;
    }

    private BoxItem s0(String p0, String p1) {
        long var1 = System.currentTimeMillis();
        BoxRequestsFolder$GetFolderItems var2 = this.j.h(p0);
        String[] var3 = this.t0();
        BoxRequest var4 = var2.E(var3);
        BoxRequestsFolder$GetFolderItems var5 = var2.F(1000);
        if (0 <= 0) {
            // jump to target [offset 10]
        }
        BoxRequestsFolder$GetFolderItems var9 = var2.G(0);
        BoxObject var10 = var2.x();
        Iterator var11 = var10.iterator();
        boolean var12 = var11.hasNext();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 19]
        }
        Object var16 = var11.next();
        String var17 = var16.L();
        boolean var18 = p1.equals(var17);
        if (var18 == null || var18 == 0) {
            // jump to target [offset -20]
        }
        return var16;
        Long var23 = var10.J();
        long var24 = var23.longValue();
        Long var25 = var10.D();
        long var26 = var25.longValue();
        if (r5 >= 0) {
            // jump to target [offset 4]
        }
        return 0;
        throw 0;
        j var32 = this.q0("getChildItem", 0);
        throw var32;
    }

    private String[] t0() {
        return tmp;
    }

    public static d$f u0(Context p0) {
        if (d.r != null && d.r != 0) {
            // jump to target [offset 13]
        }
        Context var4 = p0.getApplicationContext();
        d$f var5 = new d$f(var4);
        d.r = var5;
        return var5;
    }

    private String v0(c p0) {
        String var1 = p0.X();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return var1;
        String var6 = p0.K();
        j var7 = this.A(var6);
        boolean var8 = var7.h();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 7]
        }
        String var12 = var7.n();
        return var12;
        return 0;
    }

    private String[] w0() {
        return tmp;
    }

    private static void x0(Context p0) {
        g var1 = g.c(p0);
        String var2 = var1.a(i.a1);
        g.c = var2;
        g var4 = g.c(p0);
        String var5 = var4.b(i.a1);
        g.d = var5;
        return;
    }

    private List y0(String p0, String[] p1) {
        ArrayList var1 = new ArrayList();
        BoxRequestsFolder$GetFolderItems var2 = this.j.h(p0);
        BoxRequest var3 = var2.E(p1);
        BoxRequestsFolder$GetFolderItems var4 = var2.F(1000);
        if (0 <= 0) {
            // jump to target [offset 5]
        }
        BoxRequestsFolder$GetFolderItems var8 = var2.G(0);
        BoxObject var9 = var2.x();
        Iterator var10 = var9.iterator();
        boolean var11 = var10.hasNext();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 12]
        }
        Object var15 = var10.next();
        boolean var16 = var1.add(var15);
        Long var17 = var9.J();
        long var18 = var17.longValue();
        Long var19 = var9.D();
        long var20 = var19.longValue();
        if (r6 >= 0) {
            // jump to target [offset 3]
        }
        return var1;
    }

    private void z0(String p0) {
        Set var1 = this.m.keySet();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 35]
        }
        Object var7 = var2.next();
        boolean var8 = var7.startsWith(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset -16]
        }
        Object var12 = this.m.remove(var7);
        Object var13 = this.o.remove(var7);
        if (var13 == null || var13 == 0) {
            // jump to target [offset -31]
        }
        Object var17 = this.n.remove(var13);
        return;
    }

    public j A(String p0) {
        boolean var1 = this.a();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 100]
        }
        boolean var5 = this.m.containsKey(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 11]
        }
        Object var9 = this.m.get(p0);
        return var9;
        boolean var11 = h1.a.equals(var9);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 8]
        }
        c var15 = new c(this, var9);
        return var15;
        String var17 = h1.s(var9);
        j var18 = this.A(var17);
        String var19 = h1.h(var9);
        boolean var20 = var18.h();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 43]
        }
        boolean var24 = var18.isDirectory();
        if (var24 == null || var24 == 0) {
            // jump to target [offset 37]
        }
        String var28 = var18.n();
        BoxItem var29 = this.s0(var28, var19);
        if (var29 == null || var29 == 0) {
            // jump to target [offset 21]
        }
        String var33 = var18.n();
        c var34 = new c(this, var33, var29, var9);
        boolean var35 = var34.isDirectory();
        if (var35 == null || var35 == 0) {
            // jump to target [offset 5]
        }
        this.A0(var34);
        return var34;
        c var41 = new c(this, var33, var35);
        return var41;
        c var43 = new c(this, var35);
        return var43;
        h var45 = new h("Box is not connected!");
        throw var45;
    }

    public InputStream B(String p0, String p1, String p2) {
        if (p2 == null || p2 == 0) {
            // jump to target [offset 17]
        }
        boolean var4 = p2.startsWith("fileid=");
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        String var8 = p2.substring(7);
        j var9 = this.A(var8);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 9]
        }
        boolean var13 = var9.h();
        if (var13 != null && var13 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var18 = var9.n();
        d$g var19 = new d$g(16384);
        b var20 = new b(var19);
        BoxRequestsFile$DownloadThumbnail var21 = this.i.f(var20, var18);
        BoxRequestsFile$DownloadThumbnail var22 = var21.O(128);
        h var23 = var21.D();
        d$a var24 = new d$a(this, var20, var19);
        h var25 = var23.a(var24);
        Executor var26 = t.f(o$e.n0);
        var26.execute(var23);
        return var19;
        return 0;
    }

    public boolean C(j p0) {
        return 1;
    }

    public List D(j p0, i$f p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 128]
        }
        if (this.j != null && this.j != 0) {
            // jump to target [offset 44]
        }
        boolean var8 = this.a();
        if (this.j != null && this.j != 0) {
            // jump to target [offset 4]
        }
        StringBuilder var12 = new StringBuilder("FolderApi == null:connected = ");
        StringBuilder var13 = var12.append(var8);
        StringBuilder var14 = var12.append(":");
        StringBuilder var15 = var12.append(0);
        String var16 = var12.toString();
        j var17 = new j(var16);
        d.c(var17);
        throw var17;
        boolean var20 = var16.isDirectory();
        b.c(var20);
        ArrayList var22 = new ArrayList();
        String var23 = var16.n();
        String[] var24 = this.t0();
        List var25 = this.y0(var23, var24);
        Iterator var26 = var25.iterator();
        boolean var27 = var26.hasNext();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 40]
        }
        Object var31 = var26.next();
        if ((var31 instanceof BoxBookmark) == null || (var31 instanceof BoxBookmark) == 0) {
            // jump to target [offset 3]
        }
        String var35 = var16.v();
        String var36 = var31.L();
        String var37 = h1.R(var35, var36);
        String var38 = var16.n();
        c var39 = new c(this, var38, var31, var37);
        boolean var40 = var22.add(var39);
        return var22;
        j var42 = this.q0("listChildren", var16);
        throw var42;
        e.n();
        return 0;
    }

    public int E(String p0, String p1) {
        return -1;
    }

    public String F(j p0) {
        boolean var1 = d0.N(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 29]
        }
        StringBuilder var5 = new StringBuilder("fileid=");
        String var6 = p0.n();
        String var7 = Uri.encode(var6);
        StringBuilder var8 = var5.append(var7);
        String var9 = var5.toString();
        String var10 = e0.g0(p0, var9);
        return var10;
        return 0;
    }

    public void G(j p0) {
        this.r0(p0, 1);
        return;
    }

    public InputStream H(j p0, long p1) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 83]
        }
        boolean var5 = this.a();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 69]
        }
        d$g var9 = new d$g(16384);
        b var10 = new b(var9);
        String var11 = p0.n();
        BoxRequestsFile$DownloadFile var12 = this.i.e(var10, var11);
        if (r6 <= 0) {
            // jump to target [offset 12]
        }
        long var16 = p0.i();
        BoxRequest var17 = var12.H(p1, r10, var16, r5);
        h var18 = var12.D();
        d$b var19 = new d$b(this, var10, var9);
        h var20 = var18.a(var19);
        Executor var21 = t.f(o$e.n0);
        var21.execute(var18);
        return var9;
        var18.printStackTrace();
        g.m(var18);
        return 0;
        h var27 = new h("Box is not connected!");
        throw var27;
        e.n();
        return 0;
    }

    public void I(Activity p0, Fragment p1, c$a p2) {
        int var1 = this.t();
        AtomicBoolean var2 = new AtomicBoolean(0);
        AtomicInteger var3 = new AtomicInteger(0);
        Context var4 = this.p();
        SharedPreferences var5 = var4.getSharedPreferences("BoxCloudPrefs", 0);
        String var6 = d.q("accountid_", var1, var5, 0);
        String var7 = d.q("email_", var1, var5, 0);
        d.x0(p0);
        Context var9 = this.p();
        BoxSession var10 = new BoxSession(var9, var6);
        var10.N(var7);
        d$d var12 = new d$d(this, var10, var2, var3, p2);
        var10.R(var12);
        Context var14 = this.p();
        h var15 = var10.k(var14);
        d$e var16 = new d$e(this, var2, var3, p2);
        h var17 = var15.a(var16);
        p2.H();
        return;
        d.d("box init", var12);
        var16.W(this, p2);
        return;
    }

    public boolean J() {
        return 0;
    }

    public void K(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        boolean var1 = p0.h();
        b.a(var1);
        this.C0(p0, p1, p3, r4, p4, 0, p7, p8);
        return;
    }

    public void L(j p0, j p1, c p2, i p3) {
        boolean var1 = p0.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 73]
        }
        String var5 = p0.s();
        String var6 = p1.s();
        boolean var7 = var5.equals(var6);
        String var8 = this.v0(p1);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 37]
        }
        long var12 = p0.i();
        String var13 = p0.n();
        BoxRequestsFile$CopyFile var14 = this.i.c(var13, var8);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 12]
        }
        String var18 = p1.s();
        BoxRequest var19 = var14.F(var18);
        BoxObject var20 = var14.x();
        if (p3 == null || p3 == 0) {
            // jump to target [offset 5]
        }
        p3.a(var12, r2, var12, r2);
        return;
        j var26 = new j("Target parent does not exist");
        throw var26;
        j var28 = this.q0("copyFile", var26);
        throw var28;
        e.n();
        return;
    }

    public void M(j p0, j p1, c p2, i p3) {
        boolean var1 = p1.h();
        b.a(var1);
        boolean var3 = p0.h();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 100]
        }
        String var7 = p0.K();
        String var8 = p1.K();
        boolean var9 = var7.equals(var8);
        String var10 = p0.s();
        String var11 = p1.s();
        boolean var12 = var10.equals(var11);
        boolean var13 = p0.isDirectory();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 9]
        }
        String var17 = p0.v();
        this.z0(var17);
        boolean var19 = p0.isDirectory();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 15]
        }
        String var23 = p0.n();
        BoxRequestsFolder$UpdateFolder var24 = this.j.i(var23);
        String var25 = var24.n();
        BoxRequestsFile$UpdateFile var26 = this.i.n(var25);
        if (var9 != null && var9 != 0) {
            // jump to target [offset 12]
        }
        String var30 = this.v0(p1);
        BoxRequest var31 = var26.G(var30);
        if (var12 != null && var12 != 0) {
            // jump to target [offset 9]
        }
        String var35 = p1.s();
        BoxRequest var36 = var26.F(var35);
        BoxObject var37 = var26.x();
        return;
        j var39 = this.q0("moveFile", var26);
        throw var39;
        e.n();
        return;
    }

    public boolean N(j p0) {
        String var1 = p0.K();
        String var2 = p0.s();
        j var3 = this.A(var1);
        boolean var4 = var3.h();
        if (var4 != null && var4 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        String var9 = var3.n();
        BoxRequestsFolder$CreateFolder var10 = this.j.c(var9, var2);
        BoxObject var11 = var10.x();
        return 1;
        return 0;
    }

    public boolean O(j p0) {
        boolean var1 = this.l(p0);
        return var1;
    }

    public boolean P() {
        return 1;
    }

    public void Q(j p0) {
        this.r0(p0, 0);
        return;
    }

    public boolean R(j p0, j p1) {
        return 1;
    }

    public boolean a() {
        if (this.h == null || this.h == 0) {
            // jump to target [offset 4]
        }
        return 0;
        throw 0;
    }

    public void b() {
        this.m.clear();
        this.o.clear();
        this.n.clear();
        return;
    }

    public boolean b0() {
        return 1;
    }

    public boolean j0() {
        return 1;
    }

    public boolean k0() {
        return 1;
    }

    public void m(j p0, String p1, boolean p2, boolean p3, h p4, c p5) {
        if (p3 != null && p3 != 0) {
            // jump to target [offset 6]
        }
        this.o(p0, p1, p2, p3, p4, p5);
        return;
        String var6 = this.v0(p0);
        BoxRequestsSearch$Search var7 = this.k.c(p1);
        BoxRequestsSearch$Search var8 = var7.G(var7);
        BoxRequestsSearch$Search var9 = var7.F(var8);
        String[] var10 = this.w0();
        BoxRequest var11 = var7.E(var10);
        BoxRequestsSearch$Search var12 = var7.I(200);
        BoxObject var13 = var7.x();
        ArrayList var14 = new ArrayList();
        Iterator var15 = var13.iterator();
        boolean var16 = var15.hasNext();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 76]
        }
        Object var20 = var15.next();
        BoxIterator var21 = var20.N();
        Iterator var22 = var21.iterator();
        boolean var23 = var22.hasNext();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 29]
        }
        Object var27 = var22.next();
        String var28 = var27.G();
        if (var28 != "0") {
            // jump to target [offset 3]
        }
        String var32 = var27.L();
        String var33 = h1.R("/", var32);
        String var34 = var20.L();
        String var35 = h1.R(var33, var34);
        BoxFolder var36 = var20.M();
        String var37 = var36.G();
        c var38 = new c(this, var37, var20, var35);
        boolean var39 = var14.add(var38);
        if (p4 == null || p4 == 0) {
            // jump to target [offset 6]
        }
        p4.c0(var14, 1);
        return;
        j var45 = this.q0("search", 1);
        throw var45;
    }

    public void m0(j p0, k0 p1, String p2, long p3, Long p4, a0 p5, boolean p6, c p7, i p8) {
        this.C0(p0, p1, p3, r5, p4, 1, p7, p8);
        return;
    }

    public s1 z() {
        BoxRequestsUser$GetUserInfo var1 = this.l.d();
        BoxObject var2 = var1.x();
        Long var3 = var2.K();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 32]
        }
        Long var7 = var2.L();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 26]
        }
        Long var11 = var2.K();
        long var12 = var11.longValue();
        Long var13 = var2.L();
        long var14 = var13.longValue();
        s1 var15 = new s1(var12, r3, var14, r5);
        return var15;
        return 0;
        BoxUser var18 = this.h.E();
        if (var18 == null || var18 == 0) {
            // jump to target [offset 60]
        }
        BoxUser var22 = this.h.E();
        Long var23 = var22.K();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 48]
        }
        BoxUser var27 = this.h.E();
        Long var28 = var27.L();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 36]
        }
        BoxUser var32 = this.h.E();
        Long var33 = var32.K();
        long var34 = var33.longValue();
        BoxUser var35 = this.h.E();
        Long var36 = var35.L();
        long var37 = var36.longValue();
        s1 var38 = new s1(var34, var12, var37, var14);
        return var38;
        j var40 = this.q0("getStorageSpace", var38);
        throw var40;
    }
}
