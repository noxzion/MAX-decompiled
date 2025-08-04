package defpackage;

import org.webrtc.VpxEncoderWrapper;

/* loaded from: classes2.dex */
public final /* synthetic */ class sy5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ty5 b;

    public /* synthetic */ sy5(ty5 ty5Var, int i) {
        this.a = i;
        this.b = ty5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        ty5 ty5Var = this.b;
        switch (i) {
            case 0:
                ty5Var.B0 = true;
                VpxEncoderWrapper vpxEncoderWrapper = new VpxEncoderWrapper();
                vpxEncoderWrapper.setConsumerCallback(ty5Var);
                ty5Var.Y = vpxEncoderWrapper;
                break;
            case 1:
                ty5Var.a();
                break;
            default:
                ty5Var.a();
                ty5Var.Z = null;
                ty5Var.w0 = null;
                break;
        }
    }
}
