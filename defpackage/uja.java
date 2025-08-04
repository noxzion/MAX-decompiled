package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* loaded from: classes2.dex */
public final class uja implements VideoSink {
    public final String a;
    public long b = -1;
    public final /* synthetic */ vja c;

    public uja(vja vjaVar, String str) {
        this.c = vjaVar;
        this.a = str;
    }

    @Override // org.webrtc.VideoSink
    public final void onFrame(VideoFrame videoFrame) {
        Long compactParticipantId = videoFrame.getCompactParticipantId();
        if (compactParticipantId == null) {
            compactParticipantId = -1L;
        }
        if (compactParticipantId.longValue() != this.b) {
            this.b = compactParticipantId.longValue();
            if (compactParticipantId.longValue() == -1) {
                compactParticipantId = null;
            }
            vja vjaVar = this.c;
            ConcurrentHashMap concurrentHashMap = vjaVar.z0;
            String str = this.a;
            xm1 xm1Var = (xm1) concurrentHashMap.get(str);
            ConcurrentHashMap concurrentHashMap2 = vjaVar.A0;
            ConcurrentHashMap concurrentHashMap3 = vjaVar.z0;
            if (xm1Var != null) {
                concurrentHashMap3.remove(str, xm1Var);
                concurrentHashMap2.remove(xm1Var, str);
            }
            if (compactParticipantId != null) {
                xm1 xm1Var2 = (xm1) ((ConcurrentHashMap) ((gvf) vjaVar.X).b).get(Integer.valueOf((int) compactParticipantId.longValue()));
                if (xm1Var2 != null) {
                    concurrentHashMap3.put(str, xm1Var2);
                    concurrentHashMap2.put(xm1Var2, str);
                }
            }
        }
    }
}
