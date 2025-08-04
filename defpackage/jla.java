package defpackage;

import org.webrtc.MediaConstraints;
import org.webrtc.PeerConnection;

/* loaded from: classes2.dex */
public final /* synthetic */ class jla implements pf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zla b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ jla(zla zlaVar, boolean z, int i) {
        this.a = i;
        this.b = zlaVar;
        this.c = z;
    }

    @Override // defpackage.pf3
    public final void accept(Object obj) {
        PeerConnection peerConnection = (PeerConnection) obj;
        switch (this.a) {
            case 0:
                zla zlaVar = this.b;
                MediaConstraints mediaConstraints = zlaVar.c1;
                if (this.c) {
                    mediaConstraints = new MediaConstraints();
                    mediaConstraints.optional.addAll(zlaVar.c1.optional);
                    mediaConstraints.mandatory.addAll(zlaVar.c1.mandatory);
                    mediaConstraints.mandatory.add(new MediaConstraints.KeyValuePair("IceRestart", "true"));
                }
                peerConnection.createOffer(new wla(zlaVar, 0), mediaConstraints);
                break;
            default:
                zla zlaVar2 = this.b;
                boolean z = this.c;
                zlaVar2.u(peerConnection, z);
                zlaVar2.k(peerConnection, z);
                break;
        }
    }
}
