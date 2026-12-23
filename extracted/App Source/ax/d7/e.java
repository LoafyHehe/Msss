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
        this(p0, p1, null);
        return;
    }

    private e(x p0, Uri p1, Callable p2) {
        super();
        this.a = p0;
        String var1 = p0.f.toString();
        this.b = var1;
        this.c = p1;
        this.d = p2;
        return;
    }

    public e(x p0, Callable p1) {
        Object var1 = Objects.requireNonNull(p1);
        this(p0, null, p1);
        return;
    }

    public String a() {
        return this.b;
    }

    public Uri b(Context p0, Uri p1) {
        String var1 = p1.getScheme();
        boolean var2 = "http".equals(var1);
        if (var2) {
            String var3 = p1.getHost();
            boolean var4 = "127.0.0.1".equals(var3);
            if (!var4) {
            } else {
                String var5 = p1.getPath();
                StringBuilder var6 = new StringBuilder("/");
                i var7 = this.a.f.c();
                String var8 = var7.A();
                var6.append(var8);
                var6.append("/");
                String var9 = var6.toString();
                if (var5 != null) {
                    boolean var10 = var5.startsWith(var9);
                    if (!var10) {
                    } else {
                        b var11 = b.i(p0);
                        int var12 = var11.j();
                        if (var12 > 0) {
                            int var13 = p1.getPort();
                            if (var12 == var13) {
                            } else {
                                Uri$Builder var14 = p1.buildUpon();
                                StringBuilder var15 = new StringBuilder("127.0.0.1:");
                                var15.append(var12);
                                String var16 = var15.toString();
                                Uri$Builder var17 = var14.encodedAuthority(var16);
                                Uri var18 = var17.build();
                                return var18;
                            }
                        }
                    }
                }
            }
        }
        return p1;
    }

    public Uri c() {
        if (this.c != null) {
            return this.c;
        }
        Object var1 = this.d.call();
        return var1;
    }

    public MediaMetadataCompat m() {
        MediaMetadataCompat$b var1 = new MediaMetadataCompat$b();
        MediaMetadataCompat$b var2 = var1.d("android.media.metadata.MEDIA_ID", this.b);
        if (this.a.b != null) {
            MediaMetadataCompat$b var3 = var1.d("android.media.metadata.TITLE", this.a.b);
        }
        if (r5 != 0) {
            MediaMetadataCompat$b var4 = var1.c("android.media.metadata.DURATION", this.a.c, "android.media.metadata.TITLE");
        }
        if (this.c != null) {
            String var5 = this.c.toString();
            MediaMetadataCompat$b var6 = var1.d("__SOURCE__", var5);
        }
        MediaMetadataCompat var7 = var1.a();
        return var7;
    }
}
