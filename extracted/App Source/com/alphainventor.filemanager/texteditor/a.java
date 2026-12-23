// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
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
        if (!var1) {
            return;
        }
        InterruptedIOException var2 = new InterruptedIOException("Text loading cancelled");
        throw var2;
    }

    private void b(char p0) {
        if (p0 == 0) {
            this.r0 = (this.r0 + this.r0);
            if ((this.r0 + this.r0) < this.o0) {
            } else {
                a$b var1 = new a$b("Too many NUL characters");
                throw var1;
            }
        }
        if (p0 != 13) {
            if (p0 == 10) {
            } else {
                this.q0 = (this.q0 + this.q0);
                if ((this.q0 + this.q0) <= this.n0) {
                    return;
                }
                a$b var2 = new a$b("Text line too long");
                throw var2;
            }
        }
        this.q0 = 0;
        return;
    }

    public void close() {
        if (!this.Z) {
            this.Z = true;
            this.q.close();
        }
        return;
    }

    public int read() {
        int var1 = this.read(this.X, 0, 1);
        if (var1 == -1) {
            return -1;
        }
        return this.X[0];
    }

    public int read(char[] p0, int p1, int p2) {
        if (p1 >= 0) {
            if (p2 >= 0) {
                if (p1 <= (p0.length - p2)) {
                    if (!this.Z) {
                        this.a();
                        if (p2 == 0) {
                            return 0;
                        }
                        int var1 = this.q.read(p0, p1, p2);
                        this.a();
                        if (var1 == -1) {
                            return -1;
                        }
                        if (p1 < (p1 + var1)) {
                            this.b(p0[p1]);
                            if (this.Y) {
                                if (p0[p1] != 10) { break; }
                                this.Y = false;
                            } else {
                                if (p0[p1] != 13) { break; }
                                this.Y = false;
                                if (0 == 0) { break; }
                                p0[p1] = 10;
                            }
                            continue;
                        }
                        if (p1 <= p1) { continue; }
                        return (p1 - p1);
                    }
                    e.g("Reader closed");
                    return 0;
                }
            }
        }
        b.e();
        return 0;
    }
}
