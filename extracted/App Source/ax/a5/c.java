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
        new Deflater(1);
        new ByteArrayOutputStream();
        new DeflaterOutputStream(new ByteArrayOutputStream(), new Deflater(1));
        new DeflaterOutputStream(new ByteArrayOutputStream(), new Deflater(1)).write(p0);
        new DeflaterOutputStream(new ByteArrayOutputStream(), new Deflater(1)).close();
        new Deflater(1).end();
        byte[] var7 = new ByteArrayOutputStream().toByteArray();
        return var7;
        new DeflaterOutputStream(new ByteArrayOutputStream(), new Deflater(1)).close();
        var7.addSuppressed(new ByteArrayOutputStream());
        throw var7;
        new Deflater(1).end();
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
        new Inflater();
        boolean var2 = new Inflater().finished();
        if (var2 != null && var2 != 0) {
            // jump to target [offset 69]
        }
        boolean var6 = new Inflater().needsDictionary();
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
        new Inflater().setInput(new byte[2048], 0, var13);
        int var18 = new Inflater().inflate(new byte[p2], 0, r7);
        String var19 = p0.getMessage();
        new IllegalStateException(var19);
        throw new IllegalStateException(var19);
        new StringBuilder();
        StringBuilder var23 = new StringBuilder().append("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected ");
        StringBuilder var24 = new StringBuilder().append(new IllegalStateException(var19));
        StringBuilder var25 = new StringBuilder().append(" bytes");
        String var26 = new StringBuilder().toString();
        new IllegalStateException(var26);
        throw new IllegalStateException(var26);
        if (0 != new IllegalStateException(var26)) {
            // jump to target [offset 20]
        }
        boolean var32 = new Inflater().finished();
        if (var32 == null || var32 == 0) {
            // jump to target [offset 6]
        }
        new Inflater().end();
        return new byte[p2];
        new IllegalStateException("Inflater did not finish");
        throw new IllegalStateException("Inflater did not finish");
        new StringBuilder();
        StringBuilder var41 = new StringBuilder().append("Didn't read enough bytes during decompression. expected=");
        StringBuilder var42 = new StringBuilder().append(new IllegalStateException("Inflater did not finish"));
        StringBuilder var43 = new StringBuilder().append(" actual=");
        StringBuilder var44 = new StringBuilder().append(0);
        String var45 = new StringBuilder().toString();
        new IllegalStateException(var45);
        throw new IllegalStateException(var45);
        new Inflater().end();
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
        array[idx] = r2;
        p0.write(new byte[p2]);
        return;
    }

    public static void f(ByteArrayOutputStream p0, int p1) {
        c.e(p0, r0, r1, 2);
        return;
    }
}
