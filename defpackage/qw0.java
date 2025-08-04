package defpackage;

import org.webrtc.AndroidVideoDecoder;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;

/* loaded from: classes2.dex */
public final /* synthetic */ class qw0 implements AndroidVideoDecoder.ErrorCallback, SignalingProvider {
    public final /* synthetic */ gx0 a;

    public /* synthetic */ qw0(gx0 gx0Var) {
        this.a = gx0Var;
    }

    @Override // org.webrtc.AndroidVideoDecoder.ErrorCallback
    public void error(Exception exc, String str) {
        gx0 gx0Var = this.a;
        gx0Var.getClass();
        gx0Var.Z0.logException("OKRTCCall", str, new IllegalStateException(str, exc));
    }

    @Override // ru.ok.android.externcalls.sdk.signaling.SignalingProvider
    public mfd getSignaling() {
        return this.a.Z;
    }
}
