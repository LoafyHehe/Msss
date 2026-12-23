// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.la.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.la;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Pair;
import java.io.File;

public final class a {

    private static final String b;
    private static int c;
    private static a$a d;
    private static final a e;
    private Pair a;

    static {
        String var1 = b.f(a.class);
        a.b = var1;
        a.c = 0;
        new a();
        a.e = new a();
        return;
    }

    private a() {
        new Object();
        if (a.c != null && a.c != 0) {
            // jump to target [offset 27]
        }
        Runtime var5 = Runtime.getRuntime();
        long var6 = var5.maxMemory();
        if (r4 < 0) {
            // jump to target [offset 5]
        }
        a.c = 768;
        Pair var11 = Pair.create("", 0);
        new Object().a = var11;
        return;
    }

    private static void A(File p0, Bitmap p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return;
        new AtomicFile(p0);
        int var6 = p1.getWidth();
        if (var6 > 1024) {
            // jump to target [offset 16]
        }
        int var10 = p1.getHeight();
        if (var10 <= 1024) {
            // jump to target [offset 3]
        }
        int var14 = p1.getWidth();
        int var15 = p1.getHeight();
        float var16 = Math.min(var14, 1149239296);
        int var17 = p1.getWidth();
        int var18 = Math.round(var17);
        int var19 = Math.max(1, var18);
        int var20 = p1.getHeight();
        int var21 = Math.round(var20);
        int var22 = Math.max(1, var21);
        Bitmap var23 = Bitmap.createScaledBitmap(p1, var19, var22, 1);
        FileOutputStream var24 = new AtomicFile(p0).startWrite();
        boolean var25 = var23.compress(Bitmap$CompressFormat.JPEG, 90, var24);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 15]
        }
        new AtomicFile(p0).finishWrite(var24);
        if (var23 == p1) {
            // jump to target [offset 24]
        }
        var23.recycle();
        new IOException("Cannot encode album art");
        throw new IOException("Cannot encode album art");
        new AtomicFile(p0).failWrite(var24);
        if (var23 == p1) {
            // jump to target [offset 3]
        }
        return;
        if (var23 == p1) {
            // jump to target [offset 5]
        }
        var23.recycle();
        throw var24;
        throw var24;
    }

    public static String a() {
        return a.b;
    }

    public static Pair b(a p0) {
        return p0.a;
    }

    public static Pair c(a p0, Pair p1) {
        p0.a = p1;
        return p1;
    }

    public static boolean d(String p0) {
        boolean var1 = a.l(p0);
        return var1;
    }

    public static File e(Context p0, String p1) {
        File var1 = a.p(p0, p1);
        return var1;
    }

    public static Bitmap f(File p0) {
        Bitmap var1 = a.v(p0);
        return var1;
    }

    public static int g(int p0, int p1) {
        int var1 = a.k(p0, p1);
        return var1;
    }

    public static Bitmap h(Bitmap p0) {
        Bitmap var1 = a.n(p0);
        return var1;
    }

    public static void i(File p0, Bitmap p1) {
        a.A(p0, p1);
        return;
    }

    public static Bitmap j(Bitmap p0, int p1, int p2) {
        Bitmap var1 = a.y(p0, p1, p2);
        return var1;
    }

    private static int k(int p0, int p1) {
        int var1 = Math.max(p0, p1);
        if (r2 < a.c) {
            // jump to target [offset 4]
        }
        return r1;
    }

    private static boolean l(String p0) {
        if (a.d == null || a.d == 0) {
            // jump to target [offset 18]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 16]
        }
        boolean var7 = p0.isEmpty();
        if (var7 != null && var7 != 0) {
            // jump to target [offset 10]
        }
        boolean var11 = d.h(p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private static Bitmap n(Bitmap p0) {
        int var1 = p0.getWidth();
        if (var1 > a.c) {
            // jump to target [offset 11]
        }
        int var5 = p0.getHeight();
        if (var5 > a.c) {
            // jump to target [offset 3]
        }
        return p0;
        Bitmap var10 = a.y(p0, a.c, a.c);
        if (var10 == p0) {
            // jump to target [offset 5]
        }
        p0.recycle();
        return var10;
    }

    private static File p(Context p0, String p1) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 105]
        }
        boolean var4 = p1.isEmpty();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 3]
        }
        File var8 = p0.getExternalCacheDir();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        MessageDigest var13 = MessageDigest.getInstance("SHA-256");
        byte[] var14 = p1.getBytes(StandardCharsets.UTF_8);
        byte[] var15 = var13.digest(var14);
        new StringBuilder(r3);
        if (0 >= r3) {
            // jump to target [offset 29]
        }
        char var20 = Character.forDigit(r6, 16);
        StringBuilder var21 = new StringBuilder(r3).append(var20);
        char var22 = Character.forDigit(var15[idx], 16);
        StringBuilder var23 = new StringBuilder(r3).append(var22);
        Uri var24 = Uri.parse(p1);
        String var25 = var24.getScheme();
        if (var25 != null && var25 != 0) {
            // jump to target [offset 4]
        }
        new File(var8, "thumbnail-albumart");
        new File(new File(var8, "thumbnail-albumart"), "null");
        String var31 = new StringBuilder(r3).toString();
        new File(new File(new File(var8, "thumbnail-albumart"), "null"), var31);
        return new File(new File(new File(var8, "thumbnail-albumart"), "null"), var31);
        return 0;
    }

    private Bitmap[] q(String p0) {
        boolean var1 = this.a.first.equals(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        if (this.a.second == null || this.a.second == 0) {
            // jump to target [offset 8]
        }
        return this.a.second;
        return 0;
        throw 0;
    }

    public static a r() {
        return a.e;
    }

    public static Bitmap t(Context p0, String p1) {
        boolean var1 = a.l(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        File var6 = a.p(0, p1);
        Bitmap var7 = a.w(var6, 2097152);
        return var7;
    }

    public static Bitmap u(Context p0, String p1) {
        boolean var1 = a.l(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        File var6 = a.p(0, p1);
        Bitmap var7 = a.w(var6, 294912);
        return var7;
    }

    private static Bitmap v(File p0) {
        Bitmap var1 = a.w(p0, 2097152);
        return var1;
    }

    private static Bitmap w(File p0, int p1) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        new AtomicFile(p0);
        FileInputStream var6 = new AtomicFile(p0).openRead();
        long var7 = System.currentTimeMillis();
        long var8 = p0.lastModified();
        if (r9 >= 0) {
            // jump to target [offset 8]
        }
        boolean var12 = p0.setLastModified(var7, r4);
        new BitmapFactory$Options();
        new BitmapFactory$Options().inJustDecodeBounds = 1;
        Bitmap var15 = BitmapFactory.decodeStream(var6, 0, new BitmapFactory$Options());
        FileChannel var16 = a.f(var6);
        FileChannel var17 = var16.position(0L, var8);
        new BitmapFactory$Options().inJustDecodeBounds = 0;
        int var19 = a.x(new BitmapFactory$Options().outWidth, new BitmapFactory$Options().outHeight, Bitmap$Config.RGB_565, p1);
        new BitmapFactory$Options().inSampleSize = var19;
        new BitmapFactory$Options().inPreferredConfig = Bitmap$Config.RGB_565;
        Bitmap var22 = BitmapFactory.decodeStream(var6, 0, new BitmapFactory$Options());
        var6.close();
        return var22;
        if (var6 == null || var6 == 0) {
            // jump to target [offset 10]
        }
        var6.close();
        var22.addSuppressed(var19);
        throw var22;
        throw var22;
        return 0;
    }

    public static int x(int p0, int p1, Bitmap$Config p2, int p3) {
        if (p3 != null && p3 != 0) {
            // jump to target [offset 3]
        }
        return 1;
        if (p2 != Bitmap$Config.ARGB_8888) {
            // jump to target [offset 3]
        }
        if (p2 != Bitmap$Config.RGB_565) {
            // jump to target [offset 3]
        }
        if (p0 <= p3) {
            // jump to target [offset 7]
        }
        return 1;
    }

    private static Bitmap y(Bitmap p0, int p1, int p2) {
        int var1 = p0.getWidth();
        int var2 = p0.getHeight();
        double var3 = Math.min(r0, r1, var1, p2);
        int var4 = p0.getWidth();
        int var5 = Math.max(1, var4);
        int var6 = p0.getHeight();
        int var7 = Math.max(1, var3);
        Bitmap var8 = Bitmap.createScaledBitmap(p0, var5, var7, 1);
        return var8;
    }

    public static void z(a$a p0) {
        a.d = p0;
        return;
    }

    public void m(Context p0, String p1, String p2, a$b p3) {
        if (p1 == null || p1 == 0) {
            // jump to target [offset 6]
        }
        if (a.c != null && a.c != 0) {
            // jump to target [offset 5]
        }
        boolean var7 = this.a.first.equals(p1);
        if (var7 == null || var7 == 0) {
            // jump to target [offset 47]
        }
        if (this.a.second == null || this.a.second == 0) {
            // jump to target [offset 41]
        }
        array[idx] = "getOrFetch: album art is in cache, using it";
        array[idx] = p1;
        b.a(a.b, new Object[2]);
        p3.c(p1, this.a.second[idx], this.a.second[idx], this.a.second[idx]);
        return;
        Pair var19 = Pair.create(p1, 0);
        this.a = var19;
        array[idx] = "getOrFetch: starting asynctask to fetch ";
        array[idx] = p1;
        b.a(a.b, new Object[2]);
        new a$c(this, this.a.second[idx], p1, this.a.second[idx], p3);
        b var25 = new a$c(this, this.a.second[idx], p1, this.a.second[idx], p3).g(b.p0, new Void[0]);
        return;
        throw b.p0;
        new IllegalArgumentException("got null bitmaps");
        p3.b(p1, new IllegalArgumentException("got null bitmaps"));
        return;
    }

    public Bitmap o(String p0) {
        Bitmap[] var1 = this.q(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        return var1[idx];
        return 0;
    }

    public Bitmap s(String p0) {
        Bitmap[] var1 = this.q(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 6]
        }
        return var1[idx];
        return 0;
    }
}
