package defpackage;

import org.webrtc.SessionDescription;

/* loaded from: classes2.dex */
public final class wla extends gwf {
    public final /* synthetic */ int c;
    public final /* synthetic */ zla o;

    public /* synthetic */ wla(zla zlaVar, int i) {
        this.c = i;
        this.o = zlaVar;
    }

    @Override // defpackage.gwf, org.webrtc.SdpObserver
    public final void onCreateFailure(String str) {
        switch (this.c) {
            case 0:
                this.o.h(str);
                break;
            default:
                this.o.h(str);
                break;
        }
    }

    @Override // defpackage.gwf, org.webrtc.SdpObserver
    public final void onCreateSuccess(SessionDescription sessionDescription) {
        switch (this.c) {
            case 0:
                this.o.m(sessionDescription);
                break;
            default:
                this.o.m(sessionDescription);
                break;
        }
    }
}
