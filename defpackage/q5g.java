package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.util.Base64;
import com.google.android.gms.common.internal.a;

/* loaded from: classes.dex */
public final class q5g extends a {
    public final u60 O0;

    public q5g(Context context, Looper looper, h2d h2dVar, u60 u60Var, oa6 oa6Var, pa6 pa6Var) {
        super(context, looper, 68, h2dVar, oa6Var, pa6Var);
        u60Var = u60Var == null ? u60.o : u60Var;
        it4 it4Var = new it4();
        it4Var.b = Boolean.FALSE;
        it4Var.a = u60Var.a;
        it4Var.b = Boolean.valueOf(u60Var.b);
        it4Var.c = u60Var.c;
        byte[] bArr = new byte[16];
        s1g.a.nextBytes(bArr);
        it4Var.c = Base64.encodeToString(bArr, 11);
        this.O0 = new u60(it4Var);
    }

    @Override // defpackage.ok
    public final int g() {
        return 12800000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface l(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.credentials.internal.ICredentialsService");
        return iInterfaceQueryLocalInterface instanceof l6g ? (l6g) iInterfaceQueryLocalInterface : new l6g(iBinder, "com.google.android.gms.auth.api.credentials.internal.ICredentialsService", 4);
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle n() {
        u60 u60Var = this.O0;
        u60Var.getClass();
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", u60Var.a);
        bundle.putBoolean("force_save_dialog", u60Var.b);
        bundle.putString("log_session_id", u60Var.c);
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String p() {
        return "com.google.android.gms.auth.api.credentials.internal.ICredentialsService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String q() {
        return "com.google.android.gms.auth.api.credentials.service.START";
    }
}
