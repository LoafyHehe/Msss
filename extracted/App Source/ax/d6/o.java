// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.d6.o (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.d6;

import android.content.Intent;
import android.content.IntentFilter;

public final class o extends f {

    public final Object a() {
        IntentFilter var1 = this.f();
        Intent var2 = this.b.registerReceiver(null, var1);
        if (var2 != null) {
            String var3 = var2.getAction();
            if (var3 == null) {
            } else {
                String var4 = var2.getAction();
                if (var4 != null) {
                    int var5 = var4.hashCode();
                    if (var5 != -1181163412) {
                        if (var5 != -730838620) {
                        } else {
                            boolean var6 = var4.equals("android.intent.action.DEVICE_STORAGE_OK");
                            if (var6) { break; }
                            boolean var7 = var4.equals("android.intent.action.DEVICE_STORAGE_LOW");
                        }
                    }
                }
            }
        }
        Boolean var8 = Boolean.valueOf(false);
        return var8;
    }

    public final IntentFilter f() {
        IntentFilter var1 = new IntentFilter();
        var1.addAction("android.intent.action.DEVICE_STORAGE_OK");
        var1.addAction("android.intent.action.DEVICE_STORAGE_LOW");
        return var1;
    }

    public final void g(Intent p0) {
        String var1 = p0.getAction();
        if (var1 == null) {
        } else {
            g var2 = g.e();
            StringBuilder var3 = new StringBuilder("Received ");
            String var4 = p0.getAction();
            var3.append(var4);
            String var5 = var3.toString();
            var2.a(p.a, var5);
            String var6 = p0.getAction();
            if (var6 != null) {
                int var7 = var6.hashCode();
                if (var7 != -1181163412) {
                    if (var7 != -730838620) {
                    } else {
                        boolean var8 = var6.equals("android.intent.action.DEVICE_STORAGE_OK");
                        if (!var8) {
                        } else {
                            this.c(Boolean.TRUE);
                            return;
                            boolean var9 = var6.equals("android.intent.action.DEVICE_STORAGE_LOW");
                            if (!var9) {
                            } else {
                                this.c(Boolean.FALSE);
                            }
                        }
                    }
                }
            }
        }
        return;
    }
}
