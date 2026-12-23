// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.g9.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.g9;

import java.io.File;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

public final class a {

    private static final AtomicReference a;

    static {
        new AtomicReference();
        a.a = new AtomicReference();
        return;
    }

    public static ByteBuffer a(File p0) {
        long var1 = p0.length();
        if (r0 > 0) {
            // jump to target [offset 43]
        }
        new RandomAccessFile(p0, "r");
        FileChannel var6 = e.m(new RandomAccessFile(p0, "r"));
        MappedByteBuffer var7 = var6.map(FileChannel$MapMode.READ_ONLY, 0L, r5, var1, r7);
        MappedByteBuffer var8 = var7.load();
        var6.close();
        new RandomAccessFile(p0, "r").close();
        return var8;
        new IOException("File too large to map into memory");
        throw new IOException("File too large to map into memory");
        if (var6 == null || var6 == 0) {
            // jump to target [offset 7]
        }
        var6.close();
        if (var6 == null || var6 == 0) {
            // jump to target [offset 5]
        }
        var6.close();
        throw new IOException("File too large to map into memory");
    }

    private static a$b b(ByteBuffer p0) {
        boolean var1 = p0.isReadOnly();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 26]
        }
        boolean var5 = p0.hasArray();
        if (var5 == null || var5 == 0) {
            // jump to target [offset 20]
        }
        byte[] var9 = p0.array();
        int var10 = p0.arrayOffset();
        int var11 = p0.limit();
        new a$b(var9, var10, var11);
        return new a$b(var9, var10, var11);
        return 0;
    }

    public static byte[] c(ByteBuffer p0) {
        a$b var1 = a.b(p0);
        if (var1 == null || var1 == 0) {
            // jump to target [offset 18]
        }
        if (var1.a != null && var1.a != 0) {
            // jump to target [offset 14]
        }
        if (var1.b != var1.c) {
            // jump to target [offset 7]
        }
        byte[] var11 = p0.array();
        return var11;
        ByteBuffer var13 = var11.asReadOnlyBuffer();
        int var14 = var13.limit();
        Buffer var15 = var13.position(0);
        ByteBuffer var16 = var13.get(new byte[var14]);
        return new byte[var14];
    }

    public static void d(ByteBuffer p0, File p1) {
        Buffer var1 = p0.position(0);
        new RandomAccessFile(p1, "rw");
        FileChannel var3 = e.m(new RandomAccessFile(p1, "rw"));
        int var4 = var3.write(p0);
        var3.force(0);
        var3.close();
        new RandomAccessFile(p1, "rw").close();
        var3.close();
        new RandomAccessFile(p1, "rw").close();
        return;
        if (var3 == null || var3 == 0) {
            // jump to target [offset 7]
        }
        var3.close();
        if (var3 == null || var3 == 0) {
            // jump to target [offset 5]
        }
        var3.close();
        throw p0;
    }

    public static InputStream e(ByteBuffer p0) {
        new a$a(p0);
        return new a$a(p0);
    }
}
