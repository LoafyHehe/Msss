// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.fb.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.fb;

import java.nio.ByteBuffer;

class c {

    private short a;
    private short b;
    private short c;
    private byte d;
    private long e;
    private long f;
    private long g;
    private short h;
    private boolean i;
    private byte j;
    private String k;

    private c() {
        new Object();
        return;
    }

    public static c m(ByteBuffer p0) {
        new c();
        ByteBuffer var2 = p0.order(ByteOrder.LITTLE_ENDIAN);
        short var3 = p0.getShort(11);
        new c().a = var3;
        byte var5 = p0.get(13);
        new c().b = var5;
        short var7 = p0.getShort(14);
        new c().c = var7;
        byte var9 = p0.get(16);
        new c().d = var9;
        int var11 = p0.getInt(32);
        new c().e = var11;
        int var13 = p0.getInt(36);
        new c().f = var13;
        int var15 = p0.getInt(44);
        new c().g = var15;
        short var17 = p0.getShort(48);
        new c().h = var17;
        short var19 = p0.getShort(40);
        if (r3 != null && r3 != 0) {
            // jump to target [offset 4]
        }
        new c().i = 0;
        new c().j = var19;
        new StringBuilder();
        if (0 >= 11) {
            // jump to target [offset 18]
        }
        byte var29 = p0.get(0);
        if (var29 != null && var29 != 0) {
            // jump to target [offset 3]
        }
        StringBuilder var33 = new StringBuilder().append(var29);
        String var34 = new StringBuilder().toString();
        new c().k = var34;
        return new c();
    }

    public int a() {
        return this.b;
    }

    public short b() {
        return this.a;
    }

    public long c() {
        long var1 = this.e(0);
        byte var2 = this.d();
        long var3 = this.i();
        short var4 = this.b();
        return var2;
    }

    public byte d() {
        return this.d;
    }

    public long e(int p0) {
        short var1 = this.b();
        short var2 = this.g();
        long var3 = this.i();
        return r4;
    }

    public short f() {
        return this.h;
    }

    public short g() {
        return this.c;
    }

    public long h() {
        return this.g;
    }

    public long i() {
        return this.f;
    }

    public long j() {
        return this.e;
    }

    public byte k() {
        return this.j;
    }

    public boolean l() {
        return this.i;
    }

    public String toString() {
        new StringBuilder("Fat32BootSector{bytesPerSector=");
        StringBuilder var2 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(this.a);
        StringBuilder var3 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(", sectorsPerCluster=");
        StringBuilder var4 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(this.b);
        StringBuilder var5 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(", reservedSectors=");
        StringBuilder var6 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(this.c);
        StringBuilder var7 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(", fatCount=");
        StringBuilder var8 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(this.d);
        StringBuilder var9 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(", totalNumberOfSectors=");
        StringBuilder var10 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(this.e, r2);
        StringBuilder var11 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(", sectorsPerFat=");
        StringBuilder var12 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(this.f, r2);
        StringBuilder var13 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(", rootDirStartCluster=");
        StringBuilder var14 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(this.g, r2);
        StringBuilder var15 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(", fsInfoStartSector=");
        StringBuilder var16 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(this.h);
        StringBuilder var17 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(", fatMirrored=");
        StringBuilder var18 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(this.i);
        StringBuilder var19 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(", validFat=");
        StringBuilder var20 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(this.j);
        StringBuilder var21 = new StringBuilder("Fat32BootSector{bytesPerSector=").append(", volumeLabel='");
        String var22 = d.e(new StringBuilder("Fat32BootSector{bytesPerSector="), this.k, "'}");
        return var22;
    }
}
