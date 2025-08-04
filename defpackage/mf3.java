package defpackage;

import org.webrtc.IceCandidate;
import org.webrtc.PeerConnection;

/* loaded from: classes2.dex */
public final /* synthetic */ class mf3 implements pf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mf3(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.pf3
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((Runnable) this.b).run();
                return;
            case 1:
                da4 da4Var = (da4) this.b;
                synchronized (da4Var.Y) {
                    try {
                        for (String str : da4Var.w0.keySet()) {
                            da4Var.u(str, (xm1) da4Var.w0.get(str), null);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 2:
                ((PeerConnection) obj).removeIceCandidates((IceCandidate[]) this.b);
                return;
            case 3:
                ((PeerConnection) obj).getStats(new ss8(13, (zrd) this.b));
                return;
            case 4:
                ((u16) this.b).invoke((ge1) obj);
                return;
            default:
                ((ihd) ((nhd) this.b)).a((ge1) obj);
                return;
        }
    }
}
