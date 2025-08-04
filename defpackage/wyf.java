package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import org.apache.http.HttpStatus;

/* loaded from: classes.dex */
public final class wyf extends n06 {
    public final /* synthetic */ int f;

    public /* synthetic */ wyf(int i) {
        this.f = i;
    }

    @Override // defpackage.n06
    public ok h(Context context, Looper looper, h2d h2dVar, Object obj, oa6 oa6Var, pa6 pa6Var) {
        switch (this.f) {
            case 0:
                h2dVar.getClass();
                Integer num = (Integer) h2dVar.Z;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", (Account) h2dVar.a);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new dfd(context, looper, h2dVar, bundle, oa6Var, pa6Var);
            case 1:
                hr1.r(obj);
                throw null;
            case 2:
            case 4:
            default:
                return super.h(context, looper, h2dVar, obj, oa6Var, pa6Var);
            case 3:
                return new d4g(context, looper, 126, h2dVar, oa6Var, pa6Var);
            case 5:
                return new q5g(context, looper, h2dVar, (u60) obj, oa6Var, pa6Var);
            case 6:
                return new u3g(context, looper, h2dVar, (GoogleSignInOptions) obj, oa6Var, pa6Var);
        }
    }

    @Override // defpackage.n06
    public ok i(Context context, Looper looper, h2d h2dVar, Object obj, oa6 oa6Var, pa6 pa6Var) {
        switch (this.f) {
            case 2:
                return new m0g(context, looper, h2dVar, (tee) obj, oa6Var, pa6Var);
            case 4:
                return new v2g(context, looper, h2dVar, oa6Var, pa6Var);
            case 7:
                return new p2g(context, looper, HttpStatus.SC_MULTIPLE_CHOICES, h2dVar, oa6Var, pa6Var);
            default:
                return super.i(context, looper, h2dVar, obj, oa6Var, pa6Var);
        }
    }
}
