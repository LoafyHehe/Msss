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
        super();
        return;
    }

    public final void run() {
        Uri var1 = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps");
        Uri$Builder var2 = var1.buildUpon();
        Set var3 = this.q.keySet();
        Iterator var4 = var3.iterator();
        boolean var5 = var4.hasNext();
        if (var5) {
            Object var6 = var4.next();
            Object var7 = this.q.get(var6);
            Uri$Builder var8 = var2.appendQueryParameter(var6, var7);
            continue;
        }
        Uri var9 = var2.build();
        String var10 = var9.toString();
        URL var11 = new URL(var10);
        URLConnection var12 = var11.openConnection();
        int var13 = var12.getResponseCode();
        if (var13 >= 200) {
            if (var13 < 300) { break; }
        }
        String var14 = String.valueOf(var10);
        int var15 = var14.length();
        StringBuilder var16 = new StringBuilder((var15 + var15));
        var16.append("Received non-success response code ");
        var16.append(var13);
        var16.append(" from pinging URL: ");
        var16.append(var10);
        String var17 = var16.toString();
        int var18 = Log.w("HttpUrlPinger", var17);
        var12.disconnect();
        return;
        var22.disconnect();
        throw var23;
        throw var19;
        String var24 = var20.getMessage();
        String var25 = String.valueOf(var19);
        int var26 = var25.length();
        String var27 = String.valueOf(var24);
        int var28 = var27.length();
        StringBuilder var29 = new StringBuilder((var28 + (var26 + var26)));
        var29.append("Error while pinging URL: ");
        var29.append(var19);
        var29.append(". ");
        var29.append(var24);
        String var30 = var29.toString();
        int var31 = Log.w("HttpUrlPinger", var30, var20);
        String var32 = var22.getMessage();
        String var33 = String.valueOf(var19);
        int var34 = var33.length();
        String var35 = String.valueOf(var32);
        int var36 = var35.length();
        StringBuilder var37 = new StringBuilder((var36 + (var34 + var34)));
        var37.append("Error while parsing ping URL: ");
        var37.append(var19);
        var37.append(". ");
        var37.append(var32);
        String var38 = var37.toString();
        int var39 = Log.w("HttpUrlPinger", var38, var22);
        return;
    }
}
