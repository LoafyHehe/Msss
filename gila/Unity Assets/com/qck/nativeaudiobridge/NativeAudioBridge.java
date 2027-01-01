// ByteLab JavaBackend — PRE-LOADED DISK STREAM
// Target: com.qck.nativeaudiobridge.NativeAudioBridge (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.qck.nativeaudiobridge;

import java.util.HashMap;
import java.util.concurrent.ExecutorService;

public class NativeAudioBridge {

    private static HashMap _audioDataMap;
    private static HashMap _audioTrackMap;
    private static ExecutorService _executorService;

    static {
        HashMap var1 = new HashMap();
        NativeAudioBridge._audioDataMap = var1;
        HashMap var2 = new HashMap();
        NativeAudioBridge._audioTrackMap = var2;
        ExecutorService var3 = Executors.newSingleThreadExecutor();
        NativeAudioBridge._executorService = var3;
        NativeAudioBridge.initialize();
        return;
    }

    public NativeAudioBridge() {
        super();
        return;
    }

    private static void EnsureExecutorService() {
        if (NativeAudioBridge._executorService != null) {
            boolean var1 = NativeAudioBridge._executorService.isShutdown();
            if (!(var1)) {
                return;
            }
        }
        ExecutorService var2 = Executors.newSingleThreadExecutor();
        NativeAudioBridge._executorService = var2;
        NativeAudioBridge.logExecutorServiceState();
        return;
    }

    public static void PlayPreloadedAudio(String p0) {
        if (NativeAudioBridge._audioDataMap == null) {
            return;
        }
        boolean var1 = NativeAudioBridge._audioDataMap.containsKey(p0);
        if (!var1) {
            int var2 = Log.e("Unity", "PlayPreloadedAudio Failed to play audio. Audio not preloaded");
            return;
        }
        Object var3 = NativeAudioBridge._audioDataMap.get(p0);
        if (var3 == null) {
            StringBuilder var4 = new StringBuilder("AudioData not found for key: ");
            var4.append(p0);
            String var5 = var4.toString();
            int var6 = Log.e("Unity", var5);
            return;
        }
        NativeAudioBridge.EnsureExecutorService();
        NativeAudioBridge$$ExternalSyntheticLambda0 var7 = new NativeAudioBridge$$ExternalSyntheticLambda0(p0, var3);
        Future var8 = NativeAudioBridge._executorService.submit(var7);
        return;
    }

    public static void PreloadAudio(String p0, byte[] p1, int p2, int p3, boolean p4) {
        if (NativeAudioBridge._audioDataMap == null) {
            HashMap var1 = new HashMap();
            NativeAudioBridge._audioDataMap = var1;
        }
        boolean var2 = NativeAudioBridge._audioDataMap.containsKey(p0);
        if (var2) {
            if (!p4) {
                return;
            }
            StringBuilder var3 = new StringBuilder("Reloading audio data for: ");
            var3.append(p0);
            String var4 = var3.toString();
            int var5 = Log.e("Unity", var4);
            NativeAudioBridge.UnloadAudio(p0);
        }
        AudioData var6 = new AudioData(p1, p2, p3);
        Object var7 = NativeAudioBridge._audioDataMap.put(p0, var6);
        return;
    }

    public static void ReleaseMap() {
        if (NativeAudioBridge._executorService != null) {
            NativeAudioBridge._executorService.shutdown();
        }
        Collection var1 = NativeAudioBridge._audioTrackMap.values();
        Iterator var2 = var1.iterator();
        boolean var3 = var2.hasNext();
        if (var3) {
            Object var4 = var2.next();
            if (var4 == null) { continue; }
            int var5 = var4.getState();
            if (var5 != 1) { continue; }
            var4.stop();
            var4.release();
            continue;
        }
        NativeAudioBridge._audioTrackMap.clear();
        NativeAudioBridge._audioDataMap = null;
        NativeAudioBridge._executorService = null;
        return;
    }

    public static void StaticTest() {
        int var1 = Log.e("Unity", "StaticTest called");
        return;
    }

    public static void StopAudioPlayback(String p0) {
        boolean var1 = NativeAudioBridge._audioTrackMap.containsKey(p0);
        if (var1) {
            Object var2 = NativeAudioBridge._audioTrackMap.get(p0);
            if (var2 != null) {
                int var3 = var2.getState();
                if (var3 == 1) {
                    var2.stop();
                    var2.release();
                }
            }
            Object var4 = NativeAudioBridge._audioTrackMap.remove(p0);
        }
        return;
    }

    private static void UnloadAudio(String p0) {
        if (NativeAudioBridge._audioDataMap == null) {
            int var1 = Log.e("Unity", "UnloadAudio: _audioDataMap is null");
            return;
        }
        boolean var2 = NativeAudioBridge._audioDataMap.containsKey(p0);
        if (!var2) {
            int var3 = Log.e("Unity", "UnloadAudio: Key not found in _audioDataMap");
            return;
        }
        boolean var4 = NativeAudioBridge._audioTrackMap.containsKey(p0);
        if (var4) {
            Object var5 = NativeAudioBridge._audioTrackMap.get(p0);
            if (var5 != null) {
                int var6 = var5.getState();
                if (var6 == 1) {
                    var5.stop();
                    var5.release();
                }
            }
            Object var7 = NativeAudioBridge._audioTrackMap.remove(p0);
        }
        Object var8 = NativeAudioBridge._audioDataMap.remove(p0);
        StringBuilder var9 = new StringBuilder("UnloadAudio: Successfully removed audio data for key: ");
        var9.append(p0);
        String var10 = var9.toString();
        int var11 = Log.i("Unity", var10);
        return;
    }

    private static void initialize() {
        HashMap var1 = new HashMap();
        NativeAudioBridge._audioDataMap = var1;
        HashMap var2 = new HashMap();
        NativeAudioBridge._audioTrackMap = var2;
        ExecutorService var3 = Executors.newSingleThreadExecutor();
        NativeAudioBridge._executorService = var3;
        return;
    }

    static void lambda$PlayPreloadedAudio$0(String p0, AudioData p1) {
        NativeAudioBridge.playAudio(p0, p1);
        return;
    }

    private static void logExecutorServiceState() {
        if (NativeAudioBridge._executorService == null) {
            int var1 = Log.e("Unity", "executorService is null");
            return;
        }
        boolean var2 = NativeAudioBridge._executorService.isShutdown();
        if (var2) {
            int var3 = Log.e("Unity", "executorService is shut down");
            return;
        }
        boolean var4 = NativeAudioBridge._executorService.isTerminated();
        if (var4) {
            int var5 = Log.e("Unity", "executorService is terminated");
            return;
        }
        int var6 = Log.e("Unity", "executorService is running");
        return;
    }

    private static void playAudio(String p0, AudioData p1) {
        boolean var1 = NativeAudioBridge._audioTrackMap.containsKey(p0);
        if (var1) {
            Object var2 = NativeAudioBridge._audioTrackMap.get(p0);
            if (var2 != null) {
                int var3 = var2.getState();
                if (var3 == 1) {
                    var2.stop();
                    var2.release();
                }
            }
            Object var4 = NativeAudioBridge._audioTrackMap.remove(p0);
        }
        int var5 = p1.GetSampleRate();
        int var6 = p1.GetNumChannels();
        byte[] var7 = p1.GetAudioBytes();
        AudioTrack var8 = new AudioTrack(3, var5, var6, 2, var7.length, 0);
        byte[] var9 = p1.GetAudioBytes();
        byte[] var10 = p1.GetAudioBytes();
        int var11 = var8.write(var9, 0, var10.length);
        var8.play();
        Object var12 = NativeAudioBridge._audioTrackMap.put(p0, var8);
        return;
        throw var13;
    }
}
