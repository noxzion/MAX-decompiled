package defpackage;

import org.webrtc.NetworkMonitor;
import org.webrtc.PeerConnection;

/* loaded from: classes2.dex */
public final /* synthetic */ class gzc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ izc b;

    public /* synthetic */ gzc(izc izcVar, int i) {
        this.a = i;
        this.b = izcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        rl1 rl1Var;
        int i = this.a;
        izc izcVar = this.b;
        switch (i) {
            case 0:
                izcVar.getClass();
                if (NetworkMonitor.isOnline() && izcVar.M0.H0 && (rl1Var = izcVar.C0) != null) {
                    ((gx0) rl1Var).A(izcVar, PeerConnection.IceConnectionState.FAILED);
                    break;
                }
                break;
            default:
                if (izcVar.I()) {
                    iue iueVar = izcVar.M0;
                    if (iueVar.F0.C() != PeerConnection.IceConnectionState.CONNECTED) {
                        d59.d(iueVar.X, "SERVER_CONNECTION_TIMEOUT", "in");
                    }
                    if (iueVar.F0 != null) {
                        iueVar.F0.I(iueVar.C0);
                        break;
                    }
                }
                break;
        }
    }
}
