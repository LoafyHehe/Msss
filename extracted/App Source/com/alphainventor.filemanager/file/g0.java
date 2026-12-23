// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        String var1 = h1.h(p3);
        this.v0 = var1;
        this.W();
        if (p2 != null) {
            boolean var2 = p2.l();
            if (var2) {
                this.x0 = true;
                SftpATTRS var3 = p1.o(p3);
                this.t0 = var3;
            }
        }
        return;
    }

    public g0(f0 p0, String p1) {
        this(p0, null, null, p1);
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
        if (this.t0 != null) {
            int var1 = this.t0.g();
            if ((var1 & var1) != 0) {
                return true;
            }
        }
        return false;
    }

    public int compareTo(Object p0) {
        int var1 = this.V(p0);
        return var1;
    }

    public boolean f() {
        if (this.t0 != null) {
            int var1 = this.t0.g();
            if ((var1 & var1) != 0) {
                return true;
            }
        }
        return false;
    }

    public boolean g() {
        return this.x0;
    }

    public boolean h() {
        if (this.t0 != null) {
            return true;
        }
        return false;
    }

    public long i() {
        if (this.t0 != null) {
            long var1 = this.t0.i();
            return var1;
        }
        return 0L;
    }

    public boolean isDirectory() {
        if (this.t0 != null) {
            boolean var1 = this.t0.k();
            if (var1) {
                return true;
            }
        }
        return false;
    }

    public boolean isHidden() {
        if (this.v0 != null) {
            boolean var1 = this.v0.startsWith(".");
            if (var1) {
                return true;
            }
        }
        return false;
    }

    public long j() {
        if (this.y0 == null) {
            if (this.t0 != null) {
                int var1 = this.t0.e();
                Long var2 = Long.valueOf((var1 * 1000L), r1);
                this.y0 = var2;
            } else {
                Long var3 = Long.valueOf(-1L, r1);
                this.y0 = var3;
            }
        }
        long var4 = var3.longValue();
        return var4;
    }

    public int k(boolean p0) {
        boolean var1 = this.isDirectory();
        if (!var1) {
            return -2;
        }
        int var2 = this.O();
        return var2;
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
