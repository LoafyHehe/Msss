// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.g0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import com.jcraft.jsch.SftpATTRS;

public class g0 extends j {

    private SftpATTRS t0;
    private String u0;
    private String v0;
    private String w0;
    private boolean x0;
    private Long y0;

    public g0(f0 p0, f0$e p1, SftpATTRS p2, String p3) {
        super(p0);
        this.t0 = p2;
        this.u0 = p3;
        String var4 = h1.h(p3);
        this.v0 = var4;
        this.W();
        if (p2 == null || p2 == 0) {
            // jump to target [offset 17]
        }
        boolean var10 = p2.l();
        if (var10 == null || var10 == 0) {
            // jump to target [offset 11]
        }
        this.x0 = 1;
        SftpATTRS var15 = p1.o(p3);
        this.t0 = var15;
        return;
    }

    public g0(f0 p0, String p1) {
        this(p0, 0, 0, p1);
        return;
    }

    private void W() {
        String var1 = x.e(this, "");
        this.w0 = var1;
        return;
    }

    public String L() {
        String var1 = h1.s(this.u0);
        return var1;
    }

    public int V(j p0) {
        int var1 = this.u0.compareTo(p0.u0);
        return var1;
        return -1;
    }

    public boolean c() {
        if (this.t0 == null || this.t0 == 0) {
            // jump to target [offset 12]
        }
        int var4 = this.t0.g();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public int compareTo(Object p0) {
        int var1 = this.V(p0);
        return var1;
    }

    public boolean f() {
        if (this.t0 == null || this.t0 == 0) {
            // jump to target [offset 12]
        }
        int var4 = this.t0.g();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean g() {
        return this.x0;
    }

    public boolean h() {
        if (this.t0 == null || this.t0 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public long i() {
        if (this.t0 == null || this.t0 == 0) {
            // jump to target [offset 7]
        }
        long var4 = this.t0.i();
        return var4;
        return 0L;
    }

    public boolean isDirectory() {
        if (this.t0 == null || this.t0 == 0) {
            // jump to target [offset 10]
        }
        boolean var4 = this.t0.k();
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public boolean isHidden() {
        if (this.v0 == null || this.v0 == 0) {
            // jump to target [offset 12]
        }
        boolean var4 = this.v0.startsWith(".");
        if (var4 == null || var4 == 0) {
            // jump to target [offset 4]
        }
        return 1;
        return 0;
    }

    public long j() {
        if (this.y0 != null && this.y0 != 0) {
            // jump to target [offset 30]
        }
        if (this.t0 == null || this.t0 == 0) {
            // jump to target [offset 18]
        }
        int var7 = this.t0.e();
        Long var8 = Long.valueOf(var7, r1);
        this.y0 = var8;
        Long var10 = Long.valueOf(-1L, r1);
        this.y0 = var10;
        long var12 = var10.longValue();
        return var12;
    }

    public int k(boolean p0) {
        boolean var1 = this.isDirectory();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 4]
        }
        return -2;
        int var6 = this.O();
        return var6;
    }

    public String m() {
        return this.w0;
    }

    public String n() {
        return this.u0;
    }

    public String t() {
        return this.v0;
    }

    public String w() {
        return this.u0;
    }
}
