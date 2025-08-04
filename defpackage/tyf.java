package defpackage;

import org.webrtc.PeerConnection;

/* loaded from: classes2.dex */
public final class tyf extends uv1 {
    public final /* synthetic */ int c;
    public final pf3 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tyf(zla zlaVar, pf3 pf3Var, int i) {
        super(zlaVar);
        this.c = i;
        switch (i) {
            case 1:
                super(zlaVar);
                this.o = pf3Var;
                break;
            default:
                this.o = pf3Var;
                break;
        }
    }

    @Override // defpackage.uv1
    public final void a(PeerConnection peerConnection) {
        switch (this.c) {
            case 0:
                this.o.accept(peerConnection);
                break;
            default:
                this.o.accept(peerConnection);
                break;
        }
    }
}
