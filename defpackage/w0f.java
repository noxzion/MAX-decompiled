package defpackage;

import one.me.sdk.vendor.SystemServicesManager$PushTokenGeneratedListener;

/* loaded from: classes2.dex */
public final class w0f implements SystemServicesManager$PushTokenGeneratedListener {
    public final t97 a;
    public final t97 b;

    public w0f(w4 w4Var) {
        this.a = w4Var.d(zy9.class);
        this.b = w4Var.d(pk.class);
    }

    @Override // one.me.sdk.vendor.SystemServicesManager$PushTokenGeneratedListener
    public final void onPushTokenGenerated(String str) {
        kp0 kp0VarC = ((zy9) this.a.getValue()).c();
        if (!kp0VarC.a || kp0VarC.b) {
            return;
        }
        ((gy9) ((pk) this.b.getValue())).s();
    }
}
