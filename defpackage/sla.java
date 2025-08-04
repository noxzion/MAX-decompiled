package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.webrtc.IceCandidate;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnection;
import org.webrtc.StatsObserver;
import org.webrtc.VideoEncoderObserver;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants;

/* loaded from: classes2.dex */
public final /* synthetic */ class sla implements pf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sla(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.pf3
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                zla zlaVar = (zla) this.b;
                zlaVar.getClass();
                PeerConnection.IceGatheringState iceGatheringState = PeerConnection.IceGatheringState.GATHERING;
                PeerConnection.IceGatheringState iceGatheringState2 = (PeerConnection.IceGatheringState) this.c;
                if (iceGatheringState2 == iceGatheringState) {
                    zlaVar.Y0 = SystemClock.elapsedRealtime();
                }
                if (iceGatheringState2 == PeerConnection.IceGatheringState.COMPLETE) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(zlaVar.toString());
                    sb.append(": iceGatheringState=");
                    ArrayList arrayList = zlaVar.j1;
                    sb.append(arrayList.size());
                    sb.append(" ");
                    sb.append(arrayList);
                    zlaVar.O0.log("PCRTCClient", sb.toString());
                    if (zlaVar.l1) {
                        boolean z = false;
                        zlaVar.l1 = false;
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            IceCandidate iceCandidate = (IceCandidate) it.next();
                            if (iceCandidate.sdp.contains("typ srflx") || iceCandidate.sdp.contains("typ prflx") || iceCandidate.sdp.contains("typ relay")) {
                                z = true;
                            }
                        }
                        if (!z) {
                            zlaVar.N0.log(tqd.app_event, "rtc.no.stun.candidates", (String) null);
                            break;
                        }
                    }
                }
                break;
            case 1:
                PeerConnection peerConnection = (PeerConnection) obj;
                zla zlaVar2 = (zla) this.b;
                zlaVar2.getClass();
                if (((x7f) this.c).c != 0) {
                    zlaVar2.k(peerConnection, false);
                    break;
                } else {
                    zlaVar2.u(peerConnection, false);
                    break;
                }
            case 2:
                zla zlaVar3 = (zla) this.b;
                zlaVar3.getClass();
                if (!((PeerConnection) obj).getStats((StatsObserver) this.c, (MediaStreamTrack) null)) {
                    zlaVar3.O0.log("PCRTCClient", zlaVar3.toString() + ": failed to get stats");
                    break;
                }
                break;
            case 3:
                zla zlaVar4 = (zla) this.b;
                zlaVar4.getClass();
                StringBuilder sb2 = new StringBuilder("❄ -> removed ice candidates: ");
                IceCandidate[] iceCandidateArr = (IceCandidate[]) this.c;
                sb2.append(Arrays.toString(iceCandidateArr));
                zlaVar4.O0.log("PCRTCClient", sb2.toString());
                zlaVar4.G0.post(new hg9(zlaVar4, 10, iceCandidateArr));
                break;
            case 4:
                ((PeerConnection) obj).setConfiguration(((zla) this.b).g((List) this.c));
                break;
            case 5:
                xp0 xp0Var = (xp0) this.b;
                xp0Var.getClass();
                boolean zIsHardwareAccelerated = ((VideoEncoderObserver.EncoderInfo) this.c).isHardwareAccelerated();
                zla zlaVar5 = (zla) xp0Var.b;
                if (!zIsHardwareAccelerated) {
                    zlaVar5.k1.m(Float.valueOf(zlaVar5.w1), Float.valueOf(zlaVar5.x1));
                    break;
                } else {
                    zlaVar5.k1.m(null, null);
                    break;
                }
            default:
                WaitingRoomParticipants.loadWaitingParticipantIdsPageSingle$lambda$6$lambda$4((WaitingRoomParticipants) this.b, (nhd) this.c, (kn1) obj);
                break;
        }
    }
}
