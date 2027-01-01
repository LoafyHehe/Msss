// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: org.fmod.a (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package org.fmod;

import android.media.AudioRecord;
import java.nio.ByteBuffer;

public final class a implements Runnable {

    public final FMODAudioDevice a;
    public final ByteBuffer b;
    public final int c;
    public final int d;
    public Thread e;
    public boolean f;
    public AudioRecord g;
    public boolean h;

    public a(FMODAudioDevice p0, int p1, int p2) {
        super();
        this.a = p0;
        this.c = p1;
        this.d = p2;
        int var1 = AudioRecord.getMinBufferSize(p1, p2, 2);
        ByteBuffer var2 = ByteBuffer.allocateDirect(var1);
        this.b = var2;
        return;
    }

    public final void a() {
        if (this.g != null) {
            int var1 = this.g.getState();
            if (var1 == 1) {
                this.g.stop();
            }
            this.g.release();
            this.g = null;
        }
        Buffer var2 = this.b.position(0);
        this.h = false;
        return;
    }

    public final void b() {
        if (this.e != null) {
            this.f = false;
            this.e.join();
            this.e = null;
            continue;
        }
        return;
    }

    public final void run() {
        if (this.f) {
            if (!this.h) {
                if (3 > 0) {
                    this.a();
                    int var1 = this.b.capacity();
                    AudioRecord var2 = new AudioRecord(1, this.c, this.d, 2, var1);
                    this.g = var2;
                    int var3 = var2.getState();
                    if (var3 != 1) {
                    }
                    this.h = false;
                    if (false) {
                        Buffer var4 = this.b.position(0);
                        this.g.startRecording();
                    } else {
                        StringBuilder var5 = new StringBuilder("AudioRecord failed to initialize (status ");
                        int var6 = this.g.getState();
                        var5.append(var6);
                        var5.append(")");
                        String var7 = var5.toString();
                        int var8 = Log.e("FMOD", var7);
                        this.a();
                    }
                }
            }
            if (!this.h) { continue; }
            int var9 = this.g.getRecordingState();
            if (var9 != 3) { continue; }
            int var10 = this.b.capacity();
            int var11 = this.g.read(this.b, var10);
            int var12 = this.a.fmodProcessMicData(this.b, var11);
            Buffer var13 = this.b.position(0);
            continue;
        }
        this.a();
        return;
    }
}
