// ByteLab JavaBackend — FAST JAVA RECONSTRUCTION (0-JADX)
// Target: com.unity3d.player.VideoPlayer (classes.dex)

// ByteLab Fast Java Decompiler (Zero-JADX High-Speed Engine)
// Source: Dalvik bytecode directly reconstructed into clean Java

package com.unity3d.player;

import android.content.Context;
import android.media.MediaPlayer;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.FrameLayout;
import android.widget.MediaController;
import com.unity3d.player.a.x;

public class VideoPlayer extends FrameLayout implements MediaPlayer$OnBufferingUpdateListener, MediaPlayer$OnCompletionListener, MediaPlayer$OnPreparedListener, MediaPlayer$OnVideoSizeChangedListener, SurfaceHolder$Callback, MediaController$MediaPlayerControl {

    private static final int CTRL_CANCELONTOUCH = 2;
    private static final int CTRL_FULL = 0;
    private static final int CTRL_HIDDEN = 3;
    private static final int CTRL_MINIMAL = 1;
    private static boolean LOG = false;
    private static final String LOGTAG = "Video";
    public static final int PLAYBACK_DONE = 3;
    public static final int PLAYBACK_FAILED = 2;
    public static final int PLAYBACK_STARTED = 1;
    public static final int PLAYBACK_STARTING = 0;
    private static final int SCALE_ASPECTFILL = 2;
    private static final int SCALE_ASPECTFIT = 1;
    private static final int SCALE_FILL = 3;
    private static final int SCALE_NONE;
    private b1 _timeoutThread;
    private int mBufferPercentage;
    private final Context mContext;
    private final int mControlMode;
    private final String mFileName;
    private final FrameLayout mFrameLayout;
    private final boolean mIsURL;
    private boolean mIsVideoReadyToBePlayed;
    private boolean mIsVideoSizeKnown;
    private int mLatestVideoPosition;
    private MediaController mMediaController;
    private MediaPlayer mMediaPlayer;
    private x mOnBackPressedDispatcher;
    private boolean mPlaybackPaused;
    private final int mScalingMode;
    private int mState;
    private a1 mStateCallback;
    private boolean mSurfaceCreated;
    private int mSurfaceHeight;
    private int mSurfaceWidth;
    private int mVideoHeight;
    private final SurfaceHolder mVideoHolder;
    private final long mVideoLength;
    private final long mVideoOffset;
    private final SurfaceView mVideoView;
    private int mVideoWidth;
    private final l1 mWindowSupport;

    static void -$$Nest$mchangeState(VideoPlayer p0, int p1) {
        p0.changeState(p1);
        return;
    }

    static boolean -$$Nest$sfgetLOG() {
        return VideoPlayer.LOG;
    }

    static void -$$Nest$smLog(String p0) {
        VideoPlayer.Log(p0);
        return;
    }

    protected VideoPlayer(Context p0, UnityPlayer p1, String p2, int p3, int p4, int p5, boolean p6, long p7, long p8, a1 p9) {
        super(p0);
        this.mIsVideoSizeKnown = false;
        this.mIsVideoReadyToBePlayed = false;
        this.mBufferPercentage = 0;
        this.mPlaybackPaused = false;
        this.mLatestVideoPosition = -1;
        this.mSurfaceCreated = false;
        this.mOnBackPressedDispatcher = null;
        this.mState = 0;
        this.mStateCallback = p9;
        this.mContext = p0;
        this.mFrameLayout = this;
        l1 var1 = p1.getWindowSupport();
        this.mWindowSupport = var1;
        SurfaceView var2 = new SurfaceView(p0);
        this.mVideoView = var2;
        SurfaceHolder var3 = var2.getHolder();
        this.mVideoHolder = var3;
        var3.addCallback(this);
        this.setBackgroundColor(p3);
        this.addView(var2);
        this.mFileName = p2;
        this.mControlMode = p4;
        this.mScalingMode = p5;
        this.mIsURL = p6;
        this.mVideoOffset = p7;
        this.mVideoLength = p8;
        if (VideoPlayer.LOG) {
            StringBuilder var4 = new StringBuilder("fileName: ");
            var4.append(p2);
            String var5 = var4.toString();
            VideoPlayer.Log(var5);
        }
        if (VideoPlayer.LOG) {
            StringBuilder var6 = new StringBuilder("backgroundColor: ");
            var6.append(p3);
            String var7 = var6.toString();
            VideoPlayer.Log(var7);
        }
        if (VideoPlayer.LOG) {
            StringBuilder var8 = new StringBuilder("controlMode: ");
            var8.append(p4);
            String var9 = var8.toString();
            VideoPlayer.Log(var9);
        }
        if (VideoPlayer.LOG) {
            StringBuilder var10 = new StringBuilder("scalingMode: ");
            var10.append(p5);
            String var11 = var10.toString();
            VideoPlayer.Log(var11);
        }
        if (VideoPlayer.LOG) {
            StringBuilder var12 = new StringBuilder("isURL: ");
            var12.append(p6);
            String var13 = var12.toString();
            VideoPlayer.Log(var13);
        }
        if (VideoPlayer.LOG) {
            StringBuilder var14 = new StringBuilder("videoOffset: ");
            var14.append(p7);
            String var15 = var14.toString();
            VideoPlayer.Log(var15);
        }
        if (VideoPlayer.LOG) {
            StringBuilder var16 = new StringBuilder("videoLength: ");
            var16.append(p8);
            String var17 = var16.toString();
            VideoPlayer.Log(var17);
        }
        this.setFocusable(true);
        this.setFocusableInTouchMode(true);
        Z0 var18 = new Z0(this);
        Activity var19 = p1.getActivity();
        x var20 = s.a(var19, 1000000, var18);
        this.mOnBackPressedDispatcher = var20;
        return;
    }

    private static void Log(String p0) {
        StringBuilder var1 = new StringBuilder("VideoPlayer: ");
        var1.append(p0);
        String var2 = var1.toString();
        int var3 = Log.i("Video", var2);
        return;
    }

    private void changeState(int p0) {
        this.mState = p0;
        if (this.mStateCallback != null) {
            this.mStateCallback.a.h.e.lock();
            this.mStateCallback.a.h.g = this.mState;
            if (this.mState == 3) {
                if (this.mStateCallback.a.h.i) {
                    c1 var1 = new c1(this.mStateCallback);
                    this.mStateCallback.a.h.runOnUiThread(var1);
                }
            }
            if (this.mState != 0) {
                this.mStateCallback.a.h.d.release();
            }
            this.mStateCallback.a.h.e.unlock();
        }
        return;
    }

    private void logUsedInTests(String p0) {
        if (VideoPlayer.LOG) {
            VideoPlayer.Log(p0);
        }
        return;
    }

    private void pauseMediaPlayer() {
        int var1 = this.mMediaPlayer.getCurrentPosition();
        this.mLatestVideoPosition = var1;
        this.mMediaPlayer.pause();
        this.logUsedInTests("pauseMediaPlayer");
        return;
    }

    private void playVideo() {
        if (this.mMediaPlayer != null) {
            this.mMediaPlayer.setDisplay(this.mVideoHolder);
            if (this.mPlaybackPaused) { break; }
            if (VideoPlayer.LOG) {
                VideoPlayer.Log("Resuming playback");
            }
            this.startMediaPlayer();
            return;
        }
        this.changeState(0);
        this.doCleanUp();
        MediaPlayer var1 = new MediaPlayer();
        this.mMediaPlayer = var1;
        if (this.mIsURL) {
            Uri var2 = Uri.parse(this.mFileName);
            var1.setDataSource(this.mContext, var2);
        } else {
            if (Long.compare(this.mVideoLength, 0L) != 0) {
                FileInputStream var3 = new FileInputStream(this.mFileName);
                FileDescriptor var4 = var3.getFD();
                this.mMediaPlayer.setDataSource(var4, this.mVideoOffset, this.mVideoLength);
                var3.close();
            } else {
                Resources var5 = this.getResources();
                AssetManager var6 = var5.getAssets();
                AssetFileDescriptor var7 = var6.openFd(this.mFileName);
                FileDescriptor var8 = var7.getFileDescriptor();
                long var9 = var7.getStartOffset();
                long var10 = var7.getLength();
                this.mMediaPlayer.setDataSource(var8, var9, var10);
                var7.close();
                FileInputStream var11 = new FileInputStream(this.mFileName);
                FileDescriptor var12 = var11.getFD();
                this.mMediaPlayer.setDataSource(var12);
                var11.close();
            }
        }
        this.mMediaPlayer.setDisplay(this.mVideoHolder);
        this.mMediaPlayer.setScreenOnWhilePlaying(true);
        this.mMediaPlayer.setOnBufferingUpdateListener(this);
        this.mMediaPlayer.setOnCompletionListener(this);
        this.mMediaPlayer.setOnPreparedListener(this);
        this.mMediaPlayer.setOnVideoSizeChangedListener(this);
        AudioAttributes$Builder var13 = new AudioAttributes$Builder();
        AudioAttributes$Builder var14 = var13.setUsage(1);
        AudioAttributes$Builder var15 = var14.setContentType(3);
        AudioAttributes var16 = var15.build();
        this.mMediaPlayer.setAudioAttributes(var16);
        this.mMediaPlayer.prepareAsync();
        b1 var17 = new b1(this);
        this._timeoutThread = var17;
        Thread var18 = new Thread(this._timeoutThread);
        var18.start();
        if (VideoPlayer.LOG) {
            StringBuilder var20 = new StringBuilder("error: ");
            String var21 = var19.getMessage();
            var20.append(var21);
            var20.append(var19);
            String var22 = var20.toString();
            VideoPlayer.Log(var22);
        }
        this.changeState(2);
        return;
    }

    private void resumeVideoInPauseMode() {
        if (VideoPlayer.LOG) {
            VideoPlayer.Log("resumeVideoInPauseMode");
        }
        if (this.mMediaPlayer != null) {
            if (this.mSurfaceCreated) {
                if (this.mLatestVideoPosition >= 0) {
                    this.mMediaPlayer.setDisplay(this.mVideoHolder);
                    this.seekToLatestVideoPosition();
                }
            }
        }
        return;
    }

    private void seekToLatestVideoPosition() {
        this.mMediaPlayer.seekTo(this.mLatestVideoPosition);
        Integer var1 = Integer.valueOf(this.mLatestVideoPosition);
        int var2 = this.mMediaPlayer.getCurrentPosition();
        Integer var3 = Integer.valueOf(var2);
        String var4 = String.format("MediaPlayer resume : {latestPosition=%d} {currentPosition=%d}", var3);
        this.logUsedInTests(var4);
        this.mLatestVideoPosition = -1;
        return;
    }

    private void startMediaPlayer() {
        this.logUsedInTests("startMediaPlayer");
        if (this.mLatestVideoPosition >= 0) {
            this.seekToLatestVideoPosition();
        }
        this.mMediaPlayer.start();
        return;
    }

    private void startVideoPlayback() {
        boolean var1 = this.isPlaying();
        if (!(var1)) {
            this.changeState(1);
            if (VideoPlayer.LOG) {
                VideoPlayer.Log("startVideoPlayback");
            }
            this.updateVideoLayout();
            if (!this.mPlaybackPaused) {
                this.start();
            }
        }
        return;
    }

    public boolean canPause() {
        return true;
    }

    public boolean canSeekBackward() {
        return true;
    }

    public boolean canSeekForward() {
        return true;
    }

    public void cancelOnPrepare() {
        this.changeState(2);
        return;
    }

    protected void destroyPlayer() {
        if (VideoPlayer.LOG) {
            VideoPlayer.Log("destroyPlayer");
        }
        if (!this.mPlaybackPaused) {
            this.pause();
        }
        this.doCleanUp();
        if (this.mOnBackPressedDispatcher != null) {
            this.mOnBackPressedDispatcher.unregisterOnBackPressedCallback();
            this.mOnBackPressedDispatcher = null;
        }
        return;
    }

    protected void doCleanUp() {
        if (this._timeoutThread != null) {
            this._timeoutThread.b = true;
            this._timeoutThread = null;
        }
        if (this.mMediaPlayer != null) {
            this.mMediaPlayer.reset();
            this.mMediaPlayer.release();
            this.mMediaPlayer = null;
        }
        this.mVideoWidth = 0;
        this.mVideoHeight = 0;
        this.mIsVideoReadyToBePlayed = false;
        this.mIsVideoSizeKnown = false;
        return;
    }

    public boolean exitOnKeypress(int p0, KeyEvent p1) {
        if (p0 != 4) {
            if (this.mControlMode == 2) {
                if (p0 != 0) {
                    boolean var1 = p1.isSystem();
                    if (var1) {
                        return false;
                    }
                }
            }
        }
        if (this.mOnBackPressedDispatcher.a != null) {
            if (this.mOnBackPressedDispatcher.a.a != null) {
                this.mOnBackPressedDispatcher.a.a.run();
            }
        }
        return true;
    }

    public int getAudioSessionId() {
        if (this.mMediaPlayer == null) {
            return 0;
        }
        int var1 = this.mMediaPlayer.getAudioSessionId();
        return var1;
    }

    public int getBufferPercentage() {
        if (this.mIsURL) {
            return this.mBufferPercentage;
        }
        return 100;
    }

    public int getCurrentPosition() {
        if (this.mMediaPlayer == null) {
            return 0;
        }
        int var1 = this.mMediaPlayer.getCurrentPosition();
        return var1;
    }

    public int getDuration() {
        if (this.mMediaPlayer == null) {
            return 0;
        }
        int var1 = this.mMediaPlayer.getDuration();
        return var1;
    }

    boolean isPaused() {
        return this.mPlaybackPaused;
    }

    public boolean isPlaying() {
        if (this.mIsVideoReadyToBePlayed) {
            if (!(this.mIsVideoSizeKnown)) {
            }
        }
        if (this.mMediaPlayer == null) {
            return (0 ^ 1);
        }
        boolean var1 = this.mMediaPlayer.isPlaying();
        if (!var1) {
            if (!(true)) {
                return false;
            }
        }
        return true;
    }

    public void onBufferingUpdate(MediaPlayer p0, int p1) {
        if (VideoPlayer.LOG) {
            StringBuilder var1 = new StringBuilder("onBufferingUpdate percent:");
            var1.append(p1);
            String var2 = var1.toString();
            VideoPlayer.Log(var2);
        }
        this.mBufferPercentage = p1;
        return;
    }

    public void onCompletion(MediaPlayer p0) {
        if (VideoPlayer.LOG) {
            VideoPlayer.Log("onCompletion called");
        }
        this.destroyPlayer();
        this.changeState(3);
        return;
    }

    public boolean onKeyDown(int p0, KeyEvent p1) {
        if (this.mMediaController != null) {
            boolean var1 = this.mMediaController.onKeyDown(p0, p1);
            return var1;
        }
        boolean var2 = super.onKeyDown(p0, p1);
        return var2;
    }

    public boolean onKeyUp(int p0, KeyEvent p1) {
        boolean var1 = this.exitOnKeypress(p0, p1);
        if (var1) {
            return true;
        }
        if (this.mMediaController != null) {
            boolean var2 = this.mMediaController.onKeyUp(p0, p1);
            return var2;
        }
        boolean var3 = super.onKeyUp(p0, p1);
        return var3;
    }

    public void onPrepared(MediaPlayer p0) {
        if (VideoPlayer.LOG) {
            VideoPlayer.Log("onPrepared called");
        }
        if (this._timeoutThread != null) {
            this._timeoutThread.b = true;
            this._timeoutThread = null;
        }
        if (this.mControlMode != 0) {
            if (this.mControlMode != 1) { break; }
        }
        MediaController var1 = new MediaController(this.mContext);
        this.mMediaController = var1;
        var1.setMediaPlayer(this);
        this.mMediaController.setAnchorView(this);
        this.mMediaController.setEnabled(true);
        if (!PlatformSupport.RED_VELVET_CAKE_SUPPORT) {
            if ((this.mContext instanceof Activity)) {
                Window var2 = this.mContext.getWindow();
                View var3 = var2.getDecorView();
                int var4 = var3.getSystemUiVisibility();
                this.mMediaController.setSystemUiVisibility(var4);
            }
        }
        this.mMediaController.show();
        this.mIsVideoReadyToBePlayed = true;
        if (this.mIsVideoSizeKnown) {
            this.startVideoPlayback();
        }
        return;
    }

    public boolean onTouchEvent(MotionEvent p0) {
        int var1 = p0.getAction();
        if (this.mControlMode == 2) {
            if ((var1 & 255) == 0) {
                this.destroyPlayer();
                this.changeState(3);
                return true;
            }
        }
        if (this.mMediaController != null) {
            boolean var2 = this.mMediaController.onTouchEvent(p0);
            return var2;
        }
        boolean var3 = super.onTouchEvent(p0);
        return var3;
    }

    public void onVideoSizeChanged(MediaPlayer p0, int p1, int p2) {
        if (VideoPlayer.LOG) {
            StringBuilder var1 = new StringBuilder("onVideoSizeChanged called ");
            var1.append(p1);
            var1.append("x");
            var1.append(p2);
            String var2 = var1.toString();
            VideoPlayer.Log(var2);
        }
        if (p1 != 0) {
            if (p2 != 0) {
                this.mIsVideoSizeKnown = true;
                this.mVideoWidth = p1;
                this.mVideoHeight = p2;
                if (!this.mIsVideoReadyToBePlayed) { break; }
                this.startVideoPlayback();
                return;
            }
        }
        if (VideoPlayer.LOG) {
            StringBuilder var3 = new StringBuilder("invalid video width(");
            var3.append(p1);
            var3.append(") or height(");
            var3.append(p2);
            var3.append(")");
            String var4 = var3.toString();
            VideoPlayer.Log(var4);
        }
        return;
    }

    public void pause() {
        if (this.mMediaPlayer == null) {
            return;
        }
        boolean var1 = this.mMediaPlayer.isPlaying();
        if (var1) {
            this.pauseMediaPlayer();
        }
        this.mPlaybackPaused = true;
        return;
    }

    public void seekTo(int p0) {
        if (this.mMediaPlayer == null) {
            return;
        }
        this.mMediaPlayer.seekTo(p0);
        return;
    }

    public void start() {
        if (VideoPlayer.LOG) {
            VideoPlayer.Log("Start");
        }
        if (this.mMediaPlayer == null) {
            return;
        }
        if (this.mSurfaceCreated) {
            this.startMediaPlayer();
        }
        this.mPlaybackPaused = false;
        return;
    }

    public void surfaceChanged(SurfaceHolder p0, int p1, int p2, int p3) {
        if (VideoPlayer.LOG) {
            StringBuilder var1 = new StringBuilder("surfaceChanged called ");
            var1.append(p1);
            var1.append(" ");
            var1.append(p2);
            var1.append("x");
            var1.append(p3);
            String var2 = var1.toString();
            VideoPlayer.Log(var2);
        }
        if (this.mSurfaceWidth == p2) {
            if (this.mSurfaceHeight == p3) { break; }
        }
        this.mSurfaceWidth = p2;
        this.mSurfaceHeight = p3;
        if (this.mSurfaceCreated) {
            this.updateVideoLayout();
        }
        return;
    }

    public void surfaceCreated(SurfaceHolder p0) {
        if (VideoPlayer.LOG) {
            VideoPlayer.Log("surfaceCreated called");
        }
        this.mSurfaceCreated = true;
        if (this.mPlaybackPaused) {
            this.resumeVideoInPauseMode();
            return;
        }
        this.playVideo();
        return;
    }

    public void surfaceDestroyed(SurfaceHolder p0) {
        if (VideoPlayer.LOG) {
            VideoPlayer.Log("surfaceDestroyed called");
        }
        this.mSurfaceCreated = false;
        return;
    }

    protected void updateVideoLayout() {
        if (VideoPlayer.LOG) {
            VideoPlayer.Log("updateVideoLayout");
        }
        if (this.mMediaPlayer != null) {
            if (this.mWindowSupport != null) {
                Point var1 = this.mWindowSupport.c();
                if (var1.x > 0) {
                    if (var1.y > 0) {
                        this.mSurfaceWidth = var1.x;
                        this.mSurfaceHeight = var1.y;
                    }
                }
                if (this.mIsVideoSizeKnown) {
                    if (this.mScalingMode == 1) {
                        if (Float.compare((((float) this.mSurfaceWidth) / ((float) this.mSurfaceHeight)), (((float) this.mVideoWidth) / ((float) this.mVideoHeight))) > 0) { break; }
                    } else {
                        if (this.mScalingMode != 2) { break; }
                        if (Float.compare((((float) this.mSurfaceWidth) / ((float) this.mSurfaceHeight)), (((float) this.mVideoWidth) / ((float) this.mVideoHeight))) < 0) { break; }
                    }
                    if (this.mScalingMode != 0) { break; }
                } else {
                    if (VideoPlayer.LOG) {
                        VideoPlayer.Log("updateVideoLayout: Video size is not known yet");
                    }
                }
                if (this.mSurfaceWidth == this.mSurfaceWidth) {
                    if (this.mSurfaceHeight == this.mSurfaceHeight) { break; }
                }
                if (VideoPlayer.LOG) {
                    StringBuilder var2 = new StringBuilder("frameWidth = ");
                    var2.append(this.mSurfaceWidth);
                    var2.append("; frameHeight = ");
                    var2.append(this.mSurfaceHeight);
                    String var3 = var2.toString();
                    VideoPlayer.Log(var3);
                }
                FrameLayout$LayoutParams var4 = new FrameLayout$LayoutParams(this.mSurfaceWidth, this.mSurfaceHeight, 17);
                this.mFrameLayout.updateViewLayout(this.mVideoView, var4);
            }
        }
        return;
    }
}
