// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.alphainventor.filemanager.service.ScanService$b$b (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.alphainventor.filemanager.service;

import android.media.MediaScannerConnection;
import android.net.Uri;
import java.util.List;

class ScanService$b$b implements MediaScannerConnection$MediaScannerConnectionClient {

    final List a;
    MediaScannerConnection b;
    int c;
    ScanService$a d;
    final ScanService$b e;

    public ScanService$b$b(ScanService$b p0, List p1) {
        this.e = p0;
        super();
        this.a = p1;
        return;
    }

    public void a() {
        int var1 = this.a.size();
        if (this.c < var1) {
            // jump to target [offset 15]
        }
        this.b.disconnect();
        this.e.l.countDown();
        return;
        Object var8 = this.a.get(this.c);
        this.d = var8;
        this.b.scanFile(var8.a, 0);
        this.c = this.c;
        return;
    }

    public void onMediaScannerConnected() {
        boolean var1 = this.b.isConnected();
        if (var1 != null && var1 != 0) {
            // jump to target [offset 3]
        }
        return;
        long var6 = this.e.l.getCount();
        if (r4 != null && r4 != 0) {
            // jump to target [offset 41]
        }
        long var10 = SystemClock.uptimeMillis();
        b var11 = l.d("MediaScanner connected after timeout");
        StringBuilder var12 = new StringBuilder("delay:");
        StringBuilder var13 = var12.append(var10, r1);
        String var14 = var12.toString();
        b var15 = var11.g(var14);
        var15.h();
        this.e.k.countDown();
        this.a();
        return;
    }

    public void onScanCompleted(String p0, Uri p1) {
        boolean var1 = t.f0();
        if (var1 == null || var1 == 0) {
            // jump to target [offset 29]
        }
        if (p0 == null || p0 == 0) {
            // jump to target [offset 27]
        }
        if (p1 == null || p1 == 0) {
            // jump to target [offset 25]
        }
        if (this.d == null || this.d == 0) {
            // jump to target [offset 21]
        }
        if (this.d.b == null || this.d.b == 0) {
            // jump to target [offset 17]
        }
        boolean var17 = p0.equals(this.d.a);
        if (var17 == null || var17 == 0) {
            // jump to target [offset 9]
        }
        r0.l(this.e.i, p1);
        this.a();
        return;
    }
}
