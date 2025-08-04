package defpackage;

import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;

/* loaded from: classes.dex */
public final class nj7 implements cw9 {
    public final u5g a;
    public boolean b = false;

    public nj7(l2g l2gVar, u5g u5gVar) {
        this.a = u5gVar;
    }

    @Override // defpackage.cw9
    public final void a(Object obj) {
        u5g u5gVar = this.a;
        u5gVar.getClass();
        SignInHubActivity signInHubActivity = (SignInHubActivity) u5gVar.b;
        signInHubActivity.setResult(signInHubActivity.Q0, signInHubActivity.R0);
        signInHubActivity.finish();
        this.b = true;
    }

    public final String toString() {
        return this.a.toString();
    }
}
