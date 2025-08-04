package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.LinkedHashSet;
import java.util.List;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.RtpReceiver;
import org.webrtc.RtpSender;

/* loaded from: classes.dex */
public abstract class cf3 implements rja {
    public Object X;
    public final Object a;
    public final Object b;
    public final Object c;
    public Object o;

    public cf3(ula ulaVar, xwb xwbVar, qla qlaVar, gvf gvfVar) {
        this.a = ulaVar;
        this.b = xwbVar;
        this.o = qlaVar;
        this.c = new Handler(Looper.getMainLooper());
        this.X = gvfVar;
    }

    public abstract void b(MediaStream mediaStream, MediaStreamTrack mediaStreamTrack);

    public abstract void c(MediaStream mediaStream, MediaStreamTrack mediaStreamTrack);

    public abstract void d();

    public abstract void e(ge1 ge1Var, String str);

    public abstract void f();

    public abstract MediaSource g();

    public abstract MediaStreamTrack h(String str, MediaSource mediaSource);

    public abstract Object i();

    public String j() {
        return getClass().getSimpleName();
    }

    public abstract void k(RtpReceiver rtpReceiver, MediaStream[] mediaStreamArr);

    public void l() {
        MediaStreamTrack mediaStreamTrack = (MediaStreamTrack) this.X;
        xwb xwbVar = (xwb) this.c;
        if (mediaStreamTrack != null) {
            xwbVar.log(j(), this + ": An attempt to create track, while got one, ignore");
            return;
        }
        if (((MediaSource) this.o) != null) {
            xwbVar.log(j(), this + ": An attempt to create source, while got one, ignore");
            return;
        }
        MediaSource mediaSourceG = g();
        this.o = mediaSourceG;
        MediaStreamTrack mediaStreamTrackH = h((String) this.a, mediaSourceG);
        this.X = mediaStreamTrackH;
        b((MediaStream) this.b, mediaStreamTrackH);
    }

    public void m() {
        MediaStreamTrack mediaStreamTrack = (MediaStreamTrack) this.X;
        if (mediaStreamTrack != null) {
            c((MediaStream) this.b, mediaStreamTrack);
        }
        MediaStreamTrack mediaStreamTrack2 = (MediaStreamTrack) this.X;
        xwb xwbVar = (xwb) this.c;
        if (mediaStreamTrack2 != null) {
            mediaStreamTrack2.dispose();
            xwbVar.log(j(), this + ": " + d59.c(mediaStreamTrack2) + " was disposed");
        }
        this.X = null;
        MediaSource mediaSource = (MediaSource) this.o;
        if (mediaSource != null) {
            mediaSource.dispose();
            xwbVar.log(j(), this + ": " + d59.c(mediaSource) + " was disposed");
        }
        this.o = null;
    }

    public void n(oe3 oe3Var) {
        synchronized (this.c) {
            if (((LinkedHashSet) this.X).remove(oe3Var) && ((LinkedHashSet) this.X).isEmpty()) {
                s();
            }
        }
    }

    public void o(boolean z) {
        MediaStreamTrack mediaStreamTrack = (MediaStreamTrack) this.X;
        if (mediaStreamTrack != null) {
            mediaStreamTrack.setEnabled(z);
        }
    }

    public abstract void p(String str, xm1 xm1Var, List list);

    public void q(Object obj) {
        synchronized (this.c) {
            Object obj2 = this.o;
            if (obj2 == null || !obj2.equals(obj)) {
                this.o = obj;
                ((m30) ((duf) ((bee) this.a)).c).execute(new dr1(o23.s0((LinkedHashSet) this.X), 12, this));
            }
        }
    }

    public abstract void r();

    public abstract void s();

    public void t(RtpSender rtpSender) {
        MediaStreamTrack mediaStreamTrack = (MediaStreamTrack) this.X;
        if (rtpSender == null || mediaStreamTrack == null || rtpSender.track() == mediaStreamTrack) {
            return;
        }
        ((xwb) this.c).log(j(), this + ": bind " + d59.c(mediaStreamTrack) + " with " + d59.c(rtpSender));
        rtpSender.setTrack(mediaStreamTrack, false);
    }

    public cf3(String str, MediaStream mediaStream, xwb xwbVar) {
        this.a = str;
        this.b = mediaStream;
        this.c = xwbVar;
    }

    public cf3(Context context, duf dufVar) {
        this.a = dufVar;
        this.b = context.getApplicationContext();
        this.c = new Object();
        this.X = new LinkedHashSet();
    }
}
