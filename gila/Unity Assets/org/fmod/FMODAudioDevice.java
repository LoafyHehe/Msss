// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: org.fmod.FMODAudioDevice (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package org.fmod;

import android.media.AudioTrack;
import java.nio.ByteBuffer;

public class FMODAudioDevice implements Runnable {

    private Thread a;
    private boolean b;
    private AudioTrack c;
    private boolean d;
    private ByteBuffer e;
    private byte[] f;
    private a g;

    public FMODAudioDevice() {
        super();
        this.a = null;
        this.b = false;
        this.c = null;
        this.d = false;
        this.e = null;
        this.f = null;
        return;
    }

    private int fmodGetInfo(int p0) /* native */;

    private int fmodProcess(ByteBuffer p0) /* native */;

    private void releaseAudioTrack() {
        if (this.c != null) {
            int var1 = this.c.getState();
            if (var1 == 1) {
                this.c.stop();
            }
            this.c.release();
            this.c = null;
        }
        this.e = null;
        this.f = null;
        this.d = false;
        return;
    }

    public void close() {
        this.stop();
        return;
        throw var1;
    }

    int fmodProcessMicData(ByteBuffer p0, int p1) /* native */;

    public boolean isRunning() {
        if (this.a != null) {
            boolean var1 = this.a.isAlive();
            if (var1) {
                return true;
            }
        }
        return false;
    }

    public void run() {
        if (this.b) {
            if (!this.d) {
                if (3 > 0) {
                    this.releaseAudioTrack();
                    int var1 = this.fmodGetInfo(0);
                    int var2 = this.fmodGetInfo(4);
                    if (var2 != 1) {
                    }
                    int var3 = AudioTrack.getMinBufferSize(var1, 12, 2);
                    int var4 = this.fmodGetInfo(4);
                    int var5 = Math.round((((float) var3) * 1066192077));
                    int var6 = this.fmodGetInfo(1);
                    int var7 = this.fmodGetInfo(2);
                    if (((var7 * var6) * (var4 * 2)) <= (var5 & (~((var4 * 2) + -1)))) {
                    }
                    AudioTrack var8 = new AudioTrack(3, var1, 12, 2, (var5 & (~((var4 * 2) + -1))), 1);
                    this.c = var8;
                    int var9 = var8.getState();
                    if (var9 != 1) {
                    }
                    this.d = false;
                    if (false) {
                        ByteBuffer var10 = ByteBuffer.allocateDirect((var6 * (var4 * 2)));
                        this.e = var10;
                        int var11 = var10.capacity();
                        this.f = new byte[var11];
                        this.c.play();
                    } else {
                        StringBuilder var12 = new StringBuilder("AudioTrack failed to initialize (status ");
                        int var13 = this.c.getState();
                        var12.append(var13);
                        var12.append(")");
                        String var14 = var12.toString();
                        int var15 = Log.e("FMOD", var14);
                        this.releaseAudioTrack();
                    }
                }
            }
            if (!this.d) { continue; }
            int var16 = this.fmodGetInfo(3);
            if (var16 == 1) {
                int var17 = this.fmodProcess(this.e);
                int var18 = this.e.capacity();
                ByteBuffer var19 = this.e.get(this.f, 0, var18);
                int var20 = this.e.capacity();
                int var21 = this.c.write(this.f, 0, var20);
                Buffer var22 = this.e.position(0);
                continue;
            }
            this.releaseAudioTrack();
            continue;
        }
        this.releaseAudioTrack();
        return;
    }

    public void start() {
        if (this.a != null) {
            this.stop();
        }
        Thread var1 = new Thread(this, "FMODAudioDevice");
        this.a = var1;
        this.a.setPriority(10);
        this.b = true;
        this.a.start();
        if (this.g != null) {
            if (this.g.e != null) {
                this.g.b();
            }
            this.g.f = true;
            Thread var2 = new Thread(this.g);
            this.g.e = var2;
            this.g.e.start();
            return;
        }
        return;
        throw var3;
    }

    public int startAudioRecord(int p0, int p1, int p2) {
        if (this.g == null) {
            a var1 = new a(this, p0, p1);
            this.g = var1;
            if (this.g.e != null) {
                this.g.b();
            }
            this.g.f = true;
            Thread var2 = new Thread(this.g);
            this.g.e = var2;
            this.g.e.start();
        }
        int var3 = this.g.b.capacity();
        return var3;
        throw var4;
    }

    public void stop() {
        if (this.a != null) {
            this.b = false;
            this.a.join();
            this.a = null;
            continue;
        }
        if (this.g != null) {
            this.g.b();
        }
        return;
        throw var1;
    }

    public void stopAudioRecord() {
        if (this.g != null) {
            this.g.b();
            this.g = null;
            return;
        }
        return;
        throw var1;
    }
}
