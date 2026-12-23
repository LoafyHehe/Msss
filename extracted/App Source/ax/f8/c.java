// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.f8.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.f8;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import ax.c9.f;
import ax.d9.e;
import ax.l8.i;
import ax.m8.b;
import ax.m8.d;
import ax.n8.h;
import ax.p8.a;
import ax.z8.d;
import ax.z8.l;
import java.util.List;
import java.util.Map;

public class c implements ComponentCallbacks2 {

    private static c u0;
    private static boolean v0;
    private final d X;
    private final h Y;
    private final a Z;
    private final e n0;
    private final h o0;
    private final b p0;
    private final i q;
    private final l q0;
    private final d r0;
    private final List s0;
    private f t0;

    public c(Context p0, i p1, h p2, d p3, b p4, l p5, d p6, int p7, f p8, Map p9) {
        new Object();
        new ArrayList();
        new Object().s0 = new ArrayList();
        new Object().t0 = f.Y;
        new Object().q = p1;
        new Object().X = p3;
        new Object().p0 = p4;
        new Object().Y = p2;
        new Object().q0 = p5;
        new Object().r0 = p6;
        j var11 = p8.n();
        Object var12 = var11.c(i.f);
        new a(p2, p3, var12);
        new Object().Z = new a(p2, p3, var12);
        Resources var15 = p0.getResources();
        new h();
        new Object().o0 = new h();
        new g();
        h var19 = new h().m(new g());
        List var20 = new h().d();
        DisplayMetrics var21 = var15.getDisplayMetrics();
        new i(var20, var21, p3, p4);
        List var23 = new h().d();
        new a(p0, var23, p3, p4);
        new c();
        h var26 = new h().o(ByteBuffer.class, new c());
        new s(p4);
        h var28 = var26.o(InputStream.class, new s(p4));
        new f(new i(var20, var21, p3, p4));
        h var30 = var28.a(ByteBuffer.class, Bitmap.class, new f(new i(var20, var21, p3, p4)));
        new m(new i(var20, var21, p3, p4), p4);
        h var32 = var30.a(InputStream.class, Bitmap.class, new m(new i(var20, var21, p3, p4), p4));
        new o(p3);
        h var34 = var32.a(ParcelFileDescriptor.class, Bitmap.class, new o(p3));
        new d();
        h var36 = var34.p(Bitmap.class, new d());
        new f(new i(var20, var21, p3, p4));
        new a(var15, p3, new f(new i(var20, var21, p3, p4)));
        h var39 = var36.a(ByteBuffer.class, BitmapDrawable.class, new a(var15, p3, new f(new i(var20, var21, p3, p4))));
        new m(new i(var20, var21, p3, p4), p4);
        new a(var15, p3, new m(new i(var20, var21, p3, p4), p4));
        h var42 = var39.a(InputStream.class, BitmapDrawable.class, new a(var15, p3, new m(new i(var20, var21, p3, p4), p4)));
        new o(p3);
        new a(var15, p3, new o(p3));
        h var45 = var42.a(ParcelFileDescriptor.class, BitmapDrawable.class, new a(var15, p3, new o(p3)));
        new d();
        new b(p3, new d());
        h var48 = var45.p(BitmapDrawable.class, new b(p3, new d()));
        List var49 = new h().d();
        new i(var49, new a(p0, var23, p3, p4), p4);
        h var51 = var48.l(InputStream.class, c.class, new i(var49, new a(p0, var23, p3, p4), p4));
        h var52 = var51.l(ByteBuffer.class, c.class, new a(p0, var23, p3, p4));
        new d();
        h var54 = var52.p(c.class, new d());
        new u$a();
        h var56 = var54.b(a.class, a.class, new u$a());
        new h(p3);
        h var58 = var56.a(a.class, Bitmap.class, new h(p3));
        new a$a();
        h var60 = var58.n(new a$a());
        new d$b();
        h var62 = var60.b(File.class, ByteBuffer.class, new d$b());
        new f$e();
        h var64 = var62.b(File.class, InputStream.class, new f$e());
        new a();
        h var66 = var64.a(File.class, File.class, new a());
        new f$b();
        h var68 = var66.b(File.class, ParcelFileDescriptor.class, new f$b());
        new u$a();
        h var70 = var68.b(File.class, File.class, new u$a());
        new i$a(p4);
        h var72 = var70.n(new i$a(p4));
        new r$b(var15);
        h var74 = var72.b(Integer.TYPE, InputStream.class, new r$b(var15));
        new r$a(var15);
        h var76 = var74.b(Integer.TYPE, ParcelFileDescriptor.class, new r$a(var15));
        new r$b(var15);
        h var78 = var76.b(Integer.class, InputStream.class, new r$b(var15));
        new r$a(var15);
        h var80 = var78.b(Integer.class, ParcelFileDescriptor.class, new r$a(var15));
        new e$c();
        h var82 = var80.b(String.class, InputStream.class, new e$c());
        new t$b();
        h var84 = var82.b(String.class, InputStream.class, new t$b());
        new t$a();
        h var86 = var84.b(String.class, ParcelFileDescriptor.class, new t$a());
        new b$a();
        h var88 = var86.b(Uri.class, InputStream.class, new b$a());
        AssetManager var89 = p0.getAssets();
        new a$c(var89);
        h var91 = var88.b(Uri.class, InputStream.class, new a$c(var89));
        AssetManager var92 = p0.getAssets();
        new a$b(var92);
        h var94 = var91.b(Uri.class, ParcelFileDescriptor.class, new a$b(var92));
        new c$a(p0);
        h var96 = var94.b(Uri.class, InputStream.class, new c$a(p0));
        new d$a(p0);
        h var98 = var96.b(Uri.class, InputStream.class, new d$a(p0));
        ContentResolver var99 = p0.getContentResolver();
        new v$c(var99);
        h var101 = var98.b(Uri.class, InputStream.class, new v$c(var99));
        ContentResolver var102 = p0.getContentResolver();
        new v$a(var102);
        h var104 = var101.b(Uri.class, ParcelFileDescriptor.class, new v$a(var102));
        new w$a();
        h var106 = var104.b(Uri.class, InputStream.class, new w$a());
        new e$a();
        h var108 = var106.b(URL.class, InputStream.class, new e$a());
        new k$a(p0);
        h var110 = var108.b(Uri.class, File.class, new k$a(p0));
        new a$a();
        h var112 = var110.b(g.class, InputStream.class, new a$a());
        new b$a();
        h var114 = var112.b(byte[].class, ByteBuffer.class, new b$a());
        new b$d();
        h var116 = var114.b(byte[].class, InputStream.class, new b$d());
        new b(var15, p3);
        h var118 = var116.q(Bitmap.class, BitmapDrawable.class, new b(var15, p3));
        new a();
        h var120 = var118.q(Bitmap.class, byte[].class, new a());
        // ... (14 additional opcodes)
    }

    private static void a(Context p0) {
        if (c.v0 != null && c.v0 != 0) {
            // jump to target [offset 12]
        }
        c.v0 = 1;
        c.m(p0);
        c.v0 = 0;
        return;
        d.u("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
        return;
    }

    public static c c(Context p0) {
        if (c.u0 != null && c.u0 != 0) {
            // jump to target [offset 19]
        }
        if (c.u0 != null && c.u0 != 0) {
            // jump to target [offset 8]
        }
        c.a(p0);
        throw p0;
        return c.u0;
    }

    private static a d() {
        Class var1 = Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl");
        Object var2 = var1.newInstance();
        return var2;
        d.o("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct impl", var2);
        return 0;
        d.o("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct impl", var2);
        return 0;
        boolean var8 = Log.isLoggable("Glide", 5);
        if (var8 == null || var8 == 0) {
            // jump to target [offset 7]
        }
        int var12 = Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:glide:compiler in your application and a @GlideMod");
        return 0;
    }

    private static l l(Context p0) {
        Object var1 = h.e(p0, "You cannot start a load on a not yet attached View or a  Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attache");
        c var2 = c.c(p0);
        l var3 = var2.k();
        return var3;
    }

    private static void m(Context p0) {
        Context var1 = p0.getApplicationContext();
        a var2 = c.d();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 8]
        }
        boolean var6 = var2.c();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 11]
        }
        new e(var1);
        List var11 = new e(var1).a();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 70]
        }
        Set var15 = var2.d();
        boolean var16 = var15.isEmpty();
        if (var16 != null && var16 != 0) {
            // jump to target [offset 60]
        }
        Set var20 = var2.d();
        Iterator var21 = var11.iterator();
        boolean var22 = var21.hasNext();
        if (var22 == null || var22 == 0) {
            // jump to target [offset 46]
        }
        Object var26 = var21.next();
        Class var27 = var26.getClass();
        boolean var28 = var20.contains(var27);
        if (var28 != null && var28 != 0) {
            // jump to target [offset 3]
        }
        boolean var32 = Log.isLoggable("Glide", 3);
        if (var32 == null || var32 == 0) {
            // jump to target [offset 19]
        }
        new StringBuilder("AppGlideModule excludes manifest GlideModule: ");
        StringBuilder var37 = new StringBuilder("AppGlideModule excludes manifest GlideModule: ").append(var26);
        String var38 = new StringBuilder("AppGlideModule excludes manifest GlideModule: ").toString();
        int var39 = Log.d("Glide", var38);
        var21.remove();
        boolean var41 = Log.isLoggable("Glide", 3);
        if (var41 == null || var41 == 0) {
            // jump to target [offset 40]
        }
        Iterator var45 = var11.iterator();
        boolean var46 = var45.hasNext();
        if (var46 == null || var46 == 0) {
            // jump to target [offset 30]
        }
        Object var50 = var45.next();
        new StringBuilder("Discovered GlideModule from manifest: ");
        Class var52 = var50.getClass();
        StringBuilder var53 = new StringBuilder("Discovered GlideModule from manifest: ").append(var52);
        String var54 = new StringBuilder("Discovered GlideModule from manifest: ").toString();
        int var55 = Log.d("Glide", var54);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 7]
        }
        l$b var59 = var2.e();
        new d();
        d var61 = new d().b(0);
        Iterator var62 = var11.iterator();
        boolean var63 = var62.hasNext();
        if (var63 == null || var63 == 0) {
            // jump to target [offset 12]
        }
        Object var67 = var62.next();
        var67.a(var1, var61);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 5]
        }
        var2.b(var1, var61);
        c var73 = var61.a(var1);
        Iterator var74 = var11.iterator();
        boolean var75 = var74.hasNext();
        if (var75 == null || var75 == 0) {
            // jump to target [offset 14]
        }
        Object var79 = var74.next();
        var79.b(var1, var73, var73.o0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 7]
        }
        var2.a(var1, var73, var73.o0);
        Context var85 = p0.getApplicationContext();
        var85.registerComponentCallbacks(var73);
        c.u0 = var73;
        return;
    }

    public static j r(Context p0) {
        l var1 = c.l(p0);
        j var2 = var1.d(p0);
        return var2;
    }

    public void b() {
        i.b();
        this.Y.b();
        this.X.b();
        this.p0.b();
        return;
    }

    public b e() {
        return this.p0;
    }

    public d f() {
        return this.X;
    }

    public d g() {
        return this.r0;
    }

    public Context h() {
        Context var1 = this.n0.getBaseContext();
        return var1;
    }

    public e i() {
        return this.n0;
    }

    public h j() {
        return this.o0;
    }

    public l k() {
        return this.q0;
    }

    public void n(j p0) {
        boolean var1 = this.s0.contains(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 11]
        }
        boolean var5 = this.s0.add(p0);
        return;
        new IllegalStateException("Cannot register already registered manager");
        throw new IllegalStateException("Cannot register already registered manager");
        throw new IllegalStateException("Cannot register already registered manager");
    }

    public void o(e p0) {
        Iterator var1 = this.s0.iterator();
        boolean var2 = var1.hasNext();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 18]
        }
        Object var6 = var1.next();
        boolean var7 = var6.v(p0);
        if (var7 == null || var7 == 0) {
            // jump to target [offset -16]
        }
        return;
        d.u("Failed to remove target from managers");
        return;
        throw "Failed to remove target from managers";
    }

    public void onConfigurationChanged(Configuration p0) {
        return;
    }

    public void onLowMemory() {
        this.b();
        return;
    }

    public void onTrimMemory(int p0) {
        this.p(p0);
        return;
    }

    public void p(int p0) {
        i.b();
        this.Y.a(p0);
        this.X.a(p0);
        this.p0.a(p0);
        return;
    }

    public void q(j p0) {
        boolean var1 = this.s0.contains(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 11]
        }
        boolean var5 = this.s0.remove(p0);
        return;
        new IllegalStateException("Cannot register not yet registered manager");
        throw new IllegalStateException("Cannot register not yet registered manager");
        throw new IllegalStateException("Cannot register not yet registered manager");
    }
}
