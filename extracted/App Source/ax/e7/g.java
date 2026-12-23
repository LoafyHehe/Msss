// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e7.g (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e7;

import android.content.Context;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import java.util.ArrayList;

public class g {

    private final WifiManager a;
    private Context b;

    public g(Context p0) {
        new Object();
        Context var2 = p0.getApplicationContext();
        new Object().b = var2;
        Object var4 = var2.getSystemService("wifi");
        new Object().a = var4;
        return;
    }

    public static f a(int p0) {
        if (p0 >= 0) {
            // jump to target [offset 5]
        }
        return f.n0;
        if (f.n0 < 10) {
            // jump to target [offset 4]
        }
        Object[] var8 = f.class.getEnumConstants();
        return var8[idx];
        return f.n0;
    }

    private String c() {
        Enumeration var1 = NetworkInterface.getNetworkInterfaces();
        boolean var2 = var1.hasMoreElements();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 77]
        }
        Object var6 = var1.nextElement();
        boolean var7 = var6.isLoopback();
        if (var7 != null && var7 != 0) {
            // jump to target [offset -16]
        }
        boolean var11 = var6.isUp();
        if (var11 == null || var11 == 0) {
            // jump to target [offset -22]
        }
        Enumeration var15 = var6.getInetAddresses();
        boolean var16 = var15.hasMoreElements();
        if (var16 == null || var16 == 0) {
            // jump to target [offset -32]
        }
        Object var20 = var15.nextElement();
        boolean var21 = var20.isSiteLocalAddress();
        if (var21 == null || var21 == 0) {
            // jump to target [offset -16]
        }
        String var25 = var20.getHostAddress();
        if (var25 == null || var25 == 0) {
            // jump to target [offset -22]
        }
        boolean var29 = var25.startsWith("192.168.43.");
        if (var29 == null || var29 == 0) {
            // jump to target [offset 3]
        }
        return var25;
        if (0 != null && 0 != 0) {
            // jump to target [offset 11]
        }
        new ArrayList();
        boolean var38 = new ArrayList().add(var25);
        var1.printStackTrace();
        if (0 == null || 0 == 0) {
            // jump to target [offset 18]
        }
        String var43 = this.e(0, "192.168.");
        if (var43 == null || var43 == 0) {
            // jump to target [offset 3]
        }
        return var43;
        String var48 = this.d(0);
        if (var48 == null || var48 == 0) {
            // jump to target [offset 3]
        }
        return var48;
        return 0;
    }

    private String d(ArrayList p0) {
        int var1 = p0.size();
        if (0 >= var1) {
            // jump to target [offset 29]
        }
        Object var5 = p0.get(0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset -10]
        }
        boolean var9 = var5.contains(":");
        if (var9 != null && var9 != 0) {
            // jump to target [offset -18]
        }
        boolean var13 = var5.contains(".");
        if (var13 == null || var13 == 0) {
            // jump to target [offset -26]
        }
        return var5;
        return 0;
    }

    private String e(ArrayList p0, String p1) {
        int var1 = p0.size();
        if (0 >= var1) {
            // jump to target [offset 19]
        }
        Object var5 = p0.get(0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset -10]
        }
        boolean var9 = var5.startsWith(p1);
        if (var9 == null || var9 == 0) {
            // jump to target [offset -16]
        }
        return var5;
        return 0;
    }

    private boolean h() {
        String var1 = this.c();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public String b() {
        boolean var1 = t.r();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 9]
        }
        String var5 = this.c();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 3]
        }
        return var5;
        return "192.168.43.1";
    }

    public WifiConfiguration f() {
        Class var1 = this.a.getClass();
        Method var2 = var1.getMethod("getWifiApConfiguration", 0);
        Object var3 = var2.invoke(this.a, 0);
        return var3;
        Class var5 = this.getClass();
        String var6 = var5.toString();
        int var7 = Log.e(var6, "", var3);
        return 0;
    }

    public f g() {
        boolean var1 = t.P();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 14]
        }
        boolean var5 = this.h();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 5]
        }
        return f.Z;
        return f.n0;
        Class var11 = this.a.getClass();
        Method var12 = var11.getMethod("getWifiApState", 0);
        Object var13 = var12.invoke(this.a, 0);
        int var14 = var13.intValue();
        if (var14 < 10) {
            // jump to target [offset 4]
        }
        Object[] var18 = f.class.getEnumConstants();
        return var18[idx];
        Class var20 = this.getClass();
        String var21 = var20.toString();
        int var22 = Log.e(var21, "", var18[idx]);
        return f.n0;
    }
}
