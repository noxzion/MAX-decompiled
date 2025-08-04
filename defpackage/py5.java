package defpackage;

import android.content.Context;
import android.media.projection.MediaProjection;
import android.os.Handler;
import org.webrtc.CapturerObserver;
import org.webrtc.EglBase;
import org.webrtc.ScreenCapturerAndroid;
import org.webrtc.Size;
import org.webrtc.SurfaceTextureHelper;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* loaded from: classes2.dex */
public final class py5 extends MediaProjection.Callback implements CapturerObserver, ml7 {
    public volatile SurfaceTextureHelper X;
    public volatile ScreenCapturerAndroid Y;
    public VideoSink Z;
    public final EglBase.Context a;
    public final Context b;
    public final xwb c;
    public final jr3 o = new jr3("SSFrameCapturer");
    public final lje w0 = new lje();
    public boolean x0;
    public boolean y0;
    public final ygd z0;

    public py5(EglBase.Context context, Context context2, ygd ygdVar, xwb xwbVar) {
        this.a = context;
        this.b = context2;
        this.c = xwbVar;
        this.z0 = ygdVar;
    }

    @Override // defpackage.ml7
    public final void a(int i, int i2) {
        this.o.c(new as0(this, i, i2, 1));
    }

    public final void b(Size size, int i) {
        if (!this.x0 || this.y0) {
            return;
        }
        try {
            this.Y.startCapture(size.width, size.height, 0);
            this.y0 = true;
        } catch (SecurityException e) {
            this.c.logException("FrameCapturerImpl", "Error starting screen capture", e);
            if (i > 10) {
                this.c.reportException("FrameCapturerImpl", rf0.f(i, "Error: ", "times of restart screen capture did fail"), e);
                this.o.c(new oy5(this, 0));
            } else {
                jr3 jr3Var = this.o;
                ((Handler) jr3Var.b).postDelayed(new wg1(this, size, i, 10), 400L);
            }
        } catch (RuntimeException e2) {
            this.c.reportException("FrameCapturerImpl", "Error starting screen capture", e2);
            this.o.c(new oy5(this, 0));
        }
    }

    @Override // org.webrtc.CapturerObserver
    public final void onCapturerStarted(boolean z) {
        ygd ygdVar;
        this.c.log("FrameCapturerImpl", us8.k("Screen capture did start success=", z));
        if (!z || (ygdVar = this.z0) == null) {
            return;
        }
        ((gx0) ygdVar.a).Z0.log("OKRTCCall", "Screen capture has started, fast=false");
    }

    @Override // org.webrtc.CapturerObserver
    public final void onCapturerStopped() {
        this.c.log("FrameCapturerImpl", "Screen capture did stop");
        ygd ygdVar = this.z0;
        if (ygdVar != null) {
            ygdVar.e(false);
        }
    }

    @Override // org.webrtc.CapturerObserver
    public final void onFrameCaptured(VideoFrame videoFrame) {
        this.w0.a();
        VideoSink videoSink = this.Z;
        if (videoSink != null) {
            videoSink.onFrame(videoFrame);
        }
    }

    @Override // android.media.projection.MediaProjection.Callback
    public final void onStop() {
        this.o.c(new oy5(this, 0));
    }
}
