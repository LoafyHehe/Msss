// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.ab.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.ab;

import java.io.InputStream;
import java.io.OutputStream;

public class a extends InputStream implements InputStreamRetargetInterface {

    boolean X;
    boolean Y;
    Thread Z;
    Thread n0;
    protected byte[] o0;
    protected int p0;
    boolean q;
    protected int q0;

    public a() {
        super();
        this.q = false;
        this.X = false;
        this.Y = false;
        this.p0 = -1;
        this.q0 = 0;
        this.d(1024);
        return;
    }

    public a(int p0) {
        super();
        this.q = false;
        this.X = false;
        this.Y = false;
        this.p0 = -1;
        this.q0 = 0;
        this.d(p0);
        return;
    }

    public a(b p0) {
        this(p0, 1024);
        return;
    }

    public a(b p0, int p1) {
        super();
        this.q = false;
        this.X = false;
        this.Y = false;
        this.p0 = -1;
        this.q0 = 0;
        this.d(p1);
        this.c(p0);
        return;
    }

    private void a() {
        if (this.p0 == this.q0) {
            this.b();
            this.notifyAll();
            this.wait(1000L, this.q0);
            continue;
            a.v();
            continue;
        }
        return;
    }

    private void b() {
        if (this.Y) {
            if (!this.q) {
                if (!this.X) {
                    if (this.Z != null) {
                        boolean var1 = this.Z.isAlive();
                        if (var1) {
                        } else {
                            e.g("Read end dead");
                        }
                    }
                    return;
                }
            }
            e.g("Pipe closed");
            return;
        }
        e.g("Pipe not connected");
        return;
    }

    private void d(int p0) {
        if (p0 > 0) {
            this.o0 = new byte[p0];
            return;
        }
        g.l("Pipe Size <= 0");
        return;
    }

    public static void v() {
        Thread var1 = Thread.currentThread();
        var1.interrupt();
        InterruptedIOException var2 = new InterruptedIOException();
        throw var2;
    }

    public int available() {
        if (this.p0 < 0) {
            return 0;
        }
        if (this.p0 == this.q0) {
            return this.o0.length;
        } else {
            if (this.p0 > this.q0) {
                return (this.p0 - this.q0);
            }
            return ((this.p0 + this.o0.length) - this.q0);
        }
        throw var1;
    }

    public void c(b p0) {
        p0.a(this);
        return;
    }

    public void close() {
        this.X = true;
        this.p0 = -1;
        return;
        throw var1;
    }

    public void f(int p0) {
        this.b();
        Thread var1 = Thread.currentThread();
        this.n0 = var1;
        if (this.p0 == this.q0) {
            this.a();
        } else {
            if (this.p0 < 0) {
                this.p0 = 0;
                this.q0 = 0;
            }
            this.p0 = (r3 + 0);
            this.o0[0] = (p0 & p0);
            if ((r3 + 0) >= this.o0.length) {
                this.p0 = 0;
            }
            return;
        }
        throw var2;
    }

    public void n(byte[] p0, int p1, int p2) {
        this.b();
        Thread var1 = Thread.currentThread();
        this.n0 = var1;
        if (p2 > 0) {
            if (this.p0 == this.q0) {
                this.a();
            } else {
                if (this.q0 < this.p0) {
                } else {
                    if (this.p0 < this.q0) {
                        if (this.p0 != -1) { continue; }
                        this.q0 = 0;
                        this.p0 = 0;
                    } else {
                    }
                }
                if (0 > p2) {
                }
                System.arraycopy(p0, p1, this.o0, this.p0, p2);
                this.p0 = (this.p0 + p2);
                if ((this.p0 + p2) < this.o0.length) { continue; }
                this.p0 = 0;
                continue;
                return;
            }
        }
        throw var2;
    }

    public void r() {
        this.q = true;
        this.notifyAll();
        return;
        throw var1;
    }

    public int read() {
        if (this.Y) {
            if (!this.X) {
                if (this.n0 != null) {
                    boolean var1 = this.n0.isAlive();
                    if (!var1) {
                        if (!this.q) {
                            if (this.p0 >= 0) {
                            } else {
                                IOException var2 = new IOException("Write end dead");
                                throw var2;
                            }
                        }
                    }
                }
                Thread var4 = Thread.currentThread();
                this.Z = var4;
                if (this.p0 < 0) {
                    if (this.q) {
                        return -1;
                    }
                    if (this.n0 != null) {
                        boolean var5 = this.n0.isAlive();
                        if (!var5) {
                            if ((2 + 2) >= 0) {
                            } else {
                                IOException var6 = new IOException("Pipe broken");
                                throw var6;
                            }
                        }
                    }
                    this.notifyAll();
                    this.wait(1000L, -1);
                    continue;
                    a.v();
                    continue;
                }
                this.q0 = (r4 + this.q0);
                if ((r4 + this.q0) >= this.o0.length) {
                    this.q0 = 0;
                }
                if (this.p0 == 0) {
                    this.p0 = -1;
                }
                return (this.o0[this.q0] & this.o0[this.q0]);
            }
            IOException var7 = new IOException("Pipe closed");
            throw var7;
        }
        IOException var8 = new IOException("Pipe not connected");
        throw var8;
        throw var3;
    }

    public int read(byte[] p0, int p1, int p2) {
        if (p0 != null) {
            if (p1 >= 0) {
                if (p2 >= 0) {
                    if (p2 <= (p0.length - p1)) {
                        if (p2 == 0) {
                            return 0;
                        }
                        int var1 = this.read();
                        if (var1 < 0) {
                            return -1;
                        }
                        p0[p1] = var1;
                        if (this.p0 >= 0) {
                            if (p2 > 1) {
                                if (this.p0 <= this.q0) { break; }
                                int var2 = Math.min((this.o0.length - this.q0), (this.p0 - this.q0));
                                if ((this.o0.length - this.q0) <= (this.q0 + p2)) { break; }
                                System.arraycopy(this.o0, this.q0, p0, (p1 + 1), (this.q0 + p2));
                                this.q0 = (this.q0 + (this.q0 + p2));
                                if ((this.q0 + (this.q0 + p2)) < this.o0.length) { break; }
                                this.q0 = 0;
                                if (this.p0 != 0) { continue; }
                                this.p0 = -1;
                                continue;
                            }
                        }
                        return 1;
                    }
                }
            }
            IndexOutOfBoundsException var4 = new IndexOutOfBoundsException();
            throw var4;
        }
        NullPointerException var5 = new NullPointerException();
        throw var5;
        throw var3;
    }

    public long transferTo(OutputStream p0) {
        long var1 = DesugarInputStream.transferTo(this, p0);
        return var1;
    }
}
