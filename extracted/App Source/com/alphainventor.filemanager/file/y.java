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
        if (p0 == null || p0 == 0) {
            // jump to target [offset 57]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 47]
        }
        if (p2 == null || p2 == 0) {
            // jump to target [offset 37]
        }
        if (r2 <= 0) {
            // jump to target [offset 23]
        }
        this.a = p1;
        this.f = 0;
        this.b = p2;
        this.d = p3;
        this.c = p0.e;
        a var19 = new a(p4);
        this.e = var19;
        return;
        InvalidParameterException var22 = new InvalidParameterException("Stream size should larger than 0.");
        throw var22;
        InvalidParameterException var24 = new InvalidParameterException("Input stream is null.");
        throw var24;
        InvalidParameterException var26 = new InvalidParameterException("OneDrive client is null.");
        throw var26;
        InvalidParameterException var28 = new InvalidParameterException("Upload session is null.");
        throw var28;
    }

    public void a(List p0, c p1, e p2, int[] p3) {
        if (r1 <= 0) {
            // jump to target [offset 7]
        }
        if (5242880 <= 1) {
            // jump to target [offset 6]
        }
        if (327680 != null && 327680 != 0) {
            // jump to target [offset 140]
        }
        if (5242880 > 62914560) {
            // jump to target [offset 130]
        }
        InputStream var13 = this.b.b();
        if (var13 == null || var13 == 0) {
            // jump to target [offset 116]
        }
        y$a var17 = new y$a(this.b, var13);
        if (r3 >= 0) {
            // jump to target [offset 88]
        }
        long var21 = Math.min(this.b, 1, this.d, r6);
        z var22 = new z(this.c, this.a, p0, var17, this.d, p1, 3, this.f, this.d, r10, p2);
        e var23 = var22.a(this.e);
        this.f = this.f;
        boolean var25 = var23.e();
        if (var25 == null || var25 == 0) {
            // jump to target [offset 18]
        }
        p2.a(this.d, this.a, this.d, this.a);
        Object var30 = var23.c();
        p2.c(var30);
        boolean var32 = var23.a();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 11]
        }
        p2.a(this.f, var32, this.d, p0);
        boolean var37 = this.f.d();
        if (var37 == null || var37 == 0) {
            // jump to target [offset -86]
        }
        d var41 = this.f.b();
        p2.b(var41);
        var17.b.close();
        return;
        var17.b.close();
        throw var17.b;
        e.g("no input stream");
        return;
        g.l("Please set chunk size smaller than 60 MiB");
        return;
        g.l("Chunk size must be a multiple of 320 KiB");
        return;
    }
}
