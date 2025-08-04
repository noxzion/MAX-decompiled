package defpackage;

import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class tz2 implements View.OnFocusChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tz2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        switch (this.a) {
            case 0:
                wz2 wz2Var = (wz2) this.b;
                wz2Var.t(wz2Var.u());
                break;
            case 1:
                kp4 kp4Var = (kp4) this.b;
                kp4Var.l = z;
                kp4Var.q();
                if (!z) {
                    kp4Var.t(false);
                    kp4Var.m = false;
                    break;
                }
                break;
            default:
                if (!z) {
                    ((y7a) this.b).w0 = false;
                    break;
                }
                break;
        }
    }
}
