package defpackage;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import org.webrtc.VpxDecoderWrapper;

/* loaded from: classes2.dex */
public final class r24 implements VideoSink, VpxDecoderWrapper.ErrorCallback {
    public final /* synthetic */ nxf D0;
    public final Handler X;
    public final int Y;
    public final joc b;
    public final xwb c;
    public final HandlerThread o;
    public volatile boolean Z = false;
    public volatile boolean w0 = false;
    public volatile boolean x0 = true;
    public final AtomicInteger y0 = new AtomicInteger(0);
    public final AtomicInteger z0 = new AtomicInteger(0);
    public final AtomicInteger A0 = new AtomicInteger(-1);
    public final AtomicInteger B0 = new AtomicInteger(-1);
    public final AtomicInteger C0 = new AtomicInteger(-1);
    public final VpxDecoderWrapper a = new VpxDecoderWrapper();

    public r24(nxf nxfVar, int i, joc jocVar, xwb xwbVar) {
        this.D0 = nxfVar;
        this.b = jocVar;
        this.c = xwbVar;
        HandlerThread handlerThread = new HandlerThread("DecoderWrapperVpxQueue");
        this.o = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.X = handler;
        this.Y = i;
        handler.post(new n30(i, 7, this));
    }

    public final void a() {
        if (this.Z) {
            return;
        }
        this.Z = true;
        this.c.log("DecoderWrapper", "releasing decoder " + System.identityHashCode(this));
        HandlerThread handlerThread = this.o;
        Handler handler = this.D0.e;
        VpxDecoderWrapper vpxDecoderWrapper = this.a;
        Objects.requireNonNull(vpxDecoderWrapper);
        ds1 ds1Var = new ds1(20, vpxDecoderWrapper);
        handler.removeCallbacksAndMessages(null);
        handler.post(ds1Var);
        handlerThread.quitSafely();
        this.w0 = true;
    }

    @Override // org.webrtc.VpxDecoderWrapper.ErrorCallback
    public final void onDecodeError(int i) {
        StringBuilder sbM = me4.m(i, "onDecodeError vpx_error_code:", " System.identityHashCode: ");
        sbM.append(System.identityHashCode(this));
        this.c.log("DecoderWrapper", sbM.toString());
        nxf nxfVar = this.D0;
        nxfVar.x.a();
        nxfVar.t.incrementAndGet();
        this.x0 = true;
        this.A0.set(this.z0.get());
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        if (this.Z) {
            return;
        }
        this.D0.s.incrementAndGet();
        this.D0.w.a();
        if (SystemClock.elapsedRealtimeNanos() > nxf.E) {
            joc jocVar = this.b;
            koc kocVar = (koc) jocVar.b;
            ge1 ge1Var = (ge1) jocVar.c;
            if (!kocVar.f) {
                kocVar.e.a(ge1Var, videoFrame);
            }
        }
        this.B0.set(videoFrame.getRotatedWidth());
        this.C0.set(videoFrame.getRotatedHeight());
    }
}
