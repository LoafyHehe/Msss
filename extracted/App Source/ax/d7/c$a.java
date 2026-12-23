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
        super();
        return;
    }

    public void onReceive(Context p0, Intent p1) {
        String var1 = p1.getStringExtra("PLAYLIST_ID");
        if (var1 != null) {
            String var2 = c.a(this.a);
            boolean var3 = var1.equals(var2);
            if (var3) {
                boolean var4 = "temporary_playlist".equals(var1);
                if (var4) {
                } else {
                    String var5 = p1.getAction();
                    boolean var6 = "local.intent.action.LOCAL_PLAYLIST_SAVE".equals(var5);
                    if (var6) {
                        int var7 = p1.getIntExtra("current_position", 0);
                        String var8 = p1.getStringExtra("media_id");
                        if (var8 != null) {
                            Uri var9 = Uri.parse(var8);
                            boolean var10 = k.h(var9);
                            if (var10) {
                                d var11 = c.c(this.a);
                                String var12 = c.b(this.a);
                                var11.r(var1, var12, var8, var7);
                                return;
                            }
                        }
                        this.a.e();
                        return;
                    }
                    String var13 = p1.getAction();
                    boolean var14 = "local.intent.action.LOCAL_PLAYLIST_PLAYBACK_EVENT".equals(var13);
                    if (var14) {
                        int var15 = p1.getIntExtra("playback_event", 0);
                        if (var15 != 1) {
                            if (var15 != 2) {
                                if (var15 == 3) { break; }
                                d var16 = c.c(this.a);
                                var16.v(var1);
                                boolean var17 = g.d(var1);
                                if (!var17) { break; }
                                d var18 = c.c(this.a);
                                var18.t(true);
                                return;
                            }
                            d var19 = c.c(this.a);
                            var19.t(true);
                            return;
                        }
                        d var20 = c.c(this.a);
                        var20.t(false);
                        return;
                    }
                    String var21 = p1.getAction();
                    boolean var22 = "local.intent.action.LOCAL_PLAYLIST_CLEAR".equals(var21);
                    if (var22) {
                        this.a.e();
                    }
                }
            }
        }
        return;
    }
}
