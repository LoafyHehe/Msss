// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e7.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e7;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.net.NetworkInfo;
import ax.c7.f;
import java.util.List;

public class a {

    private static a f = null;
    private static int g = -1;
    private List a;
    private List b;
    private int c;
    private NetworkInfo$State d;
    private BroadcastReceiver e;

    private a() {
        new Object();
        new a$a(new Object());
        new Object().e = new a$a(new Object());
        new ArrayList();
        new Object().a = new ArrayList();
        new ArrayList();
        new Object().b = new ArrayList();
        return;
    }

    public static String d() {
        Enumeration var1 = NetworkInterface.getNetworkInterfaces();
        ArrayList var2 = Collections.list(var1);
        int var3 = var2.size();
        if (0 >= var3) {
            // jump to target [offset 65]
        }
        Object var7 = var2.get(0);
        String var8 = var7.getName();
        boolean var9 = var8.startsWith("eth");
        if (var9 != null && var9 != 0) {
            // jump to target [offset 3]
        }
        Enumeration var13 = var7.getInetAddresses();
        ArrayList var14 = Collections.list(var13);
        int var15 = var14.size();
        if (0 >= var15) {
            // jump to target [offset -36]
        }
        Object var19 = var14.get(0);
        boolean var20 = var19.isLoopbackAddress();
        if (var20 != null && var20 != 0) {
            // jump to target [offset -14]
        }
        String var24 = var19.getHostAddress();
        int var25 = var24.indexOf(58);
        if (var25 >= 0) {
            // jump to target [offset -26]
        }
        return var24;
        return 0;
    }

    public static a e(Context p0) {
        if (a.f != null && a.f != 0) {
            // jump to target [offset 5]
        }
        a.h(p0);
        return a.f;
    }

    public static byte[] f(Context p0) {
        Context var1 = p0.getApplicationContext();
        Object var2 = var1.getSystemService("wifi");
        if (var2 == null || var2 == 0) {
            // jump to target [offset 11]
        }
        WifiInfo var6 = var2.getConnectionInfo();
        int var7 = var6.getIpAddress();
        if (0 != null && 0 != 0) {
            // jump to target [offset 24]
        }
        boolean var11 = a.j(p0);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 18]
        }
        String var15 = a.d();
        if (var15 == null || var15 == 0) {
            // jump to target [offset 12]
        }
        InetAddress var19 = InetAddress.getByName(var15);
        byte[] var20 = var19.getAddress();
        return var20;
        ByteOrder var22 = ByteOrder.nativeOrder();
        boolean var23 = var22.equals(ByteOrder.LITTLE_ENDIAN);
        if (var23 == null || var23 == 0) {
            // jump to target [offset 6]
        }
        int var27 = Integer.reverseBytes(0);
        BigInteger var28 = BigInteger.valueOf(var27, ByteOrder.LITTLE_ENDIAN);
        byte[] var29 = var28.toByteArray();
        return var29;
    }

    public static void h(Context p0) {
        if (a.f != null && a.f != 0) {
            // jump to target [offset 12]
        }
        new a();
        a.f = new a();
        new a().g(p0);
        return;
    }

    public static boolean j(Context p0) {
        Object var1 = p0.getSystemService("connectivity");
        NetworkInfo var2 = var1.getActiveNetworkInfo();
        if (var2 == null || var2 == 0) {
            // jump to target [offset 18]
        }
        int var6 = var2.getType();
        if (var6 != 9) {
            // jump to target [offset 10]
        }
        boolean var10 = var2.isConnected();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void a(f p0) {
        boolean var1 = this.a.add(p0);
        return;
    }

    public NetworkInfo b(Context p0) {
        Object var1 = p0.getSystemService("connectivity");
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        NetworkInfo var6 = var1.getActiveNetworkInfo();
        return var6;
        return 0;
    }

    public int c() {
        return this.c;
    }

    public void g(Context p0) {
        Context var1 = p0.getApplicationContext();
        NetworkInfo var2 = this.b(p0);
        this.q(var2);
        new IntentFilter();
        new IntentFilter().addAction("android.net.wifi.WIFI_STATE_CHANGED");
        new IntentFilter().addAction("android.net.conn.CONNECTIVITY_CHANGE");
        Intent var7 = var1.registerReceiver(this.e, new IntentFilter());
        return;
        b var9 = c.h();
        b var10 = var9.f();
        b var11 = var10.b("CONNECTION MANAGER ERROR");
        b var12 = var11.l(new IntentFilter());
        var12.h();
        return;
    }

    public boolean i() {
        if (this.c == a.g) {
            // jump to target [offset 14]
        }
        if (this.d == NetworkInfo$State.CONNECTED) {
            // jump to target [offset 6]
        }
        if (this.d != NetworkInfo$State.CONNECTING) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean k() {
        int var1 = this.b.size();
        if (var1 <= 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean l(int p0) {
        if (this.c != p0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean m() {
        if (this.c != 1) {
            // jump to target [offset 9]
        }
        if (this.d != NetworkInfo$State.CONNECTED) {
            // jump to target [offset 3]
        }
        return 1;
        if (this.c != 9) {
            // jump to target [offset 9]
        }
        if (this.d != NetworkInfo$State.CONNECTED) {
            // jump to target [offset 3]
        }
        return 1;
        return 0;
    }

    public void n(Context p0) {
        int var1 = this.a.size();
        if (var1 <= 0) {
            // jump to target [offset 38]
        }
        this.b.clear();
        Iterator var6 = this.a.iterator();
        boolean var7 = var6.hasNext();
        if (var7 == null || var7 == 0) {
            // jump to target [offset 21]
        }
        Object var11 = var6.next();
        String var12 = var11.Y();
        boolean var13 = this.b.add(var12);
        var11.t();
        return;
    }

    public void o(f p0) {
        String var1 = p0.Y();
        this.p(var1);
        boolean var3 = this.a.remove(p0);
        return;
    }

    public void p(String p0) {
        boolean var1 = this.b.remove(p0);
        return;
    }

    public void q(NetworkInfo p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 10]
        }
        this.c = a.g;
        this.d = 0;
        return;
        int var7 = 0.getType();
        this.c = var7;
        NetworkInfo$State var9 = 0.getState();
        this.d = var9;
        return;
    }
}
