package defpackage;

import org.webrtc.MediaStreamTrack;
import org.webrtc.RtpReceiver;

/* loaded from: classes2.dex */
public final /* synthetic */ class qla implements RtpReceiver.Observer {
    public final /* synthetic */ zla a;

    public /* synthetic */ qla(zla zlaVar) {
        this.a = zlaVar;
    }

    @Override // org.webrtc.RtpReceiver.Observer
    public void onFirstPacketReceived(MediaStreamTrack.MediaType mediaType) {
        zla zlaVar = this.a;
        zlaVar.G0.post(new ola(zlaVar, 5));
    }
}
