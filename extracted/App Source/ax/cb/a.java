// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.cb.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.cb;

import ax.db.e;
import ax.db.i;
import java.nio.ByteBuffer;

public class a implements ax.bb.a {

    private static final String i = "a";
    private ax.jb.b a;
    private ByteBuffer b;
    private ByteBuffer c;
    private int d;
    private int e;
    private i f;
    private e g;
    private ax.db.b h;

    public a(ax.jb.b p0) {
        super();
        i var1 = new i();
        this.f = var1;
        e var2 = new e();
        this.g = var2;
        ax.db.b var3 = new ax.db.b();
        this.h = var3;
        this.a = p0;
        ByteBuffer var4 = ByteBuffer.allocate(31);
        this.b = var4;
        ByteBuffer var5 = ByteBuffer.allocate(13);
        this.c = var5;
        return;
    }

    private boolean a(ax.db.a p0, ByteBuffer p1) {
        byte[] var1 = this.b.array();
        Arrays.fill(var1, 0);
        Buffer var2 = this.b.clear();
        p0.d(this.b);
        Buffer var3 = this.b.clear();
        int var4 = this.a.b(this.b);
        if (var4 == var1.length) {
            int var5 = p0.b();
            if (var5 > 0) {
                a$a var6 = p0.a();
                if (var6 == a$a.q) {
                    int var7 = this.a.a(p1);
                    if ((0 + var7) < var5) { continue; }
                    if ((0 + var7) == var5) {
                    } else {
                        StringBuilder var8 = new StringBuilder("Unexpected command size (");
                        var8.append((0 + var7));
                        var8.append(") on response to ");
                        var8.append(p0);
                        String var9 = var8.toString();
                        IOException var10 = new IOException(var9);
                        throw var10;
                        int var11 = this.a.b(p1);
                        if ((0 + var11) < var5) { continue; }
                        if ((0 + var11) == var5) {
                        } else {
                            e.o(p0, "Could not write all bytes: ");
                            return false;
                        }
                    }
                }
            }
            Buffer var12 = this.c.clear();
            int var13 = this.a.a(this.c);
            if (var13 == 13) {
                Buffer var14 = this.c.clear();
                this.h.c(this.c);
                byte var15 = this.h.a();
                if (var15 == 0) {
                    int var16 = this.h.b();
                    int var17 = p0.c();
                    if (var16 == var17) {
                        byte var18 = this.h.a();
                        if (var18 == 0) {
                            return true;
                        }
                        return false;
                    }
                    e.g("wrong csw tag!");
                    return false;
                }
                byte var19 = this.h.a();
                g.g(var19, "Unsuccessful Csw status: ");
                return false;
            }
            e.g("Unexpected command size while expecting csw");
            return false;
        }
        StringBuilder var20 = new StringBuilder("Writing all bytes on command ");
        var20.append(p0);
        var20.append(" failed!");
        String var21 = var20.toString();
        IOException var22 = new IOException(var21);
        throw var22;
    }

    public int b() {
        return this.d;
    }

    public void c() {
        ByteBuffer var1 = ByteBuffer.allocate(36);
        byte[] var2 = var1.array();
        c var3 = new c(var2.length);
        boolean var4 = this.a(var3, var1);
        Buffer var5 = var1.clear();
        d var6 = d.c(var1);
        StringBuilder var7 = new StringBuilder("inquiry response: ");
        var7.append(var6);
        String var8 = var7.toString();
        int var9 = Log.d(a.i, var8);
        byte var10 = var6.b();
        if (var10 == 0) {
            byte var11 = var6.a();
            if (var11 == 0) {
                h var12 = new h();
                boolean var13 = this.a(var12, null);
                if (!var13) {
                    int var14 = Log.w(a.i, "unit not ready!");
                }
                f var15 = new f();
                Buffer var16 = var1.clear();
                boolean var17 = this.a(var15, var1);
                Buffer var18 = var1.clear();
                g var19 = g.c(var1);
                int var20 = var19.a();
                this.d = var20;
                int var21 = var19.b();
                this.e = var21;
                StringBuilder var22 = new StringBuilder("Block size: ");
                var22.append(this.d);
                String var23 = var22.toString();
                int var24 = Log.i(a.i, var23);
                StringBuilder var25 = new StringBuilder("Last block address: ");
                var25.append(this.e);
                String var26 = var25.toString();
                int var27 = Log.i(a.i, var26);
                if (this.d != 0) {
                    return;
                }
                com.github.mjdev.libaums.b var28 = new com.github.mjdev.libaums.b("Block size is zero");
                throw var28;
            }
        }
        e.g("unsupported PeripheralQualifier or PeripheralDeviceType");
        return;
    }

    public void g(long p0, ByteBuffer p1) {
        int var1 = p1.remaining();
        if ((var1 % this.d) == 0) {
            int var2 = p1.remaining();
            this.g.e(r4, var2, this.d);
            boolean var3 = this.a(this.g, p1);
            int var4 = p1.limit();
            Buffer var5 = p1.position(var4);
            return;
        } else {
            IllegalArgumentException var7 = new IllegalArgumentException("dest.remaining() must be multiple of blockSize!");
            throw var7;
        }
        throw var6;
    }

    public void j(long p0, ByteBuffer p1) {
        int var1 = p1.remaining();
        if ((var1 % this.d) == 0) {
            int var2 = p1.remaining();
            this.f.e(r4, var2, this.d);
            boolean var3 = this.a(this.f, p1);
            int var4 = p1.limit();
            Buffer var5 = p1.position(var4);
            return;
        } else {
            IllegalArgumentException var7 = new IllegalArgumentException("src.remaining() must be multiple of blockSize!");
            throw var7;
        }
        throw var6;
    }
}
