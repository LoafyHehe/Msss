// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.qck.nativeaudiobridge.AudioData (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.qck.nativeaudiobridge;

public class AudioData {

    private byte[] audioBytes;
    private int numChannels;
    private int sampleRate;

    public AudioData(byte[] p0, int p1, int p2) {
        super();
        this.audioBytes = p0;
        this.sampleRate = p1;
        this.numChannels = p2;
        return;
    }

    public byte[] GetAudioBytes() {
        return this.audioBytes;
    }

    public int GetNumChannels() {
        return this.numChannels;
    }

    public int GetSampleRate() {
        return this.sampleRate;
    }
}
