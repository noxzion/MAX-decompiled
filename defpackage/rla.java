package defpackage;

import java.util.Iterator;
import java.util.List;
import org.webrtc.AudioTrack;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnection;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.VideoTrack;

/* loaded from: classes2.dex */
public final /* synthetic */ class rla implements pf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zla b;

    public /* synthetic */ rla(zla zlaVar, int i) {
        this.a = i;
        this.b = zlaVar;
    }

    @Override // defpackage.pf3
    public final void accept(Object obj) {
        xwb xwbVar;
        RtpTransceiver next;
        AudioTrack audioTrack;
        VideoTrack videoTrack;
        switch (this.a) {
            case 0:
                PeerConnection peerConnection = (PeerConnection) obj;
                zla zlaVar = this.b;
                zlaVar.u(peerConnection, false);
                zlaVar.k(peerConnection, false);
                break;
            default:
                PeerConnection peerConnection2 = (PeerConnection) obj;
                zla zlaVar2 = this.b;
                zlaVar2.getClass();
                List<RtpTransceiver> transceivers = peerConnection2.getTransceivers();
                RtpTransceiver rtpTransceiver = null;
                zlaVar2.g1 = null;
                zlaVar2.i1 = null;
                Iterator<RtpTransceiver> it = transceivers.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    xwbVar = zlaVar2.O0;
                    if (zHasNext) {
                        next = it.next();
                        if (next.getMid() != null && next.getMid().contains("s") && next.getMediaType() == MediaStreamTrack.MediaType.MEDIA_TYPE_AUDIO) {
                            xwbVar.log("PCRTCClient", "audioShareTransceiver found");
                        }
                    } else {
                        next = null;
                    }
                }
                d dVar = zlaVar2.I0;
                if (next != null) {
                    try {
                        next.setDirection(RtpTransceiver.RtpTransceiverDirection.SEND_ONLY);
                    } catch (Exception e) {
                        xwbVar.log("PCRTCClient", "audioShareTransceiver setDirection failed with error: " + e.getMessage());
                    }
                    jl7 jl7Var = (jl7) dVar.a().b;
                    if (jl7Var != null && (audioTrack = (AudioTrack) ((MediaStreamTrack) jl7Var.j.X)) != null) {
                        RtpSender sender = next.getSender();
                        zlaVar2.g1 = sender;
                        zlaVar2.F0.c(sender, "audio-share");
                        sender.setTrack(audioTrack, false);
                        xwbVar.log("PCRTCClient", "audioShareTransceiver setTrack, trackId = " + audioTrack.id());
                    }
                }
                Iterator<RtpTransceiver> it2 = transceivers.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        RtpTransceiver next2 = it2.next();
                        if (next2.getMid() != null && next2.getMid().contains("s") && next2.getMediaType() == MediaStreamTrack.MediaType.MEDIA_TYPE_VIDEO) {
                            xwbVar.log("PCRTCClient", "shareScreenTransceiver found");
                            rtpTransceiver = next2;
                        }
                    }
                }
                if (rtpTransceiver != null) {
                    try {
                        rtpTransceiver.setDirection(RtpTransceiver.RtpTransceiverDirection.SEND_ONLY);
                    } catch (Exception e2) {
                        xwbVar.log("PCRTCClient", "shareScreenTransceiver setDirection failed with error: " + e2.getMessage());
                    }
                    jl7 jl7Var2 = (jl7) dVar.a().b;
                    if (jl7Var2 != null && (videoTrack = (VideoTrack) ((MediaStreamTrack) jl7Var2.z.X)) != null) {
                        RtpSender sender2 = rtpTransceiver.getSender();
                        zlaVar2.F0.d(sender2, "screen-share", 30000, 2048000, null, false);
                        zlaVar2.i1 = sender2;
                        sender2.setTrack(videoTrack, false);
                        RtpSender rtpSender = zlaVar2.i1;
                        if (zlaVar2.v1 && rtpSender != null) {
                            rtpSender.setVideoEncoderObserver(new xp0((Object) zlaVar2, false));
                        }
                        xwbVar.log("PCRTCClient", "shareScreenTransceiver setTrack, trackId = " + videoTrack.id());
                        try {
                            zlaVar2.l(peerConnection2, false, true, zlaVar2.i1);
                        } catch (IllegalStateException e3) {
                            xwbVar.log("PCRTCClient", "IllegalStateException, " + zlaVar2 + " ex=" + e3);
                        } catch (Exception e4) {
                            xwbVar.log("PCRTCClient", "Exception, " + zlaVar2 + " ex=" + e4);
                        }
                    }
                }
                zlaVar2.v(peerConnection2);
                peerConnection2.createAnswer(new wla(zlaVar2, 1), zlaVar2.c1);
                break;
        }
    }
}
