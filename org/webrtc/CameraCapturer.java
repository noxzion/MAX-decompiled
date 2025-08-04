package org.webrtc;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import defpackage.rf0;
import defpackage.wn6;
import java.util.Arrays;
import java.util.List;
import org.webrtc.CameraSession;
import org.webrtc.CameraVideoCapturer;

/* loaded from: classes2.dex */
abstract class CameraCapturer implements CameraVideoCapturer {
    private static final int MAX_OPEN_CAMERA_ATTEMPTS = 3;
    private static final int OPEN_CAMERA_DELAY_MS = 500;
    private static final int OPEN_CAMERA_TIMEOUT = 10000;
    private static final String TAG = "CameraCapturer";
    private Context applicationContext;
    private final CameraEnumerator cameraEnumerator;
    private String cameraName;
    private final CameraSession.Events cameraSessionEventsHandler;
    private CameraVideoCapturer.CameraStatistics cameraStatistics;
    private Handler cameraThreadHandler;
    protected final CameraVideoCapturer.CaptureFormatHelper captureFormatHelper;
    private CapturerObserver capturerObserver;
    private final CameraSession.CreateSessionCallback createSessionCallback;
    private CameraSession currentSession;
    private final CameraVideoCapturer.CameraEventsHandler eventsHandler;
    private boolean firstFrameObserved;
    private int framerate;
    private int height;
    private int openAttemptsRemaining;
    private final Runnable openCameraTimeoutRunnable;
    private String pendingCameraName;
    private boolean sessionOpening;
    private final Object stateLock;
    private SurfaceTextureHelper surfaceHelper;
    private CameraVideoCapturer.CameraSwitchHandler switchEventsHandler;
    private SwitchState switchState;
    private final Handler uiThreadHandler;
    private int width;

    public enum SwitchState {
        IDLE,
        PENDING,
        IN_PROGRESS
    }

    public CameraCapturer(String str, CameraVideoCapturer.CameraEventsHandler cameraEventsHandler, CameraEnumerator cameraEnumerator) {
        this(str, cameraEventsHandler, cameraEnumerator, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkIsOnCameraThread() {
        if (Thread.currentThread() == this.cameraThreadHandler.getLooper().getThread()) {
            return;
        }
        Logging.e(TAG, "Check is on camera thread failed.");
        throw new RuntimeException("Not on camera thread.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createSessionInternal(int i) {
        this.uiThreadHandler.postDelayed(this.openCameraTimeoutRunnable, i + OPEN_CAMERA_TIMEOUT);
        this.cameraThreadHandler.postDelayed(new Runnable() { // from class: org.webrtc.CameraCapturer.6
            @Override // java.lang.Runnable
            public void run() {
                CameraCapturer cameraCapturer = CameraCapturer.this;
                cameraCapturer.createCameraSession(cameraCapturer.createSessionCallback, CameraCapturer.this.cameraSessionEventsHandler, CameraCapturer.this.applicationContext, CameraCapturer.this.surfaceHelper, CameraCapturer.this.cameraName, CameraCapturer.this.width, CameraCapturer.this.height, CameraCapturer.this.framerate);
            }
        }, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reportCameraSwitchError(String str, CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler) {
        Logging.e(TAG, str);
        if (cameraSwitchHandler != null) {
            cameraSwitchHandler.onCameraSwitchError(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchCameraInternal(CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler, String str) {
        Logging.d(TAG, "switchCamera internal");
        if (!Arrays.asList(this.cameraEnumerator.getDeviceNames()).contains(str)) {
            reportCameraSwitchError(rf0.h("Attempted to switch to unknown camera device ", str), cameraSwitchHandler);
            return;
        }
        synchronized (this.stateLock) {
            try {
                if (this.switchState != SwitchState.IDLE) {
                    reportCameraSwitchError("Camera switch already in progress.", cameraSwitchHandler);
                    return;
                }
                boolean z = this.sessionOpening;
                if (!z && this.currentSession == null) {
                    reportCameraSwitchError("switchCamera: camera is not running.", cameraSwitchHandler);
                    return;
                }
                this.switchEventsHandler = cameraSwitchHandler;
                if (z) {
                    this.switchState = SwitchState.PENDING;
                    this.pendingCameraName = str;
                    return;
                }
                this.switchState = SwitchState.IN_PROGRESS;
                Logging.d(TAG, "switchCamera: Stopping session");
                this.cameraStatistics.release();
                this.cameraStatistics = null;
                final CameraSession cameraSession = this.currentSession;
                this.cameraThreadHandler.post(new Runnable() { // from class: org.webrtc.CameraCapturer.10
                    @Override // java.lang.Runnable
                    public void run() {
                        cameraSession.stop();
                    }
                });
                this.currentSession = null;
                this.cameraName = str;
                this.sessionOpening = true;
                this.openAttemptsRemaining = 1;
                createSessionInternal(0);
                Logging.d(TAG, "switchCamera done");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.webrtc.VideoCapturer
    public void changeCaptureFormat(int i, int i2, int i3) {
        StringBuilder sbI = rf0.i("changeCaptureFormat: ", i, "x", i2, "@");
        sbI.append(i3);
        Logging.d(TAG, sbI.toString());
        synchronized (this.stateLock) {
            stopCapture();
            startCapture(i, i2, i3);
        }
    }

    public abstract void createCameraSession(CameraSession.CreateSessionCallback createSessionCallback, CameraSession.Events events, Context context, SurfaceTextureHelper surfaceTextureHelper, String str, int i, int i2, int i3);

    @Override // org.webrtc.VideoCapturer
    public void dispose() {
        Logging.d(TAG, "dispose");
        stopCapture();
    }

    public String getCameraName() {
        String str;
        synchronized (this.stateLock) {
            str = this.cameraName;
        }
        return str;
    }

    @Override // org.webrtc.VideoCapturer
    public void initialize(SurfaceTextureHelper surfaceTextureHelper, Context context, CapturerObserver capturerObserver) {
        this.applicationContext = context;
        this.capturerObserver = capturerObserver;
        this.surfaceHelper = surfaceTextureHelper;
        this.cameraThreadHandler = surfaceTextureHelper.getHandler();
    }

    @Override // org.webrtc.VideoCapturer
    public boolean isScreencast() {
        return false;
    }

    public void printStackTrace() {
        Handler handler = this.cameraThreadHandler;
        Thread thread = handler != null ? handler.getLooper().getThread() : null;
        if (thread != null) {
            StackTraceElement[] stackTrace = thread.getStackTrace();
            if (stackTrace.length > 0) {
                Logging.d(TAG, "CameraCapturer stack trace:");
                for (StackTraceElement stackTraceElement : stackTrace) {
                    Logging.d(TAG, stackTraceElement.toString());
                }
            }
        }
    }

    @Override // org.webrtc.VideoCapturer
    public void startCapture(int i, int i2, int i3) {
        StringBuilder sbI = rf0.i("startCapture: ", i, "x", i2, "@");
        sbI.append(i3);
        Logging.d(TAG, sbI.toString());
        if (this.applicationContext == null) {
            throw new RuntimeException("CameraCapturer must be initialized before calling startCapture.");
        }
        synchronized (this.stateLock) {
            try {
                if (!this.sessionOpening && this.currentSession == null) {
                    this.width = i;
                    this.height = i2;
                    this.framerate = i3;
                    this.sessionOpening = true;
                    this.openAttemptsRemaining = 3;
                    createSessionInternal(0);
                    return;
                }
                Logging.w(TAG, "Session already open");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.webrtc.VideoCapturer
    public void stopCapture() {
        Logging.d(TAG, "Stop capture");
        synchronized (this.stateLock) {
            while (this.sessionOpening) {
                Logging.d(TAG, "Stop capture: Waiting for session to open");
                try {
                    this.stateLock.wait();
                } catch (InterruptedException unused) {
                    Logging.w(TAG, "Stop capture interrupted while waiting for the session to open.");
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            if (this.currentSession != null) {
                Logging.d(TAG, "Stop capture: Nulling session");
                this.cameraStatistics.release();
                this.cameraStatistics = null;
                final CameraSession cameraSession = this.currentSession;
                this.cameraThreadHandler.post(new Runnable() { // from class: org.webrtc.CameraCapturer.7
                    @Override // java.lang.Runnable
                    public void run() {
                        cameraSession.stop();
                    }
                });
                this.currentSession = null;
                this.capturerObserver.onCapturerStopped();
            } else {
                Logging.d(TAG, "Stop capture: No session open");
            }
        }
        Logging.d(TAG, "Stop capture done");
    }

    @Override // org.webrtc.CameraVideoCapturer
    public void switchCamera(final CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler) {
        Logging.d(TAG, "switchCamera");
        this.cameraThreadHandler.post(new Runnable() { // from class: org.webrtc.CameraCapturer.8
            @Override // java.lang.Runnable
            public void run() {
                List listAsList = Arrays.asList(CameraCapturer.this.cameraEnumerator.getDeviceNames());
                if (listAsList.size() < 2) {
                    CameraCapturer.this.reportCameraSwitchError("No camera to switch to.", cameraSwitchHandler);
                } else {
                    CameraCapturer.this.switchCameraInternal(cameraSwitchHandler, (String) listAsList.get((listAsList.indexOf(CameraCapturer.this.cameraName) + 1) % listAsList.size()));
                }
            }
        });
    }

    public CameraCapturer(String str, CameraVideoCapturer.CameraEventsHandler cameraEventsHandler, CameraEnumerator cameraEnumerator, CameraVideoCapturer.CaptureFormatHelper captureFormatHelper) {
        this.createSessionCallback = new CameraSession.CreateSessionCallback() { // from class: org.webrtc.CameraCapturer.1
            @Override // org.webrtc.CameraSession.CreateSessionCallback
            public void onDone(CameraSession cameraSession) {
                CameraCapturer.this.checkIsOnCameraThread();
                Logging.d(CameraCapturer.TAG, "Create session done. Switch state: " + CameraCapturer.this.switchState);
                CameraCapturer.this.uiThreadHandler.removeCallbacks(CameraCapturer.this.openCameraTimeoutRunnable);
                synchronized (CameraCapturer.this.stateLock) {
                    try {
                        CameraCapturer.this.capturerObserver.onCapturerStarted(true);
                        CameraCapturer.this.sessionOpening = false;
                        CameraCapturer.this.currentSession = cameraSession;
                        CameraCapturer cameraCapturer = CameraCapturer.this;
                        cameraCapturer.cameraStatistics = new CameraVideoCapturer.CameraStatistics(cameraCapturer.surfaceHelper, CameraCapturer.this.eventsHandler);
                        CameraCapturer.this.firstFrameObserved = false;
                        CameraCapturer.this.stateLock.notifyAll();
                        if (CameraCapturer.this.switchState == SwitchState.IN_PROGRESS) {
                            CameraCapturer.this.switchState = SwitchState.IDLE;
                            if (CameraCapturer.this.switchEventsHandler != null) {
                                CameraCapturer.this.switchEventsHandler.onCameraSwitchDone(CameraCapturer.this.cameraEnumerator.isFrontFacing(CameraCapturer.this.cameraName));
                                CameraCapturer.this.switchEventsHandler = null;
                            }
                        } else if (CameraCapturer.this.switchState == SwitchState.PENDING) {
                            String str2 = CameraCapturer.this.pendingCameraName;
                            CameraCapturer.this.pendingCameraName = null;
                            CameraCapturer.this.switchState = SwitchState.IDLE;
                            CameraCapturer cameraCapturer2 = CameraCapturer.this;
                            cameraCapturer2.switchCameraInternal(cameraCapturer2.switchEventsHandler, str2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // org.webrtc.CameraSession.CreateSessionCallback
            public void onFailure(CameraSession.FailureType failureType, String str2) {
                CameraCapturer.this.checkIsOnCameraThread();
                CameraCapturer.this.uiThreadHandler.removeCallbacks(CameraCapturer.this.openCameraTimeoutRunnable);
                synchronized (CameraCapturer.this.stateLock) {
                    try {
                        CameraCapturer.this.capturerObserver.onCapturerStarted(false);
                        CameraCapturer cameraCapturer = CameraCapturer.this;
                        cameraCapturer.openAttemptsRemaining--;
                        if (CameraCapturer.this.openAttemptsRemaining <= 0) {
                            Logging.w(CameraCapturer.TAG, "Opening camera failed, passing: " + str2);
                            CameraCapturer.this.sessionOpening = false;
                            CameraCapturer.this.stateLock.notifyAll();
                            SwitchState switchState = CameraCapturer.this.switchState;
                            SwitchState switchState2 = SwitchState.IDLE;
                            if (switchState != switchState2) {
                                if (CameraCapturer.this.switchEventsHandler != null) {
                                    CameraCapturer.this.switchEventsHandler.onCameraSwitchError(str2);
                                    CameraCapturer.this.switchEventsHandler = null;
                                }
                                CameraCapturer.this.switchState = switchState2;
                            }
                            if (failureType == CameraSession.FailureType.DISCONNECTED) {
                                CameraCapturer.this.eventsHandler.onCameraDisconnected();
                            } else {
                                CameraCapturer.this.eventsHandler.onCameraError(str2);
                            }
                        } else {
                            Logging.w(CameraCapturer.TAG, "Opening camera failed, retry: " + str2);
                            CameraCapturer.this.createSessionInternal(500);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        this.cameraSessionEventsHandler = new CameraSession.Events() { // from class: org.webrtc.CameraCapturer.2
            @Override // org.webrtc.CameraSession.Events
            public void onCameraClosed(CameraSession cameraSession) {
                CameraCapturer.this.checkIsOnCameraThread();
                synchronized (CameraCapturer.this.stateLock) {
                    try {
                        if (cameraSession == CameraCapturer.this.currentSession || CameraCapturer.this.currentSession == null) {
                            CameraCapturer.this.eventsHandler.onCameraClosed();
                        } else {
                            Logging.d(CameraCapturer.TAG, "onCameraClosed from another session.");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // org.webrtc.CameraSession.Events
            public void onCameraDisconnected(CameraSession cameraSession) {
                CameraCapturer.this.checkIsOnCameraThread();
                synchronized (CameraCapturer.this.stateLock) {
                    try {
                        if (cameraSession != CameraCapturer.this.currentSession) {
                            Logging.w(CameraCapturer.TAG, "onCameraDisconnected from another session.");
                        } else {
                            CameraCapturer.this.eventsHandler.onCameraDisconnected();
                            CameraCapturer.this.stopCapture();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // org.webrtc.CameraSession.Events
            public void onCameraError(CameraSession cameraSession, String str2) {
                CameraCapturer.this.checkIsOnCameraThread();
                synchronized (CameraCapturer.this.stateLock) {
                    try {
                        if (cameraSession == CameraCapturer.this.currentSession) {
                            CameraCapturer.this.eventsHandler.onCameraError(str2);
                            CameraCapturer.this.stopCapture();
                        } else {
                            Logging.w(CameraCapturer.TAG, "onCameraError from another session: " + str2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // org.webrtc.CameraSession.Events
            public void onCameraOpening() {
                CameraCapturer.this.checkIsOnCameraThread();
                synchronized (CameraCapturer.this.stateLock) {
                    try {
                        if (CameraCapturer.this.currentSession != null) {
                            Logging.w(CameraCapturer.TAG, "onCameraOpening while session was open.");
                        } else {
                            CameraCapturer.this.eventsHandler.onCameraOpening(CameraCapturer.this.cameraName);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // org.webrtc.CameraSession.Events
            public void onFrameCaptured(CameraSession cameraSession, VideoFrame videoFrame) {
                CameraCapturer.this.checkIsOnCameraThread();
                synchronized (CameraCapturer.this.stateLock) {
                    try {
                        if (cameraSession != CameraCapturer.this.currentSession) {
                            Logging.w(CameraCapturer.TAG, "onFrameCaptured from another session.");
                            return;
                        }
                        if (!CameraCapturer.this.firstFrameObserved) {
                            CameraCapturer.this.eventsHandler.onFirstFrameAvailable();
                            CameraCapturer.this.firstFrameObserved = true;
                        }
                        CameraCapturer.this.cameraStatistics.addFrame();
                        CameraCapturer.this.capturerObserver.onFrameCaptured(videoFrame);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        this.openCameraTimeoutRunnable = new Runnable() { // from class: org.webrtc.CameraCapturer.3
            @Override // java.lang.Runnable
            public void run() {
                CameraCapturer.this.eventsHandler.onCameraError("Camera failed to start within timeout.");
            }
        };
        this.stateLock = new Object();
        this.switchState = SwitchState.IDLE;
        cameraEventsHandler = cameraEventsHandler == null ? new CameraVideoCapturer.CameraEventsHandler() { // from class: org.webrtc.CameraCapturer.4
            @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
            public void onCameraClosed() {
            }

            @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
            public void onCameraDisconnected() {
            }

            @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
            public void onCameraError(String str2) {
            }

            @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
            public void onCameraFreezed(String str2) {
            }

            @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
            public void onCameraOpening(String str2) {
            }

            @Override // org.webrtc.CameraVideoCapturer.CameraEventsHandler
            public void onFirstFrameAvailable() {
            }
        } : cameraEventsHandler;
        this.captureFormatHelper = captureFormatHelper == null ? new CameraVideoCapturer.CaptureFormatHelper() { // from class: org.webrtc.CameraCapturer.5
        } : captureFormatHelper;
        this.eventsHandler = cameraEventsHandler;
        this.cameraEnumerator = cameraEnumerator;
        this.cameraName = str;
        List listAsList = Arrays.asList(cameraEnumerator.getDeviceNames());
        this.uiThreadHandler = new Handler(Looper.getMainLooper());
        if (listAsList.isEmpty()) {
            throw new RuntimeException("No cameras attached.");
        }
        if (!listAsList.contains(this.cameraName)) {
            throw new IllegalArgumentException(wn6.i("Camera name ", this.cameraName, " does not match any known camera device."));
        }
    }

    @Override // org.webrtc.CameraVideoCapturer
    public void switchCamera(final CameraVideoCapturer.CameraSwitchHandler cameraSwitchHandler, final String str) {
        Logging.d(TAG, "switchCamera");
        this.cameraThreadHandler.post(new Runnable() { // from class: org.webrtc.CameraCapturer.9
            @Override // java.lang.Runnable
            public void run() {
                CameraCapturer.this.switchCameraInternal(cameraSwitchHandler, str);
            }
        });
    }
}
