package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.Display;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import org.webrtc.CameraVideoCapturer;
import org.webrtc.CapturerObserver;
import org.webrtc.EglBase;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.Size;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoCapturer;
import org.webrtc.VideoSink;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;
import org.webrtc.YuvConverter;

/* loaded from: classes2.dex */
public final class jl7 {
    public final ufc C;
    public final j8e D;
    public final ygd E;
    public final EglBase.Context a;
    public final ow0 b;
    public final Context d;
    public final k40 e;
    public final zk7 f;
    public final Executor g;
    public final MediaStream h;
    public final l50 i;
    public final l50 j;
    public final String k;
    public final String l;
    public final String m;
    public final xwb n;
    public final boolean o;
    public j8f p;
    public volatile VideoSink q;
    public volatile at1 r;
    public volatile qu1 s;
    public volatile pnc t;
    public volatile noc u;
    public volatile kl7 v;
    public final boolean w;
    public qqe x;
    public final z7f y;
    public final goc z;
    public final CopyOnWriteArraySet c = new CopyOnWriteArraySet();
    public final DisplayMetrics A = new DisplayMetrics();
    public final Size B = new Size(0, 0);

    public jl7(il7 il7Var) {
        j8e j8eVar;
        this.w = false;
        xwb xwbVar = il7Var.h;
        this.n = xwbVar;
        this.d = il7Var.d;
        PeerConnectionFactory peerConnectionFactory = il7Var.a;
        this.e = il7Var.b;
        this.f = il7Var.q;
        this.g = il7Var.c;
        String str = il7Var.g;
        String str2 = il7Var.f;
        this.m = il7Var.e;
        this.o = il7Var.p;
        this.a = il7Var.i;
        boolean z = il7Var.k;
        this.b = il7Var.j;
        this.w = il7Var.l;
        String strL = wn6.l(new StringBuilder(), il7Var.e, "sc0");
        this.k = strL;
        String strL2 = wn6.l(new StringBuilder(), il7Var.e, "as0");
        this.l = strL2;
        MediaStream mediaStreamCreateLocalMediaStream = peerConnectionFactory.createLocalMediaStream(il7Var.e);
        this.h = mediaStreamCreateLocalMediaStream;
        MediaStream mediaStreamCreateLocalMediaStream2 = peerConnectionFactory.createLocalMediaStream(strL);
        if (il7Var.o) {
            j8eVar = new j8e();
            j8eVar.o = this;
            j8eVar.b = new Handler(Looper.getMainLooper());
            j8eVar.c = new lde(11, j8eVar);
        } else {
            j8eVar = null;
        }
        this.D = j8eVar;
        this.E = il7Var.r;
        mediaStreamCreateLocalMediaStream = z ? mediaStreamCreateLocalMediaStream : null;
        l50 l50Var = new l50(peerConnectionFactory, str, mediaStreamCreateLocalMediaStream, xwbVar);
        this.i = l50Var;
        l50Var.l();
        l50Var.o(false);
        l50 l50Var2 = new l50(peerConnectionFactory, strL2, mediaStreamCreateLocalMediaStream, xwbVar);
        this.j = l50Var2;
        l50Var2.l();
        l50Var2.o(false);
        z7f z7fVar = new z7f(peerConnectionFactory, str2, mediaStreamCreateLocalMediaStream, il7Var.s, il7Var.t, new lyf(this), xwbVar);
        this.y = z7fVar;
        z7fVar.l();
        goc gocVar = new goc(peerConnectionFactory, strL, mediaStreamCreateLocalMediaStream2, xwbVar, il7Var.r, il7Var.m);
        this.z = gocVar;
        gocVar.l();
        this.C = il7Var.m;
    }

    public final void a() {
        j8f j8fVar = this.p;
        if (j8fVar != null) {
            j8fVar.a = null;
            this.n.log("OKRTCLmsAdapter", this + ": " + d59.c(this.p) + " was cleared");
        }
    }

    public final void b(ml7 ml7Var) {
        j8e j8eVar = this.D;
        if (j8eVar == null || ml7Var == null) {
            return;
        }
        j8eVar.a = ml7Var;
        Handler handler = (Handler) j8eVar.b;
        lde ldeVar = (lde) j8eVar.c;
        handler.removeCallbacks(ldeVar);
        ((jl7) j8eVar.o).n.log("OKRTCLmsAdapter", "Schedule check screen dimensions in 1500ms");
        handler.postDelayed(ldeVar, 1500L);
    }

    public final void c(VideoCapturer videoCapturer) {
        this.n.log("OKRTCLmsAdapter", "createVideoTrackForCamera for " + d59.c(videoCapturer));
        if (videoCapturer == null) {
            throw new IllegalArgumentException("Video capturer is expected to be not null");
        }
        this.y.l();
        z7f z7fVar = this.y;
        Context context = this.d;
        EglBase.Context context2 = this.a;
        VideoSource videoSource = (VideoSource) ((MediaSource) z7fVar.o);
        CapturerObserver capturerObserver = videoSource != null ? videoSource.getCapturerObserver() : null;
        if (capturerObserver == null) {
            throw new IllegalStateException("Can't set capture in absence of video source");
        }
        if (z7fVar.w0 != null) {
            throw new IllegalStateException("An attempt to create surface texture screencast=false, while got one");
        }
        SurfaceTextureHelper surfaceTextureHelperCreate = SurfaceTextureHelper.create("VideoCapturerThread", context2, false, new YuvConverter(), null, z7fVar);
        z7fVar.w0 = surfaceTextureHelperCreate;
        z7fVar.x0 = new j1c(z7fVar, capturerObserver, false, 11);
        videoCapturer.initialize(surfaceTextureHelperCreate, context.getApplicationContext(), z7fVar.x0);
        if (this.w) {
            if (!(videoCapturer instanceof vka)) {
                throw new IllegalArgumentException("Video capturer is expected to be an implementation of ".concat(vka.class.getName()));
            }
            ((vka) videoCapturer).Y = this.q;
            return;
        }
        VideoTrack videoTrack = (VideoTrack) ((MediaStreamTrack) this.y.X);
        if (videoTrack != null) {
            if (this.p == null) {
                j8f j8fVar = new j8f();
                this.p = j8fVar;
                j8fVar.a = this.q;
            }
            videoTrack.addSink(this.p);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016b A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(defpackage.cc9 r12) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl7.d(cc9):void");
    }

    public final void e() {
        Display[] displays = ((DisplayManager) this.d.getSystemService("display")).getDisplays();
        if (displays.length > 0) {
            displays[0].getRealMetrics(this.A);
        }
    }

    public final void f(VideoCapturer videoCapturer) {
        this.n.log("OKRTCLmsAdapter", "createVideoTrackForScreenCapture for " + d59.c(videoCapturer));
        if (videoCapturer == null) {
            throw new IllegalArgumentException("videoCapturer must not be null");
        }
        goc gocVar = this.z;
        gocVar.l();
        Context applicationContext = this.d.getApplicationContext();
        VideoSource videoSource = (VideoSource) ((MediaSource) gocVar.o);
        CapturerObserver capturerObserver = videoSource != null ? videoSource.getCapturerObserver() : null;
        if (capturerObserver == null) {
            throw new IllegalStateException("Can't set capture in absence of video source");
        }
        w4g w4gVar = gocVar.w0;
        w4gVar.o = capturerObserver;
        SurfaceTextureHelper surfaceTextureHelper = gocVar.Z;
        if (surfaceTextureHelper != null) {
            surfaceTextureHelper.dispose();
        }
        SurfaceTextureHelper surfaceTextureHelperCreate = SurfaceTextureHelper.create("ScreenCapturerThread", this.a);
        gocVar.Z = surfaceTextureHelperCreate;
        videoCapturer.initialize(surfaceTextureHelperCreate, applicationContext.getApplicationContext(), w4gVar);
    }

    public final void g() {
        j8f j8fVar;
        xwb xwbVar = this.n;
        xwbVar.log("OKRTCLmsAdapter", "releaseCameraVideoTrack");
        a();
        z7f z7fVar = this.y;
        VideoTrack videoTrack = (VideoTrack) ((MediaStreamTrack) z7fVar.X);
        if (videoTrack != null && (j8fVar = this.p) != null) {
            try {
                videoTrack.removeSink(j8fVar);
            } catch (Exception unused) {
            }
            xwbVar.log("OKRTCLmsAdapter", this + ": " + d59.c(this.p) + " was removed from " + d59.c(videoTrack));
        }
        this.p = null;
        z7fVar.m();
    }

    public final Size h() {
        at1 at1Var = this.r;
        if (at1Var == null) {
            return new Size(0, 0);
        }
        Size size = new Size(at1Var.n, at1Var.m);
        z7f z7fVar = this.y;
        z7fVar.getClass();
        Size sizeB = z7fVar.y0.b(size.width, size.height);
        return sizeB == null ? size : sizeB;
    }

    public final void i(at1 at1Var, boolean z) {
        this.n.log("OKRTCLmsAdapter", us8.k("onCameraCapturerSwitchDone, switched ? ", z));
        if (z) {
            qqe qqeVar = this.x;
            if (qqeVar != null) {
                ((gx0) qqeVar.a).k(g41.Z, Boolean.TRUE);
            }
            this.g.execute(new zo5(this, 14, at1Var));
        }
    }

    public final void j(boolean z) {
        l50 l50Var = this.j;
        MediaStreamTrack mediaStreamTrack = (MediaStreamTrack) l50Var.X;
        if ((mediaStreamTrack != null ? mediaStreamTrack.enabled() : false) != z) {
            this.n.log("OKRTCLmsAdapter", us8.k("setAudioShareTrackEnabled, enabled=", z));
            l50Var.o(z);
        }
    }

    public final void k(VideoSink videoSink) {
        this.n.log("OKRTCLmsAdapter", "setVideoRenderer, " + d59.c(videoSink));
        this.q = videoSink;
        if (this.w) {
            at1 at1Var = this.r;
            CameraVideoCapturer cameraVideoCapturer = at1Var != null ? (CameraVideoCapturer) at1Var.c.b : null;
            if (cameraVideoCapturer instanceof vka) {
                ((vka) cameraVideoCapturer).Y = videoSink;
            } else if (cameraVideoCapturer != null) {
                throw new IllegalArgumentException("Video capturer is expected to be an implementation of ".concat(vka.class.getName()));
            }
        }
        j8f j8fVar = this.p;
        if (j8fVar != null) {
            j8fVar.a = videoSink;
        }
    }

    public final void l(qu1 qu1Var) {
        du1 du1VarI;
        this.n.log("OKRTCLmsAdapter", "switchCamera, " + this);
        if (this.r == null) {
            if (qu1Var != null) {
                this.n.log("OKRTCLmsAdapter", "Got cameraParams while no capturer created yet. Remember for future use");
                this.s = qu1Var;
                return;
            } else {
                this.n.log("OKRTCLmsAdapter", this + ": has no camera capturer");
                return;
            }
        }
        at1 at1Var = this.r;
        at1Var.e.log("CameraCapturerAdapter", "switchCamera");
        if (!at1Var.k) {
            at1Var.e.log("CameraCapturerAdapter", "Camera is not started");
            return;
        }
        if (at1Var.j) {
            synchronized (at1Var.g) {
                try {
                    if (at1Var.j) {
                        at1Var.e.log("CameraCapturerAdapter", "Camera switch is pending");
                        return;
                    }
                    at1Var.j = true;
                } finally {
                }
            }
        }
        if (qu1Var == null) {
            du1VarI = at1Var.d.I(at1Var.i ? 2 : 1);
        } else {
            du1VarI = at1Var.d.I(qu1Var.a);
        }
        if (du1VarI == null || Objects.equals(at1Var.h, du1VarI.a())) {
            return;
        }
        String strA = du1VarI.a();
        ((CameraVideoCapturer) at1Var.c.b).switchCamera(new afc(at1Var, strA, false), strA);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m(java.lang.Float r6, java.lang.Float r7) {
        /*
            r5 = this;
            z7f r0 = r5.y
            y4f r1 = r0.y0
            if (r6 == 0) goto L25
            r1.getClass()
            float r2 = r6.floatValue()
            int r3 = r1.c
            float r3 = (float) r3
            float r3 = r3 * r2
            int r2 = defpackage.a24.X(r3)
            int r3 = r2 % 16
            int r2 = r2 - r3
            r3 = 320(0x140, float:4.48E-43)
            r4 = 4096(0x1000, float:5.74E-42)
            int r2 = defpackage.gwf.j(r2, r3, r4)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L26
        L25:
            r2 = 0
        L26:
            r1.e = r2
            u16 r1 = r1.b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Set scale restriction: "
            r2.<init>(r3)
            r2.append(r6)
            java.lang.String r6 = " "
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            r1.invoke(r6)
            r0.u()
            z7f r5 = r5.y
            if (r7 == 0) goto L64
            r5.getClass()
            float r6 = r7.floatValue()
            r0 = 0
            int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            if (r6 <= 0) goto L64
            float r6 = r7.floatValue()
            double r0 = (double) r6
            r2 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 < 0) goto L5f
            goto L64
        L5f:
            float r6 = r7.floatValue()
            goto L66
        L64:
            r6 = 1065353216(0x3f800000, float:1.0)
        L66:
            r5.A0 = r6
            r5.u()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl7.m(java.lang.Float, java.lang.Float):void");
    }

    public final String toString() {
        return d59.c(this);
    }
}
