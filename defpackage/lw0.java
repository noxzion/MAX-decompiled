package defpackage;

import java.util.Iterator;
import org.webrtc.EglBase;
import org.webrtc.PeerConnectionFactory;

/* loaded from: classes2.dex */
public final /* synthetic */ class lw0 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ gx0 b;

    public /* synthetic */ lw0(gx0 gx0Var, int i) {
        this.a = i;
        this.b = gx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                gx0 gx0Var = this.b;
                if (gx0Var.E0) {
                    return;
                }
                Iterator it = gx0Var.u1.iterator();
                if (it.hasNext()) {
                    hr1.r(it.next());
                    throw null;
                }
                return;
            case 1:
                gx0 gx0Var2 = this.b;
                gx0Var2.w0.post(new lw0(gx0Var2, 3));
                return;
            case 2:
                gx0 gx0Var3 = this.b;
                if (gx0Var3.E0) {
                    return;
                }
                int iC = gx0Var3.p1.c();
                boolean z = true;
                if (iC != 2 && iC != 1) {
                    z = false;
                }
                cc9 cc9Var = gx0Var3.C1;
                if (z == cc9Var.f) {
                    return;
                }
                gx0Var3.Z0.log("OKRTCCall", "onLocalMediaStreamChanged, media settings video enabled state (" + cc9Var.f + ") != camera video enabled state (" + z + "). Let us update media settings");
                gx0Var3.G(z);
                return;
            case 3:
                gx0 gx0Var4 = this.b;
                xwb xwbVar = gx0Var4.Z0;
                EglBase eglBase = gx0Var4.B0;
                try {
                    xwbVar.log("OKRTCCall", "Releasing " + d59.c(eglBase));
                    eglBase.release();
                    xwbVar.log("OKRTCCall", d59.c(eglBase) + " was released");
                    return;
                } catch (Exception e) {
                    xwbVar.reportException("OKRTCCall", "release.egl", e);
                    return;
                }
            default:
                gx0 gx0Var5 = this.b;
                gx0Var5.getClass();
                try {
                    PeerConnectionFactory peerConnectionFactory = gx0Var5.o1.d;
                    if (peerConnectionFactory == null) {
                        return;
                    }
                    peerConnectionFactory.clearDumpRequests();
                    return;
                } catch (Throwable th) {
                    gx0Var5.Z0.logException("OKRTCCall", "Error stopping local audio dump", th);
                    return;
                }
        }
    }

    public /* synthetic */ lw0(gx0 gx0Var, boolean z) {
        this.a = 0;
        this.b = gx0Var;
    }
}
