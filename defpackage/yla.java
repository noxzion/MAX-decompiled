package defpackage;

import org.webrtc.IceCandidate;
import org.webrtc.PeerConnection;
import org.webrtc.SessionDescription;

/* loaded from: classes2.dex */
public interface yla {
    void b(zla zlaVar, SessionDescription sessionDescription);

    void c(zla zlaVar);

    void d(zla zlaVar);

    void e();

    void f(String str);

    void g();

    void h(zla zlaVar, String str);

    void i(zla zlaVar, IceCandidate[] iceCandidateArr);

    void l(zla zlaVar, PeerConnection.SignalingState signalingState);

    void m(zla zlaVar, IceCandidate iceCandidate);

    void n(zla zlaVar, SessionDescription sessionDescription);

    void o(zla zlaVar, PeerConnection.IceConnectionState iceConnectionState);

    default void p(zla zlaVar, long j) {
    }

    void r(zla zlaVar);
}
