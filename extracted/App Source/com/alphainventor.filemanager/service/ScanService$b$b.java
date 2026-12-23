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
        if (this.c >= var1) {
            this.b.disconnect();
            this.e.l.countDown();
            return;
        }
        Object var2 = this.a.get(this.c);
        this.d = var2;
        this.b.scanFile(var2.a, null);
        this.c = (this.c + 1);
        return;
    }

    public void onMediaScannerConnected() {
        boolean var1 = this.b.isConnected();
        if (!var1) {
            return;
        }
        long var2 = this.e.l.getCount();
        if (Long.compare(var2, 0L) == 0) {
            long var3 = SystemClock.uptimeMillis();
            b var4 = l.d("MediaScanner connected after timeout");
            StringBuilder var5 = new StringBuilder("delay:");
            var5.append(((var3 - this.e.m) / 1000L));
            String var6 = var5.toString();
            b var7 = var4.g(var6);
            var7.h();
        }
        this.e.k.countDown();
        this.a();
        return;
    }

    public void onScanCompleted(String p0, Uri p1) {
        boolean var1 = t.f0();
        if (var1) {
            if (p0 != null) {
                if (p1 != null) {
                    if (this.d != null) {
                        if (this.d.b) {
                            boolean var2 = p0.equals(this.d.a);
                            if (var2) {
                                r0.l(this.e.i, p1);
                            }
                        }
                    }
                }
            }
        }
        this.a();
        return;
    }
}
