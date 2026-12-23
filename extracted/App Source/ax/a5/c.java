// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.a5.c (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.a5;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;

public final class c {

    public static byte[] a(byte[] p0) {
        Deflater var1 = new Deflater(1);
        ByteArrayOutputStream var2 = new ByteArrayOutputStream();
        DeflaterOutputStream var3 = new DeflaterOutputStream(var2, var1);
        var3.write(p0);
        var3.close();
        var1.end();
        byte[] var7 = var2.toByteArray();
        return var7;
        var3.close();
        var7.addSuppressed(var2);
        throw var7;
        var1.end();
        throw var7;
    }

    public static byte[] b(InputStream p0, int p1) {
        if (0 >= p1) {
            // jump to target [offset 23]
        }
        int var4 = p0.read(new byte[p1], 0, r2);
        if (var4 < 0) {
            // jump to target [offset 4]
        }
        String var8 = d.c(p1, "Not enough bytes to read: ");
        d.u(var8);
        return 0;
        return new byte[p1];
    }

    public static byte[] c(FileInputStream p0, int p1, int p2) {
        Inflater var1 = new Inflater();
        boolean var2 = var1.finished();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 69]
        }
        boolean var6 = var1.needsDictionary();
        if (var6 != null && var6 != 0) {
            // jump to target [offset 63]
        }
        if (0 >= p1) {
            // jump to target [offset 61]
        }
        int var13 = p0.read(new byte[2048]);
        if (var13 < 0) {
            // jump to target [offset 27]
        }
        var1.setInput(new byte[2048], 0, var13);
        int var18 = var1.inflate(new byte[p2], 0, r7);
        String var19 = p0.getMessage();
        IllegalStateException var20 = new IllegalStateException(var19);
        throw var20;
        StringBuilder var22 = new StringBuilder();
        StringBuilder var23 = var22.append("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected ");
        StringBuilder var24 = var22.append(var20);
        StringBuilder var25 = var22.append(" bytes");
        String var26 = var22.toString();
        IllegalStateException var27 = new IllegalStateException(var26);
        throw var27;
        if (0 != var27) {
            // jump to target [offset 20]
        }
        boolean var32 = var1.finished();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 6]
        }
        var1.end();
        return new byte[p2];
        IllegalStateException var38 = new IllegalStateException("Inflater did not finish");
        throw var38;
        StringBuilder var40 = new StringBuilder();
        StringBuilder var41 = var40.append("Didn't read enough bytes during decompression. expected=");
        StringBuilder var42 = var40.append(var38);
        StringBuilder var43 = var40.append(" actual=");
        StringBuilder var44 = var40.append(0);
        String var45 = var40.toString();
        IllegalStateException var46 = new IllegalStateException(var45);
        throw var46;
        var1.end();
        throw var45;
    }

    public static long d(InputStream p0, int p1) {
        byte[] var1 = c.b(p0, p1);
        if (0 >= p1) {
            // jump to target [offset 14]
        }
        return 0L;
    }

    public static void e(OutputStream p0, long p1, int p2) {
        if (0 >= p2) {
            // jump to target [offset 16]
        }
        new byte[p2][0] = r2;
        p0.write(new byte[p2]);
        return;
    }

    public static void f(ByteArrayOutputStream p0, int p1) {
        c.e(p0, r0, r1, 2);
        return;
    }
}
