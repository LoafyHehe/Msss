// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.il.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.il;

import android.content.Context;
import android.net.Uri;
import java.io.InputStream;
import java.net.HttpURLConnection;

public class a implements b {

    protected final Context a;
    protected final int b;
    protected final int c;

    public a(Context p0) {
        new a(p0, 5000, 20000);
        return;
    }

    public a(Context p0, int p1, int p2) {
        new Object();
        Context var2 = p0.getApplicationContext();
        new Object().a = var2;
        new Object().b = p1;
        new Object().c = p2;
        return;
    }

    private InputStream j(String p0) {
        Bitmap var1 = ThumbnailUtils.createVideoThumbnail(p0, 2);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 23]
        }
        new ByteArrayOutputStream();
        boolean var6 = var1.compress(Bitmap$CompressFormat.PNG, 0, new ByteArrayOutputStream());
        byte[] var7 = new ByteArrayOutputStream().toByteArray();
        new ByteArrayInputStream(var7);
        return new ByteArrayInputStream(var7);
        return 0;
    }

    private boolean k(Uri p0) {
        ContentResolver var1 = this.a.getContentResolver();
        String var2 = var1.getType(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 12]
        }
        boolean var6 = var2.startsWith("video/");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private boolean l(String p0) {
        String var1 = Uri.encode(p0);
        String var2 = MimeTypeMap.getFileExtensionFromUrl(var1);
        MimeTypeMap var3 = MimeTypeMap.getSingleton();
        String var4 = var3.getMimeTypeFromExtension(var2);
        if (var4 == null || var4 == 0) {
            // jump to target [offset 12]
        }
        boolean var8 = var4.startsWith("video/");
        if (var8 == null || var8 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public InputStream a(String p0, Object p1) {
        b$a var1 = b$a.h(p0);
        int var2 = var1.ordinal();
        InputStream var3 = this.i(p0, p1);
        return var3;
        InputStream var5 = this.f(var3, p1);
        return var5;
        InputStream var7 = this.d(var5, p1);
        return var7;
        InputStream var9 = this.e(var7, p1);
        return var9;
        InputStream var11 = this.g(var9, p1);
        return var11;
        InputStream var13 = this.h(var11, p1);
        return var13;
    }

    public HttpURLConnection b(String p0, Object p1) {
        String var1 = Uri.encode(p0, "@#&=*+-_.,:!?()/~'%");
        new URL(var1);
        URLConnection var3 = new URL(var1).openConnection();
        var3.setConnectTimeout(this.b);
        var3.setReadTimeout(this.c);
        return var3;
    }

    public InputStream c(Uri p0) {
        ContentResolver var1 = this.a.getContentResolver();
        InputStream var2 = ContactsContract$Contacts.openContactPhotoInputStream(var1, p0, 1);
        return var2;
    }

    public InputStream d(String p0, Object p1) {
        String var1 = b$a.p0.g(p0);
        AssetManager var2 = this.a.getAssets();
        InputStream var3 = var2.open(var1);
        return var3;
    }

    public InputStream e(String p0, Object p1) {
        ContentResolver var1 = this.a.getContentResolver();
        Uri var2 = Uri.parse(p0);
        boolean var3 = this.k(var2);
        if (var3 == null || var3 == 0) {
            // jump to target [offset 43]
        }
        String var7 = var2.getLastPathSegment();
        Long var8 = Long.valueOf(var7);
        long var9 = var8.longValue();
        Bitmap var10 = MediaStore$Video$Thumbnails.getThumbnail(var1, var9, r2, 1, 0);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 36]
        }
        new ByteArrayOutputStream();
        boolean var15 = var10.compress(Bitmap$CompressFormat.PNG, 0, new ByteArrayOutputStream());
        byte[] var16 = new ByteArrayOutputStream().toByteArray();
        new ByteArrayInputStream(var16);
        return new ByteArrayInputStream(var16);
        boolean var19 = new ByteArrayInputStream(var16).startsWith("content://com.android.contacts/");
        if (var19 == null || var19 == 0) {
            // jump to target [offset 7]
        }
        InputStream var23 = this.c(Bitmap$CompressFormat.PNG);
        return var23;
        InputStream var25 = var16.openInputStream(Bitmap$CompressFormat.PNG);
        return var25;
    }

    public InputStream f(String p0, Object p1) {
        String var1 = b$a.q0.g(p0);
        int var2 = Integer.parseInt(var1);
        Resources var3 = this.a.getResources();
        InputStream var4 = var3.openRawResource(var2);
        return var4;
    }

    public InputStream g(String p0, Object p1) {
        String var1 = b$a.n0.g(p0);
        boolean var2 = this.l(p0);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 7]
        }
        InputStream var6 = this.j(var1);
        return var6;
        new FileInputStream(var1);
        new BufferedInputStream(new FileInputStream(var1), 32768);
        new File(var1);
        long var11 = new File(var1).length();
        new a(new BufferedInputStream(new FileInputStream(var1), 32768), var1);
        return new a(new BufferedInputStream(new FileInputStream(var1), 32768), var1);
    }

    public InputStream h(String p0, Object p1) {
        HttpURLConnection var1 = this.b(p0, p1);
        int var2 = var1.getResponseCode();
        if (var2 != 3) {
            // jump to target [offset 18]
        }
        if (0 >= 5) {
            // jump to target [offset 15]
        }
        String var9 = var1.getHeaderField("Location");
        HttpURLConnection var10 = this.b(var9, p1);
        InputStream var11 = var10.getInputStream();
        boolean var12 = this.m(var10);
        if (var12 == null || var12 == 0) {
            // jump to target [offset 20]
        }
        new BufferedInputStream(var11, 32768);
        int var17 = var10.getContentLength();
        new a(new BufferedInputStream(var11, 32768), var17);
        return new a(new BufferedInputStream(var11, 32768), var17);
        c.a(var11);
        int var21 = var17.getResponseCode();
        g.g(var21, "Image request failed with response code ");
        return 0;
        InputStream var24 = 0.getErrorStream();
        c.c(var24);
        throw "Image request failed with response code ";
    }

    public InputStream i(String p0, Object p1) {
        String var1 = e.b("UIL doesn't support scheme(protocol) by default [", p0, "]. You should implement this support yourself (BaseImageDownloader.getStreamFromOtherSource(...))");
        new UnsupportedOperationException(var1);
        throw new UnsupportedOperationException(var1);
    }

    public boolean m(HttpURLConnection p0) {
        int var1 = p0.getResponseCode();
        if (var1 != 200) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
