package defpackage;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.webrtc.EncodedImage;
import org.webrtc.EncoderCallback;
import org.webrtc.GlUtil;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import org.webrtc.VpxEncoderWrapper;

/* loaded from: classes2.dex */
public final class ty5 implements EncoderCallback, VideoSink {
    public final AtomicInteger A0;
    public volatile boolean B0;
    public volatile long C0;
    public final ufc X;
    public volatile VpxEncoderWrapper Y;
    public volatile hz5 Z;
    public final long a;
    public final long b;
    public final jr3 c;
    public final xwb o;
    public volatile hz5 w0;
    public volatile long x0;
    public final lje y0;
    public final lje z0;

    public ty5(xwb xwbVar, ufc ufcVar) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.a = timeUnit.toMillis(5L);
        this.b = timeUnit.toNanos(1L) / 10;
        this.A0 = new AtomicInteger(0);
        this.o = xwbVar;
        this.X = ufcVar;
        this.c = new jr3("SSFrameEncoder");
        this.y0 = new lje();
        this.z0 = new lje();
    }

    public final void a() {
        this.B0 = false;
        VpxEncoderWrapper vpxEncoderWrapper = this.Y;
        if (vpxEncoderWrapper != null) {
            vpxEncoderWrapper.release();
        }
        this.Y = null;
    }

    @Override // org.webrtc.EncoderCallback
    public final void onEncodedImage(EncodedImage encodedImage) {
        this.y0.a();
        EncodedImage.FrameType frameType = encodedImage.frameType;
        EncodedImage.FrameType frameType2 = EncodedImage.FrameType.VideoFrameKey;
        if (frameType == frameType2) {
            this.x0 = SystemClock.elapsedRealtime();
        }
        if (this.Z != null) {
            hz5 hz5Var = this.Z;
            if (!hz5Var.a) {
                encodedImage.release();
                return;
            }
            if (encodedImage.frameType == frameType2) {
                hz5Var.h = false;
            }
            hz5Var.c.add(encodedImage);
            hz5Var.d.addAndGet(encodedImage.buffer.remaining());
            hz5.b(hz5Var.g);
        }
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        hz5 hz5Var = this.w0;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        if (jElapsedRealtimeNanos < this.C0 + this.b) {
            return;
        }
        if ((hz5Var == null || (hz5Var.c.size() <= 15 && hz5Var.d.get() <= 4000000)) && this.A0.get() < 5) {
            try {
                VideoFrame.I420Buffer i420 = videoFrame.getBuffer().toI420();
                float rotation = videoFrame.getRotation() + 360;
                this.X.getClass();
                float f = (rotation + 0.0f) % 360.0f;
                this.o.log("SSFrameEncoder", "rotation angle = " + f);
                VideoFrame videoFrame2 = new VideoFrame(i420, (int) f, videoFrame.getTimestampNs());
                this.C0 = jElapsedRealtimeNanos;
                this.A0.incrementAndGet();
                this.c.c(new px4(this, hz5Var, videoFrame2, 6));
            } catch (GlUtil.GlOutOfMemoryException unused) {
                this.o.log("SSFrameEncoder", "gl oom @ toI420, skipping");
            }
        }
    }

    @Override // org.webrtc.EncoderCallback
    public final void onFrameDropped(int i) {
        this.z0.a();
    }
}
