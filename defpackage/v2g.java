package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.internal.a;

/* loaded from: classes.dex */
public final class v2g extends a {
    public final kgd O0;
    public final kgd P0;
    public final kgd Q0;

    public v2g(Context context, Looper looper, h2d h2dVar, oa6 oa6Var, pa6 pa6Var) {
        super(context, looper, 23, h2dVar, oa6Var, pa6Var);
        this.O0 = new kgd(0);
        this.P0 = new kgd(0);
        this.Q0 = new kgd(0);
    }

    @Override // defpackage.ok
    public final int g() {
        return 11717000;
    }

    @Override // com.google.android.gms.common.internal.a
    public final IInterface l(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof g6g ? (g6g) iInterfaceQueryLocalInterface : new g6g(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", 2);
    }

    @Override // com.google.android.gms.common.internal.a
    public final ib5[] m() {
        return swb.c;
    }

    @Override // com.google.android.gms.common.internal.a
    public final String p() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // com.google.android.gms.common.internal.a
    public final String q() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // com.google.android.gms.common.internal.a
    public final void s() {
        System.currentTimeMillis();
        synchronized (this.O0) {
            this.O0.clear();
        }
        synchronized (this.P0) {
            this.P0.clear();
        }
        synchronized (this.Q0) {
            this.Q0.clear();
        }
    }

    @Override // com.google.android.gms.common.internal.a
    public final boolean t() {
        return true;
    }
}
