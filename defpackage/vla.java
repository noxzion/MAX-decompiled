package defpackage;

import org.webrtc.SessionDescription;

/* loaded from: classes2.dex */
public final class vla extends gwf {
    public final /* synthetic */ zla X;
    public final /* synthetic */ int c;
    public final /* synthetic */ SessionDescription o;

    public /* synthetic */ vla(zla zlaVar, SessionDescription sessionDescription, int i) {
        this.c = i;
        this.X = zlaVar;
        this.o = sessionDescription;
    }

    @Override // defpackage.gwf, org.webrtc.SdpObserver
    public final void onSetFailure(String str) {
        switch (this.c) {
            case 0:
                this.X.o(this.o, true, str);
                break;
            default:
                this.X.o(this.o, false, str);
                break;
        }
    }

    @Override // defpackage.gwf, org.webrtc.SdpObserver
    public final void onSetSuccess() {
        switch (this.c) {
            case 0:
                this.X.n(this.o, true);
                break;
            default:
                this.X.n(this.o, false);
                break;
        }
    }
}
