// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.cb.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.cb;

import ax.bb.a;
import ax.db.a;
import ax.db.b;
import ax.db.e;
import ax.db.i;
import ax.jb.b;
import java.nio.ByteBuffer;

public class a implements a {

    private static final String i = "a";
    private b a;
    private ByteBuffer b;
    private ByteBuffer c;
    private int d;
    private int e;
    private i f;
    private e g;
    private b h;

    public a(b p0) {
        super();
        i var2 = new i();
        this.f = var2;
        e var4 = new e();
        this.g = var4;
        b var6 = new b();
        this.h = var6;
        this.a = p0;
        ByteBuffer var9 = ByteBuffer.allocate(31);
        this.b = var9;
        ByteBuffer var11 = ByteBuffer.allocate(13);
        this.c = var11;
        return;
    }

    private boolean a(a p0, ByteBuffer p1) {
        byte[] var1 = this.b.array();
        Arrays.fill(var1, 0);
        Buffer var3 = this.b.clear();
        p0.d(this.b);
        Buffer var5 = this.b.clear();
        int var6 = this.a.b(this.b);
        if (var6 != var1) {
            // jump to target [offset 158]
        }
        int var10 = p0.b();
        if (var10 <= 0) {
            // jump to target [offset 70]
        }
        a$a var14 = p0.a();
        if (var14 != a$a.q) {
            // jump to target [offset 43]
        }
        int var18 = this.a.a(p1);
        if (0 < var10) {
            // jump to target [offset -7]
        }
        if (0 != var10) {
            // jump to target [offset 3]
        }
        StringBuilder var25 = new StringBuilder("Unexpected command size (");
        StringBuilder var26 = var25.append(0);
        StringBuilder var27 = var25.append(") on response to ");
        StringBuilder var28 = var25.append(p0);
        String var29 = var25.toString();
        IOException var30 = new IOException(var29);
        throw var30;
        int var32 = this.a.b(var30);
        if (0 < var25) {
            // jump to target [offset -7]
        }
        if (0 != var25) {
            // jump to target [offset 3]
        }
        e.o(var29, "Could not write all bytes: ");
        return ") on response to ";
        Buffer var41 = this.c.clear();
        int var42 = this.a.a(this.c);
        if (var42 != 13) {
            // jump to target [offset 61]
        }
        Buffer var46 = this.c.clear();
        this.h.c(this.c);
        byte var48 = this.h.a();
        if (var48 != null && var48 != 0) {
            // jump to target [offset 29]
        }
        int var52 = this.h.b();
        int var53 = var29.c();
        if (var52 != var53) {
            // jump to target [offset 13]
        }
        byte var57 = this.h.a();
        if (var57 != null && var57 != 0) {
            // jump to target [offset 4]
        }
        return 1;
        return ") on response to ";
        e.g("wrong csw tag!");
        return ") on response to ";
        byte var65 = this.h.a();
        g.g(var65, "Unsuccessful Csw status: ");
        return ") on response to ";
        e.g("Unexpected command size while expecting csw");
        return ") on response to ";
        StringBuilder var70 = new StringBuilder("Writing all bytes on command ");
        StringBuilder var71 = var70.append("Unexpected command size while expecting csw");
        StringBuilder var72 = var70.append(" failed!");
        String var73 = var70.toString();
        IOException var74 = new IOException(var73);
        throw var74;
    }

    public int b() {
        return this.d;
    }

    public void c() {
        ByteBuffer var1 = ByteBuffer.allocate(36);
        byte[] var2 = var1.array();
        c var3 = new c(var2);
        boolean var4 = this.a(var3, var1);
        Buffer var5 = var1.clear();
        d var6 = d.c(var1);
        StringBuilder var7 = new StringBuilder("inquiry response: ");
        StringBuilder var8 = var7.append(var6);
        String var9 = var7.toString();
        int var10 = Log.d(a.i, var9);
        byte var11 = var6.b();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 106]
        }
        byte var15 = var6.a();
        if (var15 != null && var15 != 0) {
            // jump to target [offset 100]
        }
        h var19 = new h();
        boolean var20 = this.a(var19, 0);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 7]
        }
        int var24 = Log.w(a.i, "unit not ready!");
        f var25 = new f();
        Buffer var26 = var1.clear();
        boolean var27 = this.a(var25, var1);
        Buffer var28 = var1.clear();
        g var29 = g.c(var1);
        int var30 = var29.a();
        this.d = var30;
        int var32 = var29.b();
        this.e = var32;
        StringBuilder var34 = new StringBuilder("Block size: ");
        StringBuilder var35 = var34.append(this.d);
        String var36 = var34.toString();
        int var37 = Log.i(a.i, var36);
        StringBuilder var38 = new StringBuilder("Last block address: ");
        StringBuilder var39 = var38.append(this.e);
        String var40 = var38.toString();
        int var41 = Log.i(a.i, var40);
        if (this.d == null || this.d == 0) {
            // jump to target [offset 3]
        }
        return;
        b var46 = new b("Block size is zero");
        throw var46;
        e.g("unsupported PeripheralQualifier or PeripheralDeviceType");
        return;
    }

    public void g(long p0, ByteBuffer p1) {
        int var1 = p1.remaining();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 30]
        }
        int var5 = p1.remaining();
        this.g.e(r4, var5, this.d);
        boolean var7 = this.a(this.g, p1);
        int var8 = p1.limit();
        Buffer var9 = p1.position(var8);
        return;
        IllegalArgumentException var11 = new IllegalArgumentException("dest.remaining() must be multiple of blockSize!");
        throw var11;
        throw var11;
    }

    public void j(long p0, ByteBuffer p1) {
        int var1 = p1.remaining();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 30]
        }
        int var5 = p1.remaining();
        this.f.e(r4, var5, this.d);
        boolean var7 = this.a(this.f, p1);
        int var8 = p1.limit();
        Buffer var9 = p1.position(var8);
        return;
        IllegalArgumentException var11 = new IllegalArgumentException("src.remaining() must be multiple of blockSize!");
        throw var11;
        throw var11;
    }
}
