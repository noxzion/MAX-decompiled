package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.webrtc.MediaStream;
import org.webrtc.RtpReceiver;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* loaded from: classes2.dex */
public final class vja extends cf3 {
    public final ConcurrentHashMap A0;
    public final ArrayList Y;
    public final ArrayList Z;
    public final ArrayList w0;
    public final HashMap x0;
    public final ConcurrentHashMap y0;
    public final ConcurrentHashMap z0;

    public vja(ula ulaVar, xwb xwbVar, qla qlaVar, gvf gvfVar) {
        super(ulaVar, xwbVar, qlaVar, gvfVar);
        this.Y = new ArrayList();
        this.Z = new ArrayList();
        this.w0 = new ArrayList();
        this.x0 = new HashMap();
        this.y0 = new ConcurrentHashMap();
        this.z0 = new ConcurrentHashMap();
        this.A0 = new ConcurrentHashMap();
    }

    @Override // defpackage.rja
    public final void a(ge1 ge1Var, VideoFrame videoFrame) {
        it4 it4Var = new it4();
        it4Var.a = ge1Var;
        it4Var.b = w8f.b;
        List list = (List) this.y0.get(it4Var.a());
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((VideoSink) it.next()).onFrame(videoFrame);
            }
        }
    }

    @Override // defpackage.cf3
    public final void d() {
        d59.e();
        this.y0.clear();
        this.x0.clear();
    }

    @Override // defpackage.cf3
    public final void e(ge1 ge1Var, String str) {
        d59.e();
        HashMap map = this.x0;
        Set set = (Set) map.get(ge1Var);
        if (set == null) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            this.y0.remove((xm1) it.next());
        }
        map.remove(ge1Var);
    }

    @Override // defpackage.cf3
    public final void f() {
        ((Handler) this.c).removeCallbacksAndMessages(null);
        ((ula) this.a).a.i("ParticipantsAgnosticRemoteVideoTracks.closeInternal", new eq6(22, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.cf3
    public final void k(RtpReceiver rtpReceiver, MediaStream[] mediaStreamArr) {
        ((ula) this.a).a("DefaultRemoteVideoTracks.handleVideoTracksOnExecutor", new ca4(this, rtpReceiver, mediaStreamArr, 1));
    }

    @Override // defpackage.cf3
    public final void p(String str, xm1 xm1Var, List list) {
        d59.e();
        ConcurrentHashMap concurrentHashMap = this.y0;
        HashMap map = this.x0;
        if (list == null) {
            concurrentHashMap.remove(xm1Var);
            Set set = (Set) map.get(xm1Var.b);
            if (set != null) {
                set.remove(xm1Var);
                return;
            }
            return;
        }
        concurrentHashMap.put(xm1Var, list);
        Set hashSet = (Set) map.get(xm1Var.b);
        if (hashSet == null) {
            hashSet = new HashSet();
            map.put(xm1Var.b, hashSet);
        }
        hashSet.add(xm1Var);
    }
}
