package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.internal.a;

/* loaded from: classes.dex */
public final class q3g extends v0g {
    public final IBinder g;
    public final /* synthetic */ a h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3g(a aVar, int i, IBinder iBinder, Bundle bundle) {
        super(aVar, i, bundle);
        this.h = aVar;
        this.g = iBinder;
    }

    @Override // defpackage.v0g
    public final void b(nd3 nd3Var) {
        k2e k2eVar = this.h.D0;
        if (k2eVar != null) {
            ((pa6) k2eVar.a).k(nd3Var);
        }
        System.currentTimeMillis();
    }

    @Override // defpackage.v0g
    public final boolean c() throws RemoteException {
        IInterface iInterfaceL;
        IBinder iBinder = this.g;
        try {
            a24.o(iBinder);
            String interfaceDescriptor = iBinder.getInterfaceDescriptor();
            a aVar = this.h;
            if (aVar.p().equals(interfaceDescriptor) && (iInterfaceL = aVar.l(iBinder)) != null && (a.u(aVar, 2, 4, iInterfaceL) || a.u(aVar, 3, 4, iInterfaceL))) {
                aVar.H0 = null;
                sbf sbfVar = aVar.C0;
                if (sbfVar == null) {
                    return true;
                }
                ((oa6) sbfVar.a).onConnected();
                return true;
            }
        } catch (RemoteException unused) {
        }
        return false;
    }
}
