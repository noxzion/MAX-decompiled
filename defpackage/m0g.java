package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.a;

/* loaded from: classes.dex */
public final class m0g extends a {
    public final tee O0;

    public m0g(Context context, Looper looper, h2d h2dVar, tee teeVar, oa6 oa6Var, pa6 pa6Var) {
        super(context, looper, 270, h2dVar, oa6Var, pa6Var);
        this.O0 = teeVar;
    }

    @Override // defpackage.ok
    public final int g() {
        return 203400000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface l(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.service.IClientTelemetryService");
        return iInterfaceQueryLocalInterface instanceof i0g ? (i0g) iInterfaceQueryLocalInterface : new i0g(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService", 0);
    }

    @Override // com.google.android.gms.common.internal.a
    public final ib5[] m() {
        return kjd.q;
    }

    @Override // com.google.android.gms.common.internal.a
    public final Bundle n() {
        tee teeVar = this.O0;
        teeVar.getClass();
        Bundle bundle = new Bundle();
        String str = teeVar.a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String p() {
        return "com.google.android.gms.common.internal.service.IClientTelemetryService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String q() {
        return "com.google.android.gms.common.telemetry.service.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean r() {
        return true;
    }
}
