// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.la.a$c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.la;

import android.content.Context;
import android.graphics.Bitmap;
import ax.ya.b;

class a$c extends b {

    private final Context t0;
    private final String u0;
    private final String v0;
    private final a$b w0;
    private boolean x0;
    final a y0;

    public a$c(a p0, Context p1, String p2, String p3, a$b p4) {
        this.y0 = p0;
        new b();
        new b().t0 = p1;
        new b().u0 = p2;
        new b().v0 = p3;
        new b().w0 = p4;
        return;
    }

    private Bitmap[] s() {
        Pair var1 = a.b(this.y0);
        Pair var2 = a.b(this.y0);
        boolean var3 = var2.first.equals(this.u0);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 52]
        }
        Resources var7 = this.t0.getResources();
        Bitmap var8 = BitmapFactory.decodeResource(var7, e.b);
        Resources var9 = this.t0.getResources();
        Bitmap var10 = BitmapFactory.decodeResource(var9, e.a);
        array[idx] = var8;
        array[idx] = var10;
        array[idx] = var10;
        Pair var14 = Pair.create(this.u0, new Bitmap[3]);
        Pair var15 = a.c(this.y0, var14);
        return 0;
        throw this.y0;
    }

    public Object f(Object[] p0) {
        Bitmap[] var1 = this.r(p0);
        return var1;
    }

    public void m(Object p0) {
        this.t(p0);
        return;
    }

    public Bitmap[] r(Void[] p0) {
        Pair var1 = a.b(this.y0);
        Pair var2 = a.b(this.y0);
        boolean var3 = var2.first.equals(this.u0);
        if (var3 != null && var3 != 0) {
            // jump to target [offset 9]
        }
        this.x0 = 1;
        return 0;
        Pair var9 = a.b(this.y0);
        if (var9.second == null || var9.second == 0) {
            // jump to target [offset 14]
        }
        Pair var13 = a.b(this.y0);
        return var13.second;
        Uri var15 = Uri.parse(this.u0);
        boolean var16 = b.n(var15);
        boolean var17 = a.d(this.v0);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 14]
        }
        File var21 = a.e(this.t0, this.v0);
        Bitmap var22 = a.f(0);
        if (var22 != null && var22 != 0) {
            // jump to target [offset 85]
        }
        new MediaMetadataRetriever();
        if (var16 == null || var16 == 0) {
            // jump to target [offset 15]
        }
        new MediaMetadataRetriever().setDataSource(this.t0, var15);
        new HashMap();
        new MediaMetadataRetriever().setDataSource(this.u0, new HashMap());
        byte[] var33 = new MediaMetadataRetriever().getEmbeddedPicture();
        if (var33 == null || var33 == 0) {
            // jump to target [offset 50]
        }
        new BitmapFactory$Options();
        new BitmapFactory$Options().inJustDecodeBounds = 1;
        Bitmap var39 = BitmapFactory.decodeByteArray(var33, 0, var22, new BitmapFactory$Options());
        new BitmapFactory$Options().inJustDecodeBounds = 0;
        int var41 = a.g(new BitmapFactory$Options().outWidth, new BitmapFactory$Options().outHeight);
        new BitmapFactory$Options().inSampleSize = var41;
        new BitmapFactory$Options().inPreferredConfig = Bitmap$Config.RGB_565;
        Bitmap var44 = BitmapFactory.decodeByteArray(var33, 0, Bitmap$Config.RGB_565, new BitmapFactory$Options());
        if (var44 == null || var44 == 0) {
            // jump to target [offset 6]
        }
        Bitmap var48 = a.h(var44);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 9]
        }
        if (0 == null || 0 == 0) {
            // jump to target [offset 7]
        }
        a.i(0, var48);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 140]
        }
        Bitmap$Config var59 = var48.getConfig();
        if (var59 != null && var59 != 0) {
            // jump to target [offset 14]
        }
        Bitmap var63 = var48.copy(Bitmap$Config.RGB_565, 0);
        if (var63 == null || var63 == 0) {
            // jump to target [offset 6]
        }
        var48.recycle();
        int var68 = var63.getWidth();
        if (var68 <= 0) {
            // jump to target [offset 106]
        }
        int var72 = var63.getHeight();
        if (var72 > 0) {
            // jump to target [offset 3]
        }
        int var76 = var63.getWidth();
        if (var76 <= 192) {
            // jump to target [offset 14]
        }
        int var80 = var63.getHeight();
        if (var80 > 192) {
            // jump to target [offset 3]
        }
        Bitmap var84 = a.j(var63, 192, 192);
        int var85 = var63.getWidth();
        if (var85 <= 384) {
            // jump to target [offset 14]
        }
        int var89 = var63.getHeight();
        if (var89 > 384) {
            // jump to target [offset 3]
        }
        Bitmap var93 = a.j(var63, 384, 384);
        Pair var94 = a.b(this.y0);
        Pair var95 = a.b(this.y0);
        boolean var96 = var95.first.equals(this.u0);
        if (var96 == null || var96 == 0) {
            // jump to target [offset 26]
        }
        array[idx] = var63;
        array[idx] = var63;
        array[idx] = var63;
        Pair var103 = Pair.create(this.u0, new Bitmap[3]);
        Pair var104 = a.c(this.y0, var103);
        this.x0 = 1;
        throw this.y0;
        Bitmap[] var107 = this.s();
        if (new MediaMetadataRetriever() == null || new MediaMetadataRetriever() == 0) {
            // jump to target [offset 5]
        }
        new MediaMetadataRetriever().release();
        return var107;
        Bitmap[] var113 = this.s();
        if (new MediaMetadataRetriever() == null || new MediaMetadataRetriever() == 0) {
            // jump to target [offset 16]
        }
        new MediaMetadataRetriever().release();
        Bitmap[] var118 = this.s();
        if (var113 == null || var113 == 0) {
            // jump to target [offset 5]
        }
        // ... (8 additional opcodes)
    }

    public void t(Bitmap[] p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 25]
        }
        if (this.x0 == null || this.x0 == 0) {
            // jump to target [offset 6]
        }
        this.w0.a();
        return;
        new IllegalArgumentException("got null bitmaps");
        this.w0.b(this.u0, new IllegalArgumentException("got null bitmaps"));
        return;
        this.w0.c(this.u0, this.u0[idx], this.u0[idx], this.u0[idx]);
        return;
    }
}
