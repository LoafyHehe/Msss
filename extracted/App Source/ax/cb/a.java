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
        new Object();
        new i();
        new Object().f = new i();
        new e();
        new Object().g = new e();
        new b();
        new Object().h = new b();
        new Object().a = p0;
        ByteBuffer var9 = ByteBuffer.allocate(31);
        new Object().b = var9;
        ByteBuffer var11 = ByteBuffer.allocate(13);
        new Object().c = var11;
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
        new StringBuilder("Unexpected command size (");
        StringBuilder var26 = new StringBuilder("Unexpected command size (").append(0);
        StringBuilder var27 = new StringBuilder("Unexpected command size (").append(") on response to ");
        StringBuilder var28 = new StringBuilder("Unexpected command size (").append(p0);
        String var29 = new StringBuilder("Unexpected command size (").toString();
        new IOException(var29);
        throw new IOException(var29);
        int var32 = this.a.b(new IOException(var29));
        if (0 < new StringBuilder("Unexpected command size (")) {
            // jump to target [offset -7]
        }
        if (0 != new StringBuilder("Unexpected command size (")) {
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
        new StringBuilder("Writing all bytes on command ");
        StringBuilder var71 = new StringBuilder("Writing all bytes on command ").append("Unexpected command size while expecting csw");
        StringBuilder var72 = new StringBuilder("Writing all bytes on command ").append(" failed!");
        String var73 = new StringBuilder("Writing all bytes on command ").toString();
        new IOException(var73);
        throw new IOException(var73);
    }

    public int b() {
        return this.d;
    }

    public void c() {
        ByteBuffer var1 = ByteBuffer.allocate(36);
        byte[] var2 = var1.array();
        new c(var2);
        boolean var4 = this.a(new c(var2), var1);
        Buffer var5 = var1.clear();
        d var6 = d.c(var1);
        new StringBuilder("inquiry response: ");
        StringBuilder var8 = new StringBuilder("inquiry response: ").append(var6);
        String var9 = new StringBuilder("inquiry response: ").toString();
        int var10 = Log.d(a.i, var9);
        byte var11 = var6.b();
        if (var11 != null && var11 != 0) {
            // jump to target [offset 106]
        }
        byte var15 = var6.a();
        if (var15 != null && var15 != 0) {
            // jump to target [offset 100]
        }
        new h();
        boolean var20 = this.a(new h(), 0);
        if (var20 != null && var20 != 0) {
            // jump to target [offset 7]
        }
        int var24 = Log.w(a.i, "unit not ready!");
        new f();
        Buffer var26 = var1.clear();
        boolean var27 = this.a(new f(), var1);
        Buffer var28 = var1.clear();
        g var29 = g.c(var1);
        int var30 = var29.a();
        this.d = var30;
        int var32 = var29.b();
        this.e = var32;
        new StringBuilder("Block size: ");
        StringBuilder var35 = new StringBuilder("Block size: ").append(this.d);
        String var36 = new StringBuilder("Block size: ").toString();
        int var37 = Log.i(a.i, var36);
        new StringBuilder("Last block address: ");
        StringBuilder var39 = new StringBuilder("Last block address: ").append(this.e);
        String var40 = new StringBuilder("Last block address: ").toString();
        int var41 = Log.i(a.i, var40);
        if (this.d == null || this.d == 0) {
            // jump to target [offset 3]
        }
        return;
        new b("Block size is zero");
        throw new b("Block size is zero");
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
        new IllegalArgumentException("dest.remaining() must be multiple of blockSize!");
        throw new IllegalArgumentException("dest.remaining() must be multiple of blockSize!");
        throw new IllegalArgumentException("dest.remaining() must be multiple of blockSize!");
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
        new IllegalArgumentException("src.remaining() must be multiple of blockSize!");
        throw new IllegalArgumentException("src.remaining() must be multiple of blockSize!");
        throw new IllegalArgumentException("src.remaining() must be multiple of blockSize!");
    }
}
