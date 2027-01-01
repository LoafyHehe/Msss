// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.qck.nativeaudiobridge.NativeAudioBridge$$ExternalSyntheticLambda0 (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.qck.nativeaudiobridge;

public final class NativeAudioBridge$$ExternalSyntheticLambda0 implements Runnable {

    public final String f$0;
    public final AudioData f$1;

    public NativeAudioBridge$$ExternalSyntheticLambda0(String p0, AudioData p1) {
        super();
        this.f$0 = p0;
        this.f$1 = p1;
        return;
    }

    public final void run() {
        NativeAudioBridge.lambda$PlayPreloadedAudio$0(this.f$0, this.f$1);
        return;
    }
}
