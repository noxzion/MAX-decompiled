package defpackage;

import android.os.SystemClock;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.webrtc.DataChannel;
import org.webrtc.IceCandidate;
import org.webrtc.MediaStream;
import org.webrtc.PeerConnection;
import org.webrtc.RtpReceiver;
import org.webrtc.VideoTrack;

/* loaded from: classes2.dex */
public final class ula implements PeerConnection.Observer {
    public final /* synthetic */ zla a;

    public /* synthetic */ ula(zla zlaVar) {
        this.a = zlaVar;
    }

    public void a(String str, pf3 pf3Var) {
        zla zlaVar = this.a;
        zlaVar.getClass();
        zlaVar.i(str, new tyf(zlaVar, pf3Var, 0));
    }

    @Override // org.webrtc.PeerConnection.Observer
    public void onAddStream(MediaStream mediaStream) {
        String string;
        zla zlaVar = this.a;
        xwb xwbVar = zlaVar.O0;
        StringBuilder sb = new StringBuilder("handlePeerConnectionAddStream, ");
        sb.append(zlaVar);
        sb.append(", stream =");
        sb.append(d59.c(mediaStream));
        sb.append(", video tracks=");
        List<VideoTrack> list = mediaStream.videoTracks;
        if (list == null || list.isEmpty()) {
            string = "[Ø]";
        } else {
            StringBuilder sb2 = new StringBuilder("[");
            boolean z = true;
            for (VideoTrack videoTrack : list) {
                if (!z) {
                    sb2.append(", ");
                }
                if (videoTrack != null) {
                    sb2.append(videoTrack.getClass().getSimpleName());
                    sb2.append('@');
                    sb2.append(System.identityHashCode(videoTrack));
                } else {
                    sb2.append((char) 216);
                }
                z = false;
            }
            sb2.append(']');
            string = sb2.toString();
        }
        sb.append(string);
        xwbVar.log("PCRTCClient", sb.toString());
    }

    @Override // org.webrtc.PeerConnection.Observer
    public void onAddTrack(RtpReceiver rtpReceiver, MediaStream[] mediaStreamArr) {
        String string;
        zla zlaVar = this.a;
        xwb xwbVar = zlaVar.O0;
        StringBuilder sb = new StringBuilder("handlePeerConnectionAddTrack, ");
        sb.append(zlaVar);
        sb.append(", receiver=");
        sb.append(rtpReceiver);
        sb.append(", streams=");
        boolean z = d59.a;
        if (mediaStreamArr == null || mediaStreamArr.length == 0) {
            string = "[Ø]";
        } else {
            StringBuilder sb2 = new StringBuilder("[");
            int length = mediaStreamArr.length;
            boolean z2 = true;
            int i = 0;
            while (i < length) {
                MediaStream mediaStream = mediaStreamArr[i];
                if (!z2) {
                    sb2.append(", ");
                }
                if (mediaStream != null) {
                    sb2.append(mediaStream.getClass().getSimpleName());
                    sb2.append('@');
                    sb2.append(System.identityHashCode(mediaStream));
                } else {
                    sb2.append((char) 216);
                }
                i++;
                z2 = false;
            }
            sb2.append(']');
            string = sb2.toString();
        }
        sb.append(string);
        xwbVar.log("PCRTCClient", sb.toString());
        rtpReceiver.SetObserver(new qla(zlaVar));
        zlaVar.t1.k(rtpReceiver, mediaStreamArr);
        zlaVar.G0.post(new hg9(zlaVar, 8, mediaStreamArr));
    }

    @Override // org.webrtc.PeerConnection.Observer
    public void onDataChannel(DataChannel dataChannel) {
        zla zlaVar = this.a;
        zlaVar.getClass();
        boolean zEquals = "animoji".equals(dataChannel.label());
        xwb xwbVar = zlaVar.O0;
        if (zEquals && zlaVar.z1 == 2) {
            az3 az3Var = new az3(dataChannel, xwbVar);
            ni niVar = zlaVar.z0;
            if (niVar != null) {
                az3 az3Var2 = niVar.c;
                if (az3Var2 != null) {
                    az3Var2.c(niVar);
                }
                niVar.c = az3Var;
                h2d h2dVar = niVar.b;
                ((AtomicInteger) h2dVar.X).set(0);
                ((AtomicInteger) h2dVar.Y).set(0);
                az3Var.a(niVar);
            }
            kj kjVar = zlaVar.x0;
            if (kjVar != null) {
                kjVar.d(az3Var);
            }
        }
        xwbVar.log("handlePeerConnectionDataChannel", "created channel: " + dataChannel.label() + "/" + dataChannel.id());
    }

    @Override // org.webrtc.PeerConnection.Observer
    public void onIceCandidate(IceCandidate iceCandidate) {
        zla zlaVar = this.a;
        zlaVar.getClass();
        zlaVar.O0.log("PCRTCClient", "handlePeerConnectionIceCandidate, " + zlaVar);
        zlaVar.i("onIceCandidate", new tyf(zlaVar, new nla(zlaVar, iceCandidate, 1), 1));
    }

    @Override // org.webrtc.PeerConnection.Observer
    public void onIceCandidatesRemoved(IceCandidate[] iceCandidateArr) {
        zla zlaVar = this.a;
        zlaVar.getClass();
        zlaVar.O0.log("PCRTCClient", "handlePeerConnectionIceCandidatesRemoved, " + zlaVar);
        zlaVar.i("onIceCandidatesRemoved", new tyf(zlaVar, new sla(zlaVar, 3, iceCandidateArr), 1));
    }

    @Override // org.webrtc.PeerConnection.Observer
    public void onIceConnectionChange(PeerConnection.IceConnectionState iceConnectionState) {
        zla zlaVar = this.a;
        zlaVar.getClass();
        zlaVar.O0.log("PCRTCClient", "handlePeerConnectionIceConnectionChange, " + zlaVar + " state=" + iceConnectionState);
        PeerConnection.IceConnectionState iceConnectionState2 = PeerConnection.IceConnectionState.CONNECTED;
        vn6 vn6Var = zlaVar.R0;
        if (iceConnectionState == iceConnectionState2) {
            vn6Var.a(true);
        } else if (iceConnectionState == PeerConnection.IceConnectionState.CLOSED) {
            vn6Var.a(false);
        }
        if (iceConnectionState == iceConnectionState2 && zlaVar.y0) {
            mac macVar = new mac(true);
            dhc dhcVar = zlaVar.S0;
            if (dhcVar != null) {
                dhcVar.d(new bhc(new bhc(macVar)));
            }
        }
        zlaVar.G0.post(new hg9(zlaVar, 7, iceConnectionState));
    }

    @Override // org.webrtc.PeerConnection.Observer
    public void onIceConnectionReceivingChange(boolean z) {
        this.a.getClass();
    }

    @Override // org.webrtc.PeerConnection.Observer
    public void onIceGatheringChange(PeerConnection.IceGatheringState iceGatheringState) {
        zla zlaVar = this.a;
        zlaVar.getClass();
        zlaVar.O0.log("PCRTCClient", "handlePeerConnectionIceGatheringChange, " + zlaVar + ", state=" + iceGatheringState);
        if (iceGatheringState == PeerConnection.IceGatheringState.GATHERING) {
            vn6 vn6Var = zlaVar.R0;
            vn6Var.getClass();
            vn6Var.e = SystemClock.elapsedRealtime();
        }
        zlaVar.i("onIceGatheringChange", new tyf(zlaVar, new sla(zlaVar, 0, iceGatheringState), 1));
    }

    @Override // org.webrtc.PeerConnection.Observer
    public void onRemoveStream(MediaStream mediaStream) {
        zla zlaVar = this.a;
        zlaVar.O0.log("PCRTCClient", "handlePeerConnectionRemoveStream, " + zlaVar + ", stream=" + d59.c(mediaStream));
    }

    @Override // org.webrtc.PeerConnection.Observer
    public void onRenegotiationNeeded() {
        zla zlaVar = this.a;
        zlaVar.getClass();
        zlaVar.O0.log("PCRTCClient", "handlePeerConnectionRenegotiationNeeded, " + zlaVar);
        zlaVar.G0.post(new ola(zlaVar, 4));
    }

    @Override // org.webrtc.PeerConnection.Observer
    public void onSignalingChange(PeerConnection.SignalingState signalingState) {
        zla zlaVar = this.a;
        zlaVar.getClass();
        zlaVar.O0.log("PCRTCClient", "handlePeerConnectionSignalingChange, " + zlaVar + ", state=" + signalingState);
        zlaVar.G0.post(new hg9(zlaVar, 6, signalingState));
    }
}
