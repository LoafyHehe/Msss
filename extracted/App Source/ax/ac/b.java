// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ac.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ac;

import java.util.HashMap;

public final class b extends Thread {

    public final HashMap q;

    public b(HashMap p0) {
        this.q = p0;
        new Thread();
        return;
    }

    public final void run() {
        Uri var1 = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps");
        Uri$Builder var2 = var1.buildUpon();
        Set var3 = this.q.keySet();
        Iterator var4 = var3.iterator();
        boolean var5 = var4.hasNext();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 18]
        }
        Object var9 = var4.next();
        Object var10 = this.q.get(var9);
        Uri$Builder var11 = var2.appendQueryParameter(var9, var10);
        Uri var12 = var2.build();
        String var13 = var12.toString();
        new URL(var13);
        URLConnection var15 = new URL(var13).openConnection();
        int var16 = var15.getResponseCode();
        if (var16 < 200) {
            // jump to target [offset 6]
        }
        if (var16 < 300) {
            // jump to target [offset 40]
        }
        String var23 = String.valueOf(var13);
        int var24 = var23.length();
        new StringBuilder(var24);
        StringBuilder var26 = new StringBuilder(var24).append("Received non-success response code ");
        StringBuilder var27 = new StringBuilder(var24).append(var16);
        StringBuilder var28 = new StringBuilder(var24).append(" from pinging URL: ");
        StringBuilder var29 = new StringBuilder(var24).append(var13);
        String var30 = new StringBuilder(var24).toString();
        int var31 = Log.w("HttpUrlPinger", var30);
        var15.disconnect();
        return;
        var15.disconnect();
        throw var30;
        throw var13;
        String var37 = var15.getMessage();
        String var38 = String.valueOf(var13);
        int var39 = var38.length();
        String var40 = String.valueOf(var37);
        int var41 = var40.length();
        new StringBuilder(var41);
        StringBuilder var43 = new StringBuilder(var41).append("Error while pinging URL: ");
        StringBuilder var44 = new StringBuilder(var41).append(var13);
        StringBuilder var45 = new StringBuilder(var41).append(". ");
        StringBuilder var46 = new StringBuilder(var41).append(var37);
        String var47 = new StringBuilder(var41).toString();
        int var48 = Log.w("HttpUrlPinger", var47, var15);
        String var49 = var15.getMessage();
        String var50 = String.valueOf(var47);
        int var51 = var50.length();
        String var52 = String.valueOf(var49);
        int var53 = var52.length();
        new StringBuilder(var53);
        StringBuilder var55 = new StringBuilder(var53).append("Error while parsing ping URL: ");
        StringBuilder var56 = new StringBuilder(var53).append(var47);
        StringBuilder var57 = new StringBuilder(var53).append(". ");
        StringBuilder var58 = new StringBuilder(var53).append(var49);
        String var59 = new StringBuilder(var53).toString();
        int var60 = Log.w("HttpUrlPinger", var59, var15);
        return;
    }
}
