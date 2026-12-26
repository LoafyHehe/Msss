// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: android.support.v4.os.ResultReceiver$MyRunnable (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package android.support.v4.os;

import android.os.Bundle;

class ResultReceiver$MyRunnable implements Runnable {

    final int mResultCode;
    final Bundle mResultData;
    final ResultReceiver this$0;

    ResultReceiver$MyRunnable(ResultReceiver p0, int p1, Bundle p2) {
        this.this$0 = p0;
        super();
        this.mResultCode = p1;
        this.mResultData = p2;
        return;
    }

    public void run() {
        this.this$0.onReceiveResult(this.mResultCode, this.mResultData);
        return;
    }
}
