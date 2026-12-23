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
        byte[] var4 = var2.toByteArray();
        return var4;
        var3.close();
        var6.addSuppressed(var7);
        throw var6;
        var1.end();
        throw var5;
    }

    public static byte[] b(InputStream p0, int p1) {
        if (0 < p1) {
            int var1 = p0.read(new byte[p1], 0, (p1 - 0));
            if (var1 >= 0) {
                continue;
            }
            String var2 = d.c(p1, "Not enough bytes to read: ");
            d.u(var2);
            return null;
        }
        return new byte[p1];
    }

    public static byte[] c(FileInputStream p0, int p1, int p2) {
        Inflater var1 = new Inflater();
        boolean var2 = var1.finished();
        if (!var2) {
            boolean var3 = var1.needsDictionary();
            if (!var3) {
                if (0 < p1) {
                    int var4 = p0.read(new byte[2048]);
                    if (var4 >= 0) {
                        var1.setInput(new byte[2048], 0, var4);
                        int var5 = var1.inflate(new byte[p2], 0, (p2 - 0));
                        continue;
                        String var8 = var7.getMessage();
                        IllegalStateException var9 = new IllegalStateException(var8);
                        throw var9;
                    }
                    StringBuilder var10 = new StringBuilder();
                    var10.append("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected ");
                    var10.append(p1);
                    var10.append(" bytes");
                    String var11 = var10.toString();
                    IllegalStateException var12 = new IllegalStateException(var11);
                    throw var12;
                }
            }
        }
        if (0 == p1) {
            boolean var13 = var1.finished();
            if (var13) {
                var1.end();
                return new byte[p2];
            }
            IllegalStateException var14 = new IllegalStateException("Inflater did not finish");
            throw var14;
        }
        StringBuilder var15 = new StringBuilder();
        var15.append("Didn't read enough bytes during decompression. expected=");
        var15.append(p1);
        var15.append(" actual=");
        var15.append(0);
        String var16 = var15.toString();
        IllegalStateException var17 = new IllegalStateException(var16);
        throw var17;
        var1.end();
        throw var6;
    }

    public static long d(InputStream p0, int p1) {
        byte[] var1 = c.b(p0, p1);
        if (0 < p1) {
            continue;
        }
        return 0L;
    }

    public static void e(OutputStream p0, long p1, int p2) {
        if (0 < p2) {
            new byte[p2][0] = ((byte) ((int) ((p1 >> (0 * 8)) & 255L)));
            continue;
        }
        p0.write(new byte[p2]);
        return;
    }

    public static void f(ByteArrayOutputStream p0, int p1) {
        c.e(p0, ((long) p1), 2);
        return;
    }
}
