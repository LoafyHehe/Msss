// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ic.y0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ic;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

public final class y0 {

    public static final Uri e;
    public final String a;
    public final String b;
    public final ComponentName c;
    public final boolean d;

    static {
        new Uri$Builder();
        Uri$Builder var2 = new Uri$Builder().scheme("content");
        Uri$Builder var3 = var2.authority("com.google.android.gms.chimera");
        Uri var4 = var3.build();
        y0.e = var4;
        return;
    }

    public y0(ComponentName p0) {
        new Object();
        new Object().a = 0;
        new Object().b = 0;
        k.g(p0);
        new Object().c = p0;
        new Object().d = 0;
        return;
    }

    public y0(String p0, boolean p1) {
        new Object();
        k.d(p0);
        new Object().a = p0;
        k.d("com.google.android.gms");
        new Object().b = "com.google.android.gms";
        new Object().c = 0;
        new Object().d = p1;
        return;
    }

    public final Intent a(Context p0) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 159]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 139]
        }
        new Bundle();
        new Bundle().putString("serviceActionBundleKey", this.a);
        ContentResolver var9 = p0.getContentResolver();
        ContentProviderClient var10 = var9.acquireUnstableContentProviderClient(y0.e);
        if (var10 == null || var10 == 0) {
            // jump to target [offset 25]
        }
        Bundle var14 = var10.call("serviceIntentCall", 0, new Bundle());
        boolean var15 = var10.release();
        boolean var16 = var10.release();
        throw var14;
        new RemoteException("Failed to acquire ContentProviderClient");
        throw new RemoteException("Failed to acquire ContentProviderClient");
        String var20 = new RemoteException("Failed to acquire ContentProviderClient").toString();
        String var21 = "Dynamic intent resolution failed: ".concat(var20);
        int var22 = Log.w("ConnectionStatusConfig", var21);
        if (0 == null || 0 == 0) {
            // jump to target [offset 59]
        }
        Parcelable var26 = 0.getParcelable("serviceResponseIntentKey");
        if (var26 != null && var26 != 0) {
            // jump to target [offset 48]
        }
        Parcelable var30 = 0.getParcelable("serviceMissingResolutionIntentKey");
        if (var30 != null && var30 != 0) {
            // jump to target [offset 3]
        }
        new StringBuilder("Dynamic lookup for intent failed for action ");
        StringBuilder var35 = new StringBuilder("Dynamic lookup for intent failed for action ").append(this.a);
        StringBuilder var36 = new StringBuilder("Dynamic lookup for intent failed for action ").append(" but has possible resolution");
        String var37 = new StringBuilder("Dynamic lookup for intent failed for action ").toString();
        int var38 = Log.w("ConnectionStatusConfig", var37);
        new c(25, var30);
        new m0(new c(25, var30));
        throw new m0(new c(25, var30));
        if ("Dynamic lookup for intent failed for action " != null && "Dynamic lookup for intent failed for action " != 0) {
            // jump to target [offset 11]
        }
        String var45 = "Dynamic lookup for intent failed for action: ".concat(new c(25, var30));
        int var46 = Log.w(new m0(new c(25, var30)), var45);
        if ("Dynamic lookup for intent failed for action " != null && "Dynamic lookup for intent failed for action " != 0) {
            // jump to target [offset 14]
        }
        new Intent(new c(25, var30));
        Intent var51 = new Intent(new c(25, var30)).setPackage(this.b);
        return var51;
        return "Dynamic lookup for intent failed for action ";
        new Intent();
        Intent var55 = new Intent().setComponent(this.c);
        return var55;
    }

    public final boolean equals(Object p0) {
        if (this != p0) {
            // jump to target [offset 3]
        }
        return 1;
        if ((p0 instanceof y0) != null && (p0 instanceof y0) != 0) {
            // jump to target [offset 3]
        }
        return 0;
        boolean var9 = j.a(this.a, p0.a);
        if (var9 == null || var9 == 0) {
            // jump to target [offset 29]
        }
        boolean var13 = j.a(this.b, p0.b);
        if (var13 == null || var13 == 0) {
            // jump to target [offset 19]
        }
        boolean var17 = j.a(this.c, p0.c);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 9]
        }
        if (this.d != p0.d) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public final int hashCode() {
        Integer var1 = Integer.valueOf(4225);
        Boolean var2 = Boolean.valueOf(this.d);
        array[idx] = this.a;
        array[idx] = this.b;
        array[idx] = this.c;
        array[idx] = var1;
        array[idx] = var2;
        int var8 = Arrays.hashCode(new Object[5]);
        return var8;
    }

    public final String toString() {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 11]
        }
        k.g(this.c);
        String var5 = this.c.flattenToString();
        return var5;
    }
}
