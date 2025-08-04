package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.webrtc.MediaStream;
import org.webrtc.RtpReceiver;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import org.webrtc.VideoTrack;

/* loaded from: classes2.dex */
public final class da4 extends cf3 {
    public static final w8f[] y0 = {w8f.a, w8f.b};
    public final ConcurrentHashMap Y;
    public final HashMap Z;
    public final ConcurrentHashMap w0;
    public final ConcurrentHashMap x0;

    public da4(ula ulaVar, xwb xwbVar, qla qlaVar, gvf gvfVar) {
        super(ulaVar, xwbVar, qlaVar, gvfVar);
        this.Y = new ConcurrentHashMap();
        this.Z = new HashMap();
        this.w0 = new ConcurrentHashMap();
        this.x0 = new ConcurrentHashMap();
    }

    @Override // defpackage.rja
    public final void a(ge1 ge1Var, VideoFrame videoFrame) {
        it4 it4Var = new it4();
        it4Var.a = ge1Var;
        it4Var.b = w8f.b;
        List list = (List) this.Y.get(it4Var.a());
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((j8f) it.next()).a(videoFrame);
        }
    }

    @Override // defpackage.cf3
    public final void d() {
        ((ula) this.a).a("DefaultRemoteVideoTracks.clearRemoteVideoRenderers", new mf3(1, this));
    }

    @Override // defpackage.cf3
    public final void e(ge1 ge1Var, String str) {
        w8f[] w8fVarArr = y0;
        for (int i = 0; i < 2; i++) {
            w8f w8fVar = w8fVarArr[i];
            it4 it4Var = new it4();
            it4Var.b = w8fVar;
            it4Var.a = ge1Var;
            p(str, it4Var.a(), null);
        }
    }

    @Override // defpackage.cf3
    public final void f() {
        ((Handler) this.c).removeCallbacksAndMessages(null);
        synchronized (this.Y) {
            try {
                Iterator it = this.Y.values().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) it.next()).iterator();
                    while (it2.hasNext()) {
                        ((j8f) it2.next()).a = null;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ula ulaVar = (ula) this.a;
        ulaVar.a.i("DefaultRemoteVideoTracks.closeOnExecutor", new ds1(27, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cf3
    public final void k(RtpReceiver rtpReceiver, MediaStream[] mediaStreamArr) {
        ((ula) this.a).a("DefaultRemoteVideoTracks.handleVideoTracksOnExecutor", new ca4(this, rtpReceiver, mediaStreamArr, 0));
    }

    @Override // defpackage.cf3
    public final void p(final String str, final xm1 xm1Var, final List list) {
        ((ula) this.a).a("DefaultRemoteVideoTracks.setRemoteVideoRenderersOnExecutor", new pf3() { // from class: ba4
            @Override // defpackage.pf3
            public final void accept(Object obj) {
                this.a.u(str, xm1Var, list);
            }
        });
    }

    public final void u(String str, xm1 xm1Var, List list) {
        synchronized (this.Y) {
            try {
                VideoTrack videoTrack = (VideoTrack) this.Z.get(str);
                if (videoTrack == null) {
                    ((xwb) this.b).log("DefaultRemoteVideoTracks", "no " + xm1Var + " track");
                    return;
                }
                List<j8f> list2 = (List) this.Y.get(xm1Var);
                if (list2 == null) {
                    ((xwb) this.b).log("DefaultRemoteVideoTracks", "no renderers for " + xm1Var + " track");
                } else {
                    for (j8f j8fVar : list2) {
                        j8fVar.a = null;
                        try {
                            videoTrack.removeSink(j8fVar);
                        } catch (Exception unused) {
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        VideoSink videoSink = (VideoSink) it.next();
                        j8f j8fVar2 = new j8f();
                        j8fVar2.a = videoSink;
                        arrayList.add(j8fVar2);
                        if (xm1Var.a == w8f.a && !videoTrack.isDisposed()) {
                            videoTrack.addSink(j8fVar2);
                        }
                    }
                }
                xm1 xm1Var2 = (xm1) this.w0.get(str);
                if (xm1Var2 != null) {
                    this.w0.remove(str);
                    this.x0.remove(xm1Var2);
                }
                this.w0.put(str, xm1Var);
                this.x0.put(xm1Var, str);
                this.Y.put(xm1Var, Collections.unmodifiableList(arrayList));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
