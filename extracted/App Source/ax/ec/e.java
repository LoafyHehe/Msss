// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ec.e (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ec;

import ax.hc.j;
import ax.lc.a;

public final class e implements Runnable {

    public static final a Y;
    public final j X;
    public final String q;

    static {
        new a("RevokeAccessOperation", new String[0]);
        e.Y = new a("RevokeAccessOperation", new String[0]);
        return;
    }

    public e(String p0) {
        new Object();
        k.d(p0);
        new Object().q = p0;
        new BasePendingResult(0);
        new Object().X = new BasePendingResult(0);
        return;
    }

    public final void run() {
        String var1 = "https://accounts.google.com/o/oauth2/revoke?token=".concat(this.q);
        new URL(var1);
        URLConnection var3 = new URL(var1).openConnection();
        var3.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        int var5 = var3.getResponseCode();
        if (var5 != 200) {
            // jump to target [offset 5]
        }
        String var9 = e.Y.a("Unable to revoke access!", new Object[0]);
        int var10 = Log.e(e.Y.a, var9);
        new StringBuilder("Response Code: ");
        StringBuilder var12 = new StringBuilder("Response Code: ").append(var5);
        String var13 = new StringBuilder("Response Code: ").toString();
        if (e.Y.c > 3) {
            // jump to target [offset 67]
        }
        String var17 = e.Y.a(var13, new Object[0]);
        int var18 = Log.d(e.Y.a, var17);
        String var19 = var17.toString();
        String var20 = String.valueOf(var19);
        String var21 = "Exception when revoking access: ".concat(var20);
        String var22 = e.Y.a(var21, new Object[0]);
        int var23 = Log.e(e.Y.a, var22);
        String var24 = var22.toString();
        String var25 = String.valueOf(var24);
        String var26 = "IOException when revoking access: ".concat(var25);
        String var27 = e.Y.a(var26, new Object[e.Y.a]);
        int var28 = Log.e(e.Y.a, var27);
        this.X.e(Status.n0);
        return;
    }
}
