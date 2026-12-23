// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.texteditor.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.texteditor;

import java.io.Reader;

final class a extends Reader {

    private final char[] X;
    private boolean Y;
    private boolean Z;
    private final int n0;
    private final int o0;
    private final a$a p0;
    private final Reader q;
    private int q0;
    private int r0;

    public a(Reader p0, int p1, int p2, a$a p3) {
        super();
        this.X = new char[1];
        this.q = p0;
        this.n0 = p1;
        this.o0 = p2;
        this.p0 = p3;
        return;
    }

    private void a() {
        boolean var1 = this.p0.a.isCancelled();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        InterruptedIOException var6 = new InterruptedIOException("Text loading cancelled");
        throw var6;
    }

    private void b(char p0) {
        if (p0 != null && p0 != 0) {
            // jump to target [offset 21]
        }
        this.r0 = this.r0;
        if (this.r0 >= this.o0) {
            // jump to target [offset 3]
        }
        a$b var8 = new a$b("Too many NUL characters");
        throw var8;
        if (var8 == 13) {
            // jump to target [offset 26]
        }
        if (var8 != 10) {
            // jump to target [offset 3]
        }
        this.q0 = this.q0;
        if (this.q0 > this.n0) {
            // jump to target [offset 3]
        }
        return;
        a$b var21 = new a$b("Text line too long");
        throw var21;
        this.q0 = 0;
        return;
    }

    public void close() {
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 10]
        }
        this.Z = 1;
        this.q.close();
        return;
    }

    public int read() {
        int var1 = this.read(this.X, 0, 1);
        if (var1 != -1) {
            // jump to target [offset 3]
        }
        return -1;
        return this.X[0];
    }

    public int read(char[] p0, int p1, int p2) {
        if (p1 < 0) {
            // jump to target [offset 84]
        }
        if (p2 < 0) {
            // jump to target [offset 82]
        }
        if (p1 > r1) {
            // jump to target [offset 78]
        }
        if (this.Z != null && this.Z != 0) {
            // jump to target [offset 68]
        }
        this.a();
        if (p2 != null && p2 != 0) {
            // jump to target [offset 3]
        }
        return 0;
        int var18 = this.q.read(p0, p1, p2);
        this.a();
        if (var18 != -1) {
            // jump to target [offset 3]
        }
        return -1;
        if (p1 >= r4) {
            // jump to target [offset 39]
        }
        this.b(p0[p1]);
        if (this.Y == null || this.Y == 0) {
            // jump to target [offset 7]
        }
        if (p0[p1] != 10) {
            // jump to target [offset 5]
        }
        this.Y = 0;
        if (p0[p1] != 13) {
            // jump to target [offset 4]
        }
        this.Y = 0;
        if (0 == null || 0 == 0) {
            // jump to target [offset 4]
        }
        p0[p1] = 10;
        if (r7 <= p1) {
            // jump to target [offset -56]
        }
        return r7;
        e.g("Reader closed");
        return 0;
        b.e();
        return 0;
    }
}
