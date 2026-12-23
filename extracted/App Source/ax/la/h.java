// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.la.h (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.la;

import android.content.Context;
import android.content.Intent;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;

public class h {

    private static int a(Context p0) {
        new ActivityManager$RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(new ActivityManager$RunningAppProcessInfo());
        return new ActivityManager$RunningAppProcessInfo().importance;
    }

    public static MediaDescriptionCompat b(MediaMetadataCompat p0) {
        MediaDescriptionCompat var1 = p0.e();
        return var1;
        new MediaDescriptionCompat$d();
        CharSequence var4 = var1.k("android.media.metadata.DISPLAY_TITLE");
        boolean var5 = TextUtils.isEmpty(var4);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 11]
        }
        CharSequence var9 = var1.k("android.media.metadata.TITLE");
        MediaDescriptionCompat$d var10 = new MediaDescriptionCompat$d().i(var9);
        b var11 = c.h();
        b var12 = var11.f();
        b var13 = var12.d("METADATA COULD NOT READ BITMAP 1");
        b var14 = var13.l(r0);
        var14.h();
        MediaDescriptionCompat$d var16 = new MediaDescriptionCompat$d().i("----");
        b var17 = c.h();
        b var18 = var17.f();
        b var19 = var18.d("METADATA COULD NOT READ BITMAP 2");
        b var20 = var19.l(var14);
        var20.h();
        MediaDescriptionCompat var22 = new MediaDescriptionCompat$d().a();
        return var22;
    }

    public static void c(Context p0, Intent p1) {
        if (Build$VERSION.SDK_INT < 26) {
            // jump to target [offset 24]
        }
        int var4 = h.a(p0);
        if (var4 > 200) {
            // jump to target [offset 6]
        }
        ComponentName var8 = p0.startService(p1);
        return;
        Intent var10 = p1.putExtra("START_FOREGROUND", 1);
        b.f(p0, p1);
        return;
        ComponentName var13 = p0.startService(p1);
        return;
    }

    public static void d(Context p0, Intent p1) {
        boolean var1 = b.a();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 57]
        }
        Intent var5 = p1.putExtra("START_FOREGROUND", 1);
        b.f(p0, p1);
        return;
        b var8 = c.h();
        b var9 = var8.f();
        b var10 = var9.b("START FOREGROUND SERVICE ANDROID 12 MUSIC");
        b var11 = var10.l(p1);
        new StringBuilder("importance:");
        int var13 = h.a(p0);
        StringBuilder var14 = new StringBuilder("importance:").append(var13);
        String var15 = new StringBuilder("importance:").toString();
        b var16 = var11.g(var15);
        var16.h();
        throw p1;
        h.c(var16, p1);
        return;
    }
}
