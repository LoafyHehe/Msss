// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.file.y (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.file;

import ax.nk.a;
import ax.nk.e;
import ax.pk.d1;
import ax.q7.c;
import ax.x6.k0;
import com.microsoft.graph.extensions.UploadSession;
import java.util.List;

public class y {

    private final d1 a;
    private final k0 b;
    private final String c;
    private final long d;
    private final a e;
    private int f;

    public y(UploadSession p0, d1 p1, k0 p2, long p3, Class p4) {
        super();
        if (p0 != null) {
            if (p1 != null) {
                if (p2 != null) {
                    if (Long.compare(p3, 0L) > 0) {
                        this.a = p1;
                        this.f = 0;
                        this.b = p2;
                        this.d = p3;
                        this.c = p0.e;
                        a var1 = new a(p4);
                        this.e = var1;
                        return;
                    }
                    InvalidParameterException var2 = new InvalidParameterException("Stream size should larger than 0.");
                    throw var2;
                }
                InvalidParameterException var3 = new InvalidParameterException("Input stream is null.");
                throw var3;
            }
            InvalidParameterException var4 = new InvalidParameterException("OneDrive client is null.");
            throw var4;
        }
        InvalidParameterException var5 = new InvalidParameterException("Upload session is null.");
        throw var5;
    }

    public void a(List p0, c p1, e p2, int[] p3) {
        if (p3.length <= 0) {
        }
        if (p3.length <= 1) {
        }
        if ((5242880 % 327680) == 0) {
            if (5242880 <= 62914560) {
                InputStream var1 = this.b.b();
                if (var1 != null) {
                    y$a var2 = new y$a(this.b, var1);
                    if (Long.compare(((long) this.f), this.d) < 0) {
                        long var3 = Math.min(((long) 5242880), (this.d - ((long) this.f)));
                        z var4 = new z(this.c, this.a, p0, var2, ((int) var3), p1, 3, this.f, this.d, p2);
                        e var5 = var4.a(this.e);
                        this.f = (this.f + ((int) var3));
                        boolean var6 = var5.e();
                        if (var6) {
                            p2.a(this.d, this.d);
                            Object var7 = var5.c();
                            p2.c(var7);
                        } else {
                            boolean var9 = var5.a();
                            if (var9) {
                                p2.a(((long) this.f), this.d);
                                continue;
                            }
                            boolean var10 = var5.d();
                            if (!var10) { continue; }
                            d var11 = var5.b();
                            p2.b(var11);
                            var2.b.close();
                            return;
                        }
                    }
                    var2.b.close();
                    throw var8;
                }
                e.g("no input stream");
                return;
            }
            g.l("Please set chunk size smaller than 60 MiB");
            return;
        }
        g.l("Chunk size must be a multiple of 320 KiB");
        return;
    }
}
