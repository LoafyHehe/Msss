// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d7.c$a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d7;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

class c$a extends BroadcastReceiver {

    final c a;

    public c$a(c p0) {
        this.a = p0;
        new BroadcastReceiver();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        String var1 = p1.getStringExtra("PLAYLIST_ID");
        if (var1 == null || var1 == 0) {
            // jump to target [offset 173]
        }
        String var5 = c.a(this.a);
        boolean var6 = var1.equals(var5);
        if (var6 == null || var6 == 0) {
            // jump to target [offset 161]
        }
        boolean var10 = "temporary_playlist".equals(var1);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 4]
        }
        String var14 = p1.getAction();
        boolean var15 = "local.intent.action.LOCAL_PLAYLIST_SAVE".equals(var14);
        if (var15 == null || var15 == 0) {
            // jump to target [offset 48]
        }
        int var19 = p1.getIntExtra("current_position", 0);
        String var20 = p1.getStringExtra("media_id");
        if (var20 == null || var20 == 0) {
            // jump to target [offset 28]
        }
        Uri var24 = Uri.parse(var20);
        boolean var25 = k.h(var24);
        if (var25 == null || var25 == 0) {
            // jump to target [offset 18]
        }
        d var29 = c.c(this.a);
        String var30 = c.b(this.a);
        var29.r(var1, var30, var20, var19);
        return;
        this.a.e();
        return;
        String var35 = var20.getAction();
        boolean var36 = "local.intent.action.LOCAL_PLAYLIST_PLAYBACK_EVENT".equals(var35);
        if (var36 == null || var36 == 0) {
            // jump to target [offset 63]
        }
        int var40 = var20.getIntExtra("playback_event", var29);
        if (var40 == 1) {
            // jump to target [offset 44]
        }
        if (var40 == 2) {
            // jump to target [offset 31]
        }
        if (var40 == 3) {
            // jump to target [offset 3]
        }
        d var50 = c.c(this.a);
        var50.v(this.a);
        boolean var52 = g.d(this.a);
        if (var52 == null || var52 == 0) {
            // jump to target [offset 49]
        }
        d var56 = c.c(this.a);
        var56.t(1);
        return;
        d var59 = c.c(this.a);
        var59.t(1);
        return;
        d var62 = c.c(this.a);
        var62.t(3);
        return;
        String var65 = var50.getAction();
        boolean var66 = "local.intent.action.LOCAL_PLAYLIST_CLEAR".equals(var65);
        if (var66 == null || var66 == 0) {
            // jump to target [offset 7]
        }
        this.a.e();
        return;
    }
}
