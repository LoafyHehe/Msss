// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.content.Context;
import android.net.Uri;
import android.support.v4.media.MediaMetadataCompat;
import ax.ma.e;
import java.util.concurrent.Callable;

public final class e implements e {

    private final x a;
    private final String b;
    private final Uri c;
    private final Callable d;

    public e(x p0, Uri p1) {
        Object var1 = Objects.requireNonNull(p1);
        this(p0, p1, 0);
        return;
    }

    private e(x p0, Uri p1, Callable p2) {
        super();
        this.a = p0;
        String var3 = p0.f.toString();
        this.b = var3;
        this.c = p1;
        this.d = p2;
        return;
    }

    public e(x p0, Callable p1) {
        Object var1 = Objects.requireNonNull(p1);
        this(p0, 0, p1);
        return;
    }

    public String a() {
        return this.b;
    }

    public Uri b(Context p0, Uri p1) {
        String var1 = p1.getScheme();
        boolean var2 = "http".equals(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 101]
        }
        String var6 = p1.getHost();
        boolean var7 = "127.0.0.1".equals(var6);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 3]
        }
        String var11 = p1.getPath();
        StringBuilder var12 = new StringBuilder("/");
        i var13 = this.a.f.c();
        String var14 = var13.A();
        StringBuilder var15 = var12.append(var14);
        StringBuilder var16 = var12.append("/");
        String var17 = var12.toString();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 53]
        }
        boolean var21 = var11.startsWith(var17);
        if (var21 != null && var21 != 0) {
            // jump to target [offset 3]
        }
        b var25 = b.i(p0);
        int var26 = var25.j();
        if (var26 <= 0) {
            // jump to target [offset 36]
        }
        int var30 = p1.getPort();
        if (var26 != var30) {
            // jump to target [offset 3]
        }
        Uri$Builder var34 = p1.buildUpon();
        StringBuilder var35 = new StringBuilder("127.0.0.1:");
        StringBuilder var36 = var35.append(var26);
        String var37 = var35.toString();
        Uri$Builder var38 = var34.encodedAuthority(var37);
        Uri var39 = var38.build();
        return var39;
        return var34;
    }

    public Uri c() {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 3]
        }
        return this.c;
        Object var5 = this.d.call();
        return var5;
    }

    public MediaMetadataCompat m() {
        MediaMetadataCompat$b var1 = new MediaMetadataCompat$b();
        MediaMetadataCompat$b var2 = var1.d("android.media.metadata.MEDIA_ID", this.b);
        if (this.a.b == null || this.a.b == 0) {
            // jump to target [offset 7]
        }
        MediaMetadataCompat$b var6 = var1.d("android.media.metadata.TITLE", this.a.b);
        if (r5 == null || r5 == 0) {
            // jump to target [offset 7]
        }
        MediaMetadataCompat$b var10 = var1.c("android.media.metadata.DURATION", this.a.c, "android.media.metadata.TITLE");
        if (this.c == null || this.c == 0) {
            // jump to target [offset 11]
        }
        String var14 = this.c.toString();
        MediaMetadataCompat$b var15 = var1.d("__SOURCE__", var14);
        MediaMetadataCompat var16 = var1.a();
        return var16;
    }
}
