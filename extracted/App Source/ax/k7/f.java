// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.k7.f (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.k7;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.Handler;
import java.net.InetAddress;
import java.util.concurrent.Executor;
import java.util.logging.Logger;

public class f {

    private static Logger l;
    private static int m;
    private static String n;
    private static int o;
    private Context a;
    private NsdManager b;
    private NsdManager$RegistrationListener c;
    private NsdManager$DiscoveryListener d;
    private f$h e;
    private f$j f;
    private InetAddress g;
    private String h;
    private Handler i;
    private Executor j;
    private ConcurrentHashMap k;

    static {
        Logger var1 = Logger.getLogger("FileManager.TransferServiceDiscovery");
        f.l = var1;
        return;
    }

    public f(Context p0) {
        new Object();
        new Object().e = f$h.q;
        new Object().a = p0;
        Looper var4 = Looper.getMainLooper();
        new Handler(var4);
        new Object().i = new Handler(var4);
        new f$a(new Object());
        new Object().j = new f$a(new Object());
        new ConcurrentHashMap();
        new Object().k = new ConcurrentHashMap();
        Object var11 = p0.getSystemService("servicediscovery");
        new Object().b = var11;
        return;
    }

    private void B(NsdServiceInfo p0, NsdManager$DiscoveryListener p1, f$i p2) {
        String var1 = p0.getServiceName();
        boolean var2 = this.k.containsKey(var1);
        if (var2 == null || var2 == 0) {
            // jump to target [offset 3]
        }
        new f$e(this, var1, p1, p0, p2);
        Object var7 = this.k.put(var1, new f$e(this, var1, p1, p0, p2));
        this.b.registerServiceInfoCallback(p0, this.j, new f$e(this, var1, p1, p0, p2));
        return;
        Object var10 = this.k.remove(var1);
        boolean var11 = this.w(p1);
        if (var11 == null || var11 == 0) {
            // jump to target [offset 5]
        }
        this.D(p0, p1, p2);
        return;
    }

    private void C(String p0, Object p1) {
        Object var1 = this.k.get(p0);
        if (var1 != p1) {
            // jump to target [offset 7]
        }
        Object var5 = this.k.remove(p0);
        return;
    }

    private void D(NsdServiceInfo p0, NsdManager$DiscoveryListener p1, f$i p2) {
        new f$f(this, p1, p2);
        this.b.resolveService(p0, new f$f(this, p1, p2));
        return;
    }

    private void E(NsdServiceInfo p0, InetAddress p1) {
        boolean var1 = t.s1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 10]
        }
        List var5 = Collections.singletonList(p1);
        p0.setHostAddresses(var5);
        return;
        p0.setHost(var5);
        return;
    }

    private void G(NsdManager$DiscoveryListener p0) {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 31]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        this.b.stopServiceDiscovery(p0);
        return;
        f.l.severe("DISCOVERY NOT STOPPED 2");
        this.t(p0);
        f.l.severe("DISCOVERY NOT STOPPED 1");
        this.t(p0);
        return;
        this.t(p0);
        return;
    }

    private void I() {
        boolean var1 = this.k.isEmpty();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 3]
        }
        Collection var5 = this.k.values();
        Object[] var6 = var5.toArray();
        this.k.clear();
        boolean var8 = t.s1();
        if (var8 != null && var8 != 0) {
            // jump to target [offset 3]
        }
        if (0 >= var8) {
            // jump to target [offset 24]
        }
        NsdManager$ServiceInfoCallback var15 = d.l(var6[idx]);
        this.b.unregisterServiceInfoCallback(var15);
        f.l.fine("unregister service info callback failed");
        return;
    }

    private void K(String p0) {
        Object var1 = this.k.remove(p0);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        boolean var5 = t.s1();
        if (var5 != null && var5 != 0) {
            // jump to target [offset 3]
        }
        return;
        NsdManager$ServiceInfoCallback var10 = d.l(var1);
        this.b.unregisterServiceInfoCallback(var10);
        return;
        new StringBuilder("unregister service info callback failed : ");
        StringBuilder var14 = new StringBuilder("unregister service info callback failed : ").append(p0);
        String var15 = new StringBuilder("unregister service info callback failed : ").toString();
        f.l.fine(var15);
        return;
    }

    public static Handler a(f p0) {
        return p0.i;
    }

    public static Logger b() {
        return f.l;
    }

    public static void c(f p0, NsdServiceInfo p1, NsdManager$DiscoveryListener p2, f$i p3) {
        p0.B(p1, p2, p3);
        return;
    }

    public static void d(f p0, NsdServiceInfo p1, NsdManager$DiscoveryListener p2, f$i p3) {
        p0.D(p1, p2, p3);
        return;
    }

    public static InetAddress e(f p0, NsdServiceInfo p1) {
        InetAddress var1 = p0.u(p1);
        return var1;
    }

    public static void f(f p0, String p1) {
        p0.K(p1);
        return;
    }

    public static void g(f p0, String p1, Object p2) {
        p0.C(p1, p2);
        return;
    }

    public static void h(f p0, NsdServiceInfo p1, NsdManager$DiscoveryListener p2, f$i p3) {
        p0.z(p1, p2, p3);
        return;
    }

    public static String i(f p0) {
        return p0.h;
    }

    public static String j(f p0, String p1) {
        p0.h = p1;
        return p1;
    }

    public static NsdManager$RegistrationListener k(f p0, NsdManager$RegistrationListener p1) {
        p0.c = p1;
        return p1;
    }

    public static void l(f p0, NsdManager$DiscoveryListener p1) {
        p0.t(p1);
        return;
    }

    public static NsdManager$DiscoveryListener m(f p0) {
        return p0.d;
    }

    public static f$h n(f p0) {
        return p0.e;
    }

    public static f$h o(f p0, f$h p1) {
        p0.e = p1;
        return p1;
    }

    public static void p(f p0, NsdManager$DiscoveryListener p1) {
        p0.G(p1);
        return;
    }

    public static f$j q(f p0, f$j p1) {
        p0.f = p1;
        return p1;
    }

    public static boolean r(f p0, NsdManager$DiscoveryListener p1) {
        boolean var1 = p0.w(p1);
        return var1;
    }

    private void t(NsdManager$DiscoveryListener p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 7]
        }
        if (this.d == p0) {
            // jump to target [offset 3]
        }
        return;
        this.I();
        this.d = 0;
        this.e = f$h.q;
        this.f = 0;
        this.y(this.f);
        return;
    }

    private InetAddress u(NsdServiceInfo p0) {
        boolean var1 = t.s1();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 22]
        }
        List var5 = p0.getHostAddresses();
        boolean var6 = var5.isEmpty();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 10]
        }
        Object var10 = var5.get(0);
        return var10;
        return 0;
        InetAddress var13 = 0.getHost();
        return var13;
    }

    private boolean w(NsdManager$DiscoveryListener p0) {
        if (this.d != p0) {
            // jump to target [offset 10]
        }
        if (this.e != f$h.Y) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    private void y(f$j p0) {
        if (p0 == null || p0 == 0) {
            // jump to target [offset 12]
        }
        new f$d(this, p0);
        v.a0(this.i, new f$d(this, p0));
        return;
    }

    private void z(NsdServiceInfo p0, NsdManager$DiscoveryListener p1, f$i p2) {
        boolean var1 = this.w(p1);
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        InetAddress var5 = this.u(p0);
        if (var5 != null && var5 != 0) {
            // jump to target [offset 26]
        }
        new StringBuilder("onService resolved host is null :  ");
        String var10 = p0.getServiceName();
        StringBuilder var11 = new StringBuilder("onService resolved host is null :  ").append(var10);
        String var12 = new StringBuilder("onService resolved host is null :  ").toString();
        f.l.fine(var12);
        return;
        if (this.g == null || this.g == 0) {
            // jump to target [offset 16]
        }
        boolean var18 = this.g.equals("onService resolved host is null :  ");
        if (var18 == null || var18 == 0) {
            // jump to target [offset 10]
        }
        f.l.fine("Ignore this device (same ip)");
        return;
        new StringBuilder("onService resolved :  ");
        String var25 = f.l.getServiceName();
        StringBuilder var26 = new StringBuilder("onService resolved :  ").append(var25);
        StringBuilder var27 = new StringBuilder("onService resolved :  ").append(",");
        StringBuilder var28 = new StringBuilder("onService resolved :  ").append("onService resolved host is null :  ");
        StringBuilder var29 = new StringBuilder("onService resolved :  ").append(",");
        int var30 = f.l.getPort();
        StringBuilder var31 = new StringBuilder("onService resolved :  ").append(var30);
        String var32 = new StringBuilder("onService resolved :  ").toString();
        f.l.fine(var32);
        String var34 = f.l.getServiceName();
        int var35 = f.l.getPort();
        Map var36 = f.l.getAttributes();
        g var37 = g.b(var34, "onService resolved host is null :  ", var35, var36);
        if (var37 == null || var37 == 0) {
            // jump to target [offset 12]
        }
        new f$g(this, "Ignore this device (same ip)", new StringBuilder("onService resolved host is null :  "), var37);
        boolean var42 = this.i.post(new f$g(this, "Ignore this device (same ip)", new StringBuilder("onService resolved host is null :  "), var37));
        return;
    }

    public void A(String p0, int p1) {
        if (this.c == null || this.c == 0) {
            // jump to target [offset 3]
        }
        if (this.b != null && this.b != 0) {
            // jump to target [offset 3]
        }
        InetAddress var7 = InetAddress.getByName(p0);
        this.g = var7;
        new NsdServiceInfo();
        int var10 = this.v(p0, p1);
        String var11 = g.a(this.a, var10);
        new NsdServiceInfo().setServiceName(var11);
        new NsdServiceInfo().setServiceType("_fmtransferftp._tcp.");
        this.E(new NsdServiceInfo(), this.g);
        new NsdServiceInfo().setPort(p1);
        new NsdServiceInfo().setAttribute("PROTOCOL", "FTPS");
        new f$b(this, var11);
        this.c = new f$b(this, var11);
        this.b.registerService(new NsdServiceInfo(), 1, new f$b(this, var11));
        return;
        this.b.printStackTrace();
        b var22 = c.h();
        b var23 = var22.f();
        b var24 = var23.b("TransferServiceDiscovery.registerService");
        b var25 = var24.l(this.b);
        var25.h();
        var25.printStackTrace();
        return;
    }

    public void F(f$i p0) {
        if (this.e == f$h.q) {
            // jump to target [offset 3]
        }
        if (p0 != null && p0 != 0) {
            // jump to target [offset 3]
        }
        if (this.b != null && this.b != 0) {
            // jump to target [offset 3]
        }
        return;
        this.e = f$h.X;
        new f$c(this, p0);
        this.d = new f$c(this, p0);
        this.b.discoverServices("_fmtransferftp._tcp.", 1, new f$c(this, p0));
        return;
        f.l.severe("DISCOVERY START FAILED");
        this.t(this.d);
        return;
    }

    public void H(f$j p0) {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 6]
        }
        this.y(p0);
        return;
        if (this.e == f$h.q) {
            // jump to target [offset 33]
        }
        if (this.d != null && this.d != 0) {
            // jump to target [offset 3]
        }
        if (this.e != f$h.Z) {
            // jump to target [offset 7]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 21]
        }
        this.f = p0;
        return;
        this.e = f$h.Z;
        this.f = p0;
        this.I();
        if (this.e != f$h.Y) {
            // jump to target [offset 7]
        }
        this.G(this.d);
        return;
        this.y(this.d);
        return;
    }

    public void J() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 3]
        }
        if (this.c == null || this.c == 0) {
            // jump to target [offset 5]
        }
        this.b.unregisterService(this.c);
        return;
    }

    public void s() {
        this.f = 0;
        return;
    }

    public int v(String p0, int p1) {
        if (f.m == null || f.m == 0) {
            // jump to target [offset 14]
        }
        if (p1 != f.o) {
            // jump to target [offset 10]
        }
        boolean var7 = v.j(p0, f.n);
        if (var7 != null && var7 != 0) {
            // jump to target [offset 24]
        }
        new Random();
        int var12 = new Random().nextInt(900000);
        f.m = var12;
        f.n = p0;
        f.o = p1;
        return f.m;
    }

    public boolean x() {
        if (this.e == f$h.q) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }
}
