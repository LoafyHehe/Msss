// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.l6.q (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.l6;

import android.content.Context;
import android.hardware.usb.UsbDevice;
import ax.eb.b;
import ax.eb.e;
import com.github.mjdev.libaums.c;

public class q {

    private static q f;
    c a;
    b b;
    long c;
    long d;
    boolean e;

    public q() {
        new Object();
        return;
    }

    public static q i() {
        if (q.f != null && q.f != 0) {
            // jump to target [offset 9]
        }
        new q();
        q.f = new q();
        return new q();
    }

    public boolean a(Context p0) {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 3]
        }
        return 0;
        UsbDevice var5 = this.a.d();
        Object var6 = p0.getSystemService("usb");
        new ArrayList();
        HashMap var8 = var6.getDeviceList();
        Collection var9 = var8.values();
        Iterator var10 = var9.iterator();
        boolean var11 = var10.hasNext();
        if (var11 == null || var11 == 0) {
            // jump to target [offset 20]
        }
        Object var15 = var10.next();
        int var16 = var15.getDeviceId();
        int var17 = var5.getDeviceId();
        if (var16 != var17) {
            // jump to target [offset -20]
        }
        return 1;
        return 0;
    }

    public void b(Context p0) {
        boolean var1 = this.a(p0);
        this.e = var1;
        return;
    }

    public void c() {
        this.c = 0L;
        this.d = 0L;
        return;
    }

    public void d() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 27]
        }
        long var4 = this.h();
        this.c = var4;
        long var6 = this.j();
        this.d = var6;
        this.a.a();
        this.a = 0;
        this.b = 0;
        this.e = 0;
        return;
    }

    public boolean e(Context p0) {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 5]
        }
        this.d();
        c[] var5 = c.b(p0);
        if (var5 == null || var5 == 0) {
            // jump to target [offset 145]
        }
        if (r3 <= 0) {
            // jump to target [offset 142]
        }
        UsbDevice var12 = var5[idx].d();
        boolean var13 = this.l(p0, var12);
        if (var13 != null && var13 != 0) {
            // jump to target [offset 6]
        }
        this.a = 0;
        var5[idx].f();
        this.a = var5[idx];
        List var20 = var5[idx].c();
        if (var20 == null || var20 == 0) {
            // jump to target [offset 37]
        }
        boolean var24 = var20.isEmpty();
        if (var24 != null && var24 != 0) {
            // jump to target [offset 31]
        }
        Object var28 = var20.get(0);
        if (var28 == null || var28 == 0) {
            // jump to target [offset 103]
        }
        b var32 = var28.d();
        this.b = var32;
        boolean var34 = this.a.e();
        if (var34 != null && var34 != 0) {
            // jump to target [offset 3]
        }
        new g0(7);
        throw new g0(7);
        b var40 = c.h();
        b var41 = var40.f();
        b var42 = var41.d("!!UsbStorage Init!!");
        b var43 = var42.l(p0);
        var43.h();
        var42.printStackTrace();
        boolean var46 = this.a(var43);
        if (var46 == null || var46 == 0) {
            // jump to target [offset 35]
        }
        b var50 = c.h();
        b var51 = var50.f();
        b var52 = var51.d("!!UsbStorage Init 3!!");
        b var53 = var52.l(var42);
        var53.h();
        var53.printStackTrace();
        new c0(var53);
        throw new c0(var53);
        this.a = "!!UsbStorage Init 3!!";
        if (this.a == null || this.a == 0) {
            // jump to target [offset 3]
        }
        this.e = 1;
        return 1;
    }

    public UsbDevice f(Context p0) {
        Object var1 = p0.getSystemService("usb");
        HashMap var2 = var1.getDeviceList();
        if (0 != null && 0 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        Collection var7 = 0.values();
        Iterator var8 = var7.iterator();
        boolean var9 = var8.hasNext();
        if (var9 == null || var9 == 0) {
            // jump to target [offset 83]
        }
        Object var13 = var8.next();
        int var14 = var13.getInterfaceCount();
        if (0 >= var14) {
            // jump to target [offset -18]
        }
        UsbInterface var18 = var13.getInterface(0);
        int var19 = var18.getInterfaceClass();
        if (var19 != 8) {
            // jump to target [offset 54]
        }
        int var23 = var18.getInterfaceSubclass();
        if (var23 != 6) {
            // jump to target [offset 47]
        }
        int var27 = var18.getInterfaceProtocol();
        if (var27 != 80) {
            // jump to target [offset 39]
        }
        int var31 = var18.getEndpointCount();
        if (0 >= var31) {
            // jump to target [offset 25]
        }
        UsbEndpoint var35 = var18.getEndpoint(0);
        int var36 = var35.getType();
        if (var36 != 2) {
            // jump to target [offset 11]
        }
        int var40 = var35.getDirection();
        if (var40 != null && var40 != 0) {
            // jump to target [offset 4]
        }
        if (var35 == null || var35 == 0) {
            // jump to target [offset 5]
        }
        if (var35 == null || var35 == 0) {
            // jump to target [offset 3]
        }
        return var13;
        return 0;
    }

    public boolean g() {
        this.d();
        return 1;
    }

    public long h() {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 7]
        }
        long var4 = this.b.b();
        return var4;
        return this.c;
    }

    public long j() {
        if (this.b == null || this.b == 0) {
            // jump to target [offset 7]
        }
        long var4 = this.b.c();
        return var4;
        return this.d;
    }

    public e k() {
        if (this.b != null && this.b != 0) {
            // jump to target [offset 4]
        }
        return 0;
        e var5 = 0.d();
        return var5;
    }

    public boolean l(Context p0, UsbDevice p1) {
        if (p1 != null && p1 != 0) {
            // jump to target [offset 4]
        }
        return 0;
        Object var5 = 0.getSystemService("usb");
        boolean var6 = var5.hasPermission(p1);
        return var6;
    }

    public boolean m() {
        if (this.a == null || this.a == 0) {
            // jump to target [offset 8]
        }
        if (this.e == null || this.e == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public void n() {
        if (this.a != null && this.a != 0) {
            // jump to target [offset 3]
        }
        return;
        this.a.h();
        return;
    }
}
