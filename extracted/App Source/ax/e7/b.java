// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: ax.e7.b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package ax.e7;

public final class b implements Runnable {

    public final Object X;
    public final byte q;

    public b(Object p0, byte p1) {
        this.q = p1;
        this.X = p0;
        new Object();
        return;
    }

    public final void run() {
        this.X.Q();
        return;
        if (this.X.g != null && this.X.g != 0) {
            // jump to target [offset 8]
        }
        l var6 = this.X.d();
        if (var6.e != 2) {
            // jump to target [offset 13]
        }
        throw "fetchFonts result is not OK. (";
        if (var6.e != null && var6.e != 0) {
            // jump to target [offset 97]
        }
        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
        array[idx] = var6;
        Typeface var16 = e.a.b(this.X.a, new l[1], 0);
        MappedByteBuffer var17 = l.d(this.X.a, var6.a);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 51]
        }
        if (var16 == null || var16 == 0) {
            // jump to target [offset 49]
        }
        Trace.beginSection("EmojiCompat.MetadataRepo.create");
        b var25 = d.a(var17);
        new h(var16, var25);
        Trace.endSection();
        Trace.endSection();
        if (this.X.g == null || this.X.g == 0) {
            // jump to target [offset 8]
        }
        this.X.g.b(new h(var16, var25));
        this.X.b();
        throw this.X.g;
        Trace.endSection();
        throw this.X.c;
        new RuntimeException("Unable to open file.");
        throw new RuntimeException("Unable to open file.");
        Trace.endSection();
        throw new RuntimeException("Unable to open file.");
        new StringBuilder(new RuntimeException("Unable to open file."));
        StringBuilder var42 = new StringBuilder(new RuntimeException("Unable to open file.")).append(new h(var16, var25));
        StringBuilder var43 = new StringBuilder(new RuntimeException("Unable to open file.")).append(")");
        String var44 = new StringBuilder(new RuntimeException("Unable to open file.")).toString();
        new RuntimeException(var44);
        throw new RuntimeException(var44);
        if (this.X.g == null || this.X.g == 0) {
            // jump to target [offset 8]
        }
        this.X.g.a(var44);
        this.X.b();
        return;
        throw this.X;
        throw this.X;
        this.X.h();
        return;
        this.X.d();
        return;
    }
}
