// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.w (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.content.Context;
import ax.u6.k;
import com.alphainventor.filemanager.file.j;
import com.alphainventor.filemanager.file.k;
import java.io.File;
import java.util.List;
import java.util.Map;

public final class w {

    private static w d;
    private final Context a;
    private final Map b;
    private final Map c;

    private w(Context p0) {
        new Object();
        new HashMap();
        new Object().b = new HashMap();
        new HashMap();
        new Object().c = new HashMap();
        Context var6 = p0.getApplicationContext();
        new Object().a = var6;
        return;
    }

    private static void B(k p0, j p1, j p2) {
        boolean var1 = p2.h();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 84]
        }
        new StringBuilder();
        String var6 = p2.v();
        StringBuilder var7 = new StringBuilder().append(var6);
        StringBuilder var8 = new StringBuilder().append(".bak");
        String var9 = new StringBuilder().toString();
        j var10 = p0.A(var9);
        boolean var11 = var10.h();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 43]
        }
        new StringBuilder();
        String var16 = p2.v();
        StringBuilder var17 = new StringBuilder().append(var16);
        StringBuilder var18 = new StringBuilder().append(".");
        StringBuilder var19 = new StringBuilder().append(1);
        StringBuilder var20 = new StringBuilder().append(".bak");
        String var21 = new StringBuilder().toString();
        j var22 = p0.A(var21);
        p0.m0(p2, var22, 0, 0);
        String var24 = p2.v();
        j var25 = p0.A(var24);
        p0.M(p1, var25, 0, 0);
        if (0 == null || 0 == 0) {
            // jump to target [offset 20]
        }
        String var30 = 0.v();
        j var31 = p0.A(var30);
        p0.Q(var31);
        return;
        d.d("playlist backup cleanup", p0);
        return;
        if (0 == null || 0 == 0) {
            // jump to target [offset 42]
        }
        String var39 = 0.v();
        j var40 = p0.A(var39);
        String var41 = p2.v();
        j var42 = p0.A(var41);
        boolean var43 = var40.h();
        if (var43 == null || var43 == 0) {
            // jump to target [offset 20]
        }
        boolean var47 = var42.h();
        if (var47 != null && var47 != 0) {
            // jump to target [offset 14]
        }
        p0.m0(var40, var42, 0, 0);
        "playlist backup cleanup".addSuppressed(p0);
        throw "playlist backup cleanup";
    }

    private void E(String p0) {
        Iterator var1 = g.c.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 17]
        }
        Object var6 = var1.next();
        long var7 = this.g(var6);
        long var8 = Math.max(0L, r2, var7, r4);
        long var9 = System.currentTimeMillis();
        long var10 = Math.max(var9, r4, var8, r2);
        Long var11 = Long.valueOf(var10, r2);
        Object var12 = this.c.put(p0, var11);
        return;
    }

    private void H(File p0, List p1, b$b p2) {
        String var1 = p0.getPath();
        k var2 = z.g(var1);
        var2.n0();
        String var4 = p0.getPath();
        j var5 = var2.A(var4);
        j var6 = e0.E(var2, var5);
        i var7 = var2.u();
        String var8 = var6.v();
        OutputStream var9 = var7.c(var8, 0);
        new OutputStreamWriter(var9, StandardCharsets.UTF_8);
        File var11 = p0.getParentFile();
        b.f(new OutputStreamWriter(var9, StandardCharsets.UTF_8), p1, p2, var11);
        new OutputStreamWriter(var9, StandardCharsets.UTF_8).close();
        String var14 = var6.v();
        j var15 = var2.A(var14);
        String var16 = p0.getPath();
        j var17 = var2.A(var16);
        w.B(var2, var15, var17);
        boolean var19 = t.b2();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 14]
        }
        boolean var23 = var2.Y();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 8]
        }
        var2.n(0);
        var2.k0(1);
        return;
        var2.k0(1);
        throw var23;
        new OutputStreamWriter(var9, StandardCharsets.UTF_8).close();
        var23.addSuppressed(var15);
        throw var23;
        String var35 = var23.getMessage();
        new IOException(var35, var23);
        throw new IOException(var35, var23);
        if (0 == null || 0 == 0) {
            // jump to target [offset 28]
        }
        String var41 = 0.v();
        j var42 = var2.A(var41);
        boolean var43 = var42.h();
        if (var43 == null || var43 == 0) {
            // jump to target [offset 14]
        }
        var2.Q(var42);
        d.d("playlist temporary cleanup", var42);
        boolean var49 = t.b2();
        if (var49 == null || var49 == 0) {
            // jump to target [offset 11]
        }
        boolean var53 = var2.Y();
        if (var53 == null || var53 == 0) {
            // jump to target [offset 5]
        }
        var2.n(0);
        var2.k0(1);
        throw var23;
        var2.k0(1);
        throw var23;
    }

    private void I(File p0, String p1, List p2, b$b p3) {
        long var1 = this.g(p1);
        if (r4 != null && r4 != 0) {
            // jump to target [offset 19]
        }
        long var5 = System.currentTimeMillis();
        Long var6 = Long.valueOf(var5, 0L);
        Object var7 = this.c.put(p1, var6);
        new StringBuilder();
        String var9 = p0.getName();
        StringBuilder var10 = new StringBuilder().append(var9);
        StringBuilder var11 = new StringBuilder().append(".");
        String var12 = new StringBuilder().toString();
        File var13 = p0.getParentFile();
        File var14 = File.createTempFile(var12, ".tmp", var13);
        new FileOutputStream(var14);
        new OutputStreamWriter(new FileOutputStream(var14), StandardCharsets.UTF_8);
        b.f(new OutputStreamWriter(new FileOutputStream(var14), StandardCharsets.UTF_8), p2, p3, 0);
        new OutputStreamWriter(new FileOutputStream(var14), StandardCharsets.UTF_8).flush();
        new OutputStreamWriter(new FileOutputStream(var14), StandardCharsets.UTF_8).close();
        new FileOutputStream(var14).close();
        boolean var21 = var14.renameTo(p0);
        if (var21 == null || var21 == 0) {
            // jump to target [offset 33]
        }
        this.c(p1, p0);
        boolean var26 = var14.exists();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 20]
        }
        boolean var30 = var14.delete();
        if (var30 != null && var30 != 0) {
            // jump to target [offset 14]
        }
        new IOException("Cannot remove temporary playlist");
        d.d("internal playlist temporary cleanup", new IOException("Cannot remove temporary playlist"));
        return;
        new IOException("Cannot replace playlist");
        throw new IOException("Cannot replace playlist");
        throw new IOException("Cannot replace playlist");
        new OutputStreamWriter(new FileOutputStream(var14), StandardCharsets.UTF_8).close();
        new IOException("Cannot replace playlist").addSuppressed("Cannot replace playlist");
        throw new IOException("Cannot replace playlist");
        new FileOutputStream(var14).close();
        new IOException("Cannot replace playlist").addSuppressed("Cannot replace playlist");
        throw new IOException("Cannot replace playlist");
        boolean var46 = var14.exists();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 20]
        }
        boolean var50 = var14.delete();
        if (var50 != null && var50 != 0) {
            // jump to target [offset 14]
        }
        new IOException("Cannot remove temporary playlist");
        d.d("internal playlist temporary cleanup", new IOException("Cannot remove temporary playlist"));
        throw new IOException("Cannot replace playlist");
        throw new IOException("Cannot replace playlist");
    }

    public static k a(w p0, j0$b p1, k p2, String p3) {
        k var1 = p0.u(p1, p2, p3);
        return var1;
    }

    public static int b(w p0, String p1, String p2) {
        int var1 = p0.t(p1, p2);
        return var1;
    }

    private void c(String p0, File p1) {
        long var1 = this.g(p0);
        boolean var2 = p1.setLastModified(var1, r1);
        if (var2 != null && var2 != 0) {
            // jump to target [offset 14]
        }
        new IOException("Cannot update playlist timestamp");
        d.d("playlist folder last played", new IOException("Cannot update playlist timestamp"));
        return;
    }

    private k d(k p0, String p1, j0$b p2) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 3]
        }
        return p0;
        o0 var5 = p0.e();
        String var6 = p2.a(var5);
        boolean var7 = p1.equals(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        return p0;
        i var12 = p0.c();
        boolean var13 = i.k0(var12);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 11]
        }
        i var17 = p0.c();
        k1 var18 = j0.g(this.a, var17);
        i var19 = p0.c();
        j0 var20 = j0.e(this.a, var19);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 50]
        }
        List var24 = var20.j();
        Iterator var25 = var24.iterator();
        boolean var26 = var25.hasNext();
        if (var26 == null || var26 == 0) {
            // jump to target [offset 36]
        }
        Object var30 = var25.next();
        o0 var31 = var30.f();
        String var32 = p2.a(var31);
        boolean var33 = p1.equals(var32);
        if (var33 == null || var33 == 0) {
            // jump to target [offset -24]
        }
        o0 var37 = var30.f();
        String var38 = p0.f();
        new k(var37, var38);
        if (0 == null || 0 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        e.g("Connect to the playlist storage first");
        return 0;
    }

    public static String f(List p0, Map p1, String p2) {
        Iterator var1 = p0.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 25]
        }
        Object var6 = var1.next();
        Object var7 = p1.get(var6);
        if (var7 == null || var7 == 0) {
            // jump to target [offset -18]
        }
        boolean var11 = Objects.equals(p2, var7.b);
        if (var11 == null || var11 == 0) {
            // jump to target [offset -26]
        }
        return var6;
        Iterator var16 = g.c.iterator();
        boolean var17 = var16.hasNext();
        if (var17 == null || var17 == 0) {
            // jump to target [offset 15]
        }
        Object var21 = var16.next();
        boolean var22 = p0.contains(var21);
        if (var22 != null && var22 != 0) {
            // jump to target [offset -16]
        }
        return var21;
        int var27 = p0.size();
        Object var28 = p0.get(var27);
        return var28;
    }

    private long g(String p0) {
        Object var1 = this.c.get(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 19]
        }
        File var5 = this.m(p0);
        long var6 = var5.lastModified();
        Long var7 = Long.valueOf(var6, r1);
        Object var8 = this.c.put(p0, var7);
        long var9 = var7.longValue();
        return var9;
    }

    public static String h(String p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Uri var5 = Uri.parse(p0);
        k var6 = k.a(var5);
        String var7 = var6.f();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 24]
        }
        boolean var11 = var7.isEmpty();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 3]
        }
        String var15 = h1.h(var7);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 10]
        }
        boolean var19 = var15.isEmpty();
        if (var19 == null || var19 == 0) {
            // jump to target [offset 3]
        }
        return var15;
        return var7;
        return var15;
    }

    public static w i(Context p0) {
        if (w.d != null && w.d != 0) {
            // jump to target [offset 12]
        }
        new w(p0);
        w.d = new w(p0);
        return new w(p0);
        throw p0;
    }

    private File m(String p0) {
        File var1 = this.a.getFilesDir();
        String var2 = l.l(p0, ".m3u8");
        new File(var1, var2);
        return new File(var1, var2);
    }

    public static File p() {
        j var1 = j.G();
        String var2 = var1.P();
        new File(var2, Environment.DIRECTORY_MUSIC);
        return new File(var2, Environment.DIRECTORY_MUSIC);
    }

    private boolean s(String p0) {
        File var1 = this.n(p0);
        new FileInputStream(var1);
        new InputStreamReader(new FileInputStream(var1), StandardCharsets.UTF_8);
        b$b var4 = b.c(new InputStreamReader(new FileInputStream(var1), StandardCharsets.UTF_8));
        new InputStreamReader(new FileInputStream(var1), StandardCharsets.UTF_8).close();
        return var4.c;
        new InputStreamReader(new FileInputStream(var1), StandardCharsets.UTF_8).close();
        var4.c.addSuppressed(new InputStreamReader(new FileInputStream(var1), StandardCharsets.UTF_8));
        throw var4.c;
        return 0;
    }

    private int t(String p0, String p1) {
        long var1 = this.g(p1);
        long var2 = this.g(p0);
        int var3 = Long.compare(var1, r1, var2, p1);
        return var3;
    }

    private k u(j0$b p0, k p1, String p2) {
        k var1 = this.d(p1, p2, p0);
        return var1;
    }

    public void A(String p0, String p1) {
        boolean var1 = g.d(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 122]
        }
        boolean var5 = g.d(p1);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 116]
        }
        File var9 = this.n(p0);
        File var10 = this.n(p1);
        boolean var11 = var10.exists();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 91]
        }
        String var15 = var9.getPath();
        k var16 = z.g(var15);
        var16.n0();
        String var18 = var9.getPath();
        j var19 = var16.A(var18);
        String var20 = var10.getPath();
        j var21 = var16.A(var20);
        var16.m0(var19, var21, 0, 0);
        boolean var23 = t.b2();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 14]
        }
        boolean var27 = var16.Y();
        if (var27 == null || var27 == 0) {
            // jump to target [offset 8]
        }
        var16.n(0);
        var16.k0(1);
        return;
        String var34 = var27.getMessage();
        new IOException(var34, var27);
        throw new IOException(var34, var27);
        boolean var37 = t.b2();
        if (var37 == null || var37 == 0) {
            // jump to target [offset 11]
        }
        boolean var41 = var16.Y();
        if (var41 == null || var41 == 0) {
            // jump to target [offset 5]
        }
        var16.n(0);
        var16.k0(1);
        throw var27;
        new IOException("File already exists");
        throw new IOException("File already exists");
        throw new IOException("File already exists");
        e.g("Cannot rename folder playlist");
        return;
    }

    public k C(x p0) {
        j0$b var1 = this.x();
        k var2 = this.d(p0.f, p0.d, var1);
        return var2;
    }

    public String D(b$b p0) {
        List var1 = this.o();
        new HashMap();
        Iterator var3 = var1.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 18]
        }
        Object var8 = var3.next();
        b$b var9 = this.l(var8);
        Object var10 = new HashMap().put(var8, var9);
        String var11 = w.f(var1, new HashMap(), p0.b);
        Object var12 = this.b.put(var11, p0);
        this.E(var11);
        return var11;
        throw p0;
    }

    public void F(String p0, List p1) {
        this.G(p0, p1, 0);
        return;
    }

    public void G(String p0, List p1, b$b p2) {
        File var1 = this.n(p0);
        File var2 = var1.getParentFile();
        boolean var3 = var2.isDirectory();
        if (var3 != null && var3 != 0) {
            // jump to target [offset 15]
        }
        boolean var7 = var2.mkdirs();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 3]
        }
        e.g("Cannot create Music folder");
        return;
        boolean var13 = g.d("Cannot create Music folder");
        if (var13 != null && var13 != 0) {
            // jump to target [offset 6]
        }
        this.H(var1, p1, p2);
        return;
        this.I(var1, "Cannot create Music folder", p1, p2);
        return;
    }

    public x e(j p0, boolean p1, j0$b p2) {
        o0 var1 = e0.r(p0);
        k var2 = z.e(var1);
        x var3 = x.c(p0, p2);
        if (p1 == null || p1 == 0) {
            // jump to target [offset 118]
        }
        new MediaMetadataRetriever();
        boolean var8 = e0.d(p0);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 14]
        }
        Uri var12 = w.H(p0, 1);
        new MediaMetadataRetriever().setDataSource(this.a, var12);
        b var14 = b.i(this.a);
        var14.g(var2);
        boolean var16 = var2.a();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 19]
        }
        boolean var20 = var2.i(15000L, r8);
        if (var20 == null || var20 == 0) {
            // jump to target [offset 3]
        }
        new IllegalStateException("Cannot read metadata");
        throw new IllegalStateException("Cannot read metadata");
        boolean var26 = var14.d(var12);
        int var27 = var14.l();
        Uri var28 = HttpServerService.m(var27, var12);
        String var29 = var28.toString();
        new MediaMetadataRetriever().setDataSource(var29, Collections.EMPTY_MAP);
        String var31 = new MediaMetadataRetriever().extractMetadata(9);
        if (var31 == null || var31 == 0) {
            // jump to target [offset 6]
        }
        long var35 = Long.parseLong(var31);
        String var36 = new MediaMetadataRetriever().extractMetadata(7);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 13]
        }
        String var40 = var36.trim();
        boolean var41 = var40.isEmpty();
        if (var41 != null && var41 != 0) {
            // jump to target [offset 3]
        }
        new MediaMetadataRetriever().release();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 5]
        }
        var14.s(var2);
        new MediaMetadataRetriever().release();
        if (var14 == null || var14 == 0) {
            // jump to target [offset 5]
        }
        var14.s(var2);
        throw var12;
        new MediaMetadataRetriever().release();
        if (var14 == null || var14 == 0) {
            // jump to target [offset -19]
        }
        String var60 = x.d(var2, var12, p1);
        long var61 = var12.j();
        x var62 = var3.h(var36, var35, new MediaMetadataRetriever(), var60, var61, r8, p1);
        return var62;
    }

    public String j(String p0) {
        b$b var1 = this.l(p0);
        boolean var2 = var1.a();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 4]
        }
        return 0;
        return 0.b;
    }

    public String k(String p0) {
        Object var1 = this.b.get(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 15]
        }
        boolean var5 = var1.a();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return var1.b;
        return 0;
        throw 0;
    }

    public b$b l(String p0) {
        Object var1 = this.b.get(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 55]
        }
        File var5 = this.n(p0);
        new FileInputStream(var5);
        new InputStreamReader(new FileInputStream(var5), StandardCharsets.UTF_8);
        b$b var8 = b.c(new InputStreamReader(new FileInputStream(var5), StandardCharsets.UTF_8));
        Object var9 = this.b.put(p0, var8);
        new InputStreamReader(new FileInputStream(var5), StandardCharsets.UTF_8).close();
        var8.close();
        var8.addSuppressed(var8);
        throw var8;
        return b$b.d;
        Object var15 = this.b.put(b$b.d, b$b.d);
        return b$b.d;
        throw b$b.d;
    }

    public File n(String p0) {
        boolean var1 = g.d(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 7]
        }
        File var5 = this.m(p0);
        return var5;
        boolean var7 = this.r(var5);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 18]
        }
        File var11 = w.p();
        String var12 = l.l(var5, ".m3u8");
        new File(var11, var12);
        return new File(var11, var12);
        e.g("Invalid playlist name");
        return 0;
    }

    public List o() {
        new ArrayList();
        Iterator var2 = g.c.iterator();
        boolean var3 = var2.hasNext();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 28]
        }
        Object var7 = var2.next();
        b$b var8 = this.l(var7);
        boolean var9 = var8.a();
        if (var9 != null && var9 != 0) {
            // jump to target [offset -20]
        }
        if (var8.b == null || var8.b == 0) {
            // jump to target [offset -24]
        }
        boolean var16 = new ArrayList().add(var7);
        new u(this, 0);
        List$-EL.sort(new ArrayList(), new u(this, 0));
        return new ArrayList();
        throw new ArrayList();
    }

    public String q(String p0) {
        boolean var1 = "temporary_playlist".equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var6 = g.d(p0);
        if (var6 != null && var6 != 0) {
            // jump to target [offset 3]
        }
        return p0;
        b$b var11 = this.l(p0);
        boolean var12 = var11.a();
        if (var12 == null || var12 == 0) {
            // jump to target [offset 3]
        }
        return 0;
        if (var11.a == null || var11.a == 0) {
            // jump to target [offset 11]
        }
        boolean var20 = var11.a.isEmpty();
        if (var20 != null && var20 != 0) {
            // jump to target [offset 5]
        }
        return var11.a;
        String var25 = w.h(var11.a.b);
        return var25;
    }

    public boolean r(String p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 73]
        }
        boolean var4 = h1.N(p0);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 67]
        }
        boolean var8 = p0.isEmpty();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 61]
        }
        boolean var12 = p0.equals(".");
        if (var12 != null && var12 != 0) {
            // jump to target [offset 53]
        }
        boolean var16 = p0.equals("..");
        if (var16 != null && var16 != 0) {
            // jump to target [offset 45]
        }
        boolean var20 = p0.contains("/");
        if (var20 != null && var20 != 0) {
            // jump to target [offset 37]
        }
        boolean var24 = p0.contains("\\");
        if (var24 != null && var24 != 0) {
            // jump to target [offset 29]
        }
        boolean var28 = p0.contains("\n");
        if (var28 != null && var28 != 0) {
            // jump to target [offset 21]
        }
        boolean var32 = p0.contains("\r");
        if (var32 != null && var32 != 0) {
            // jump to target [offset 13]
        }
        boolean var36 = "temporary_playlist".equals(p0);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public List v() {
        new ArrayList();
        List var2 = this.o();
        Iterator var3 = var2.iterator();
        boolean var4 = var3.hasNext();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 20]
        }
        Object var8 = var3.next();
        b$b var9 = this.l(var8);
        if (var9.c == null || var9.c == 0) {
            // jump to target [offset -18]
        }
        boolean var13 = new ArrayList().add(var8);
        int var14 = new ArrayList().size();
        File var15 = w.p();
        File[] var16 = var15.listFiles();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 71]
        }
        if (0 >= var9.c) {
            // jump to target [offset 66]
        }
        boolean var23 = var16[idx].isFile();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 55]
        }
        String var27 = var16[idx].getName();
        boolean var28 = var27.endsWith(".m3u8");
        if (var28 == null || var28 == 0) {
            // jump to target [offset 43]
        }
        String var32 = var16[idx].getName();
        String var33 = var16[idx].getName();
        int var34 = var33.length();
        String var35 = var32.substring(0, var34);
        boolean var36 = g.d(var35);
        if (var36 != null && var36 != 0) {
            // jump to target [offset 19]
        }
        boolean var40 = "temporary_playlist".equals(var35);
        if (var40 != null && var40 != 0) {
            // jump to target [offset 11]
        }
        boolean var44 = this.s(var35);
        if (var44 == null || var44 == 0) {
            // jump to target [offset 5]
        }
        boolean var48 = new ArrayList().add(var35);
        int var49 = new ArrayList().size();
        List var50 = new ArrayList().subList(var14, var49);
        List$-EL.sort(var50, String.CASE_INSENSITIVE_ORDER);
        return new ArrayList();
    }

    public void w(String p0) {
        boolean var1 = g.d(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        this.E(p0);
        File var7 = this.m(p0);
        boolean var8 = var7.exists();
        if (var8 == null || var8 == 0) {
            // jump to target [offset 8]
        }
        this.c(p0, var7);
        return;
        throw p0;
    }

    public j0$b x() {
        new j0$b(this.a);
        return new j0$b(this.a);
    }

    public List y(String p0) {
        File var1 = this.n(p0);
        boolean var2 = g.d(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 14]
        }
        boolean var6 = var1.exists();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 8]
        }
        new ArrayList();
        return new ArrayList();
        new FileInputStream(var1);
        new InputStreamReader(new FileInputStream(var1), StandardCharsets.UTF_8);
        j0$b var14 = this.x();
        File var15 = var1.getParentFile();
        new v(this, var14, 0);
        List var17 = b.b(new InputStreamReader(new FileInputStream(var1), StandardCharsets.UTF_8), var15, new v(this, var14, 0));
        new InputStreamReader(new FileInputStream(var1), StandardCharsets.UTF_8).close();
        return var17;
        new InputStreamReader(new FileInputStream(var1), StandardCharsets.UTF_8).close();
        var17.addSuppressed(new InputStreamReader(new FileInputStream(var1), StandardCharsets.UTF_8));
        throw var17;
    }

    public void z(String p0) {
        File var1 = this.n(p0);
        boolean var2 = g.d(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 36]
        }
        boolean var6 = var1.exists();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 19]
        }
        boolean var10 = var1.delete();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 3]
        }
        new IOException("Cannot remove playlist");
        throw new IOException("Cannot remove playlist");
        Object var16 = this.b.remove(new IOException("Cannot remove playlist"));
        Object var17 = this.c.remove(new IOException("Cannot remove playlist"));
        String var18 = this.c.getPath();
        k var19 = z.g(var18);
        var19.n0();
        String var21 = this.c.getPath();
        j var22 = var19.A(var21);
        boolean var23 = var22.h();
        if (var23 == null || var23 == 0) {
            // jump to target [offset 10]
        }
        var19.Q(var22);
        boolean var28 = t.b2();
        if (var28 == null || var28 == 0) {
            // jump to target [offset 11]
        }
        boolean var32 = var19.Y();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 5]
        }
        var19.n(0);
        var19.k0(1);
        return;
        String var39 = var32.getMessage();
        new IOException(var39, var32);
        throw new IOException(var39, var32);
        boolean var42 = t.b2();
        if (var42 == null || var42 == 0) {
            // jump to target [offset 11]
        }
        boolean var46 = var19.Y();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 5]
        }
        var19.n(0);
        var19.k0(1);
        throw var32;
        throw var19;
    }
}
