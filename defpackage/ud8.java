package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class ud8 extends Binder implements pn6 {
    public final WeakReference c;
    public final Handler d;
    public final rd8 e;
    public final Set f;

    public ud8(vd8 vd8Var) {
        attachInterface(this, "androidx.media3.session.IMediaSessionService");
        this.c = new WeakReference(vd8Var);
        Context applicationContext = vd8Var.getApplicationContext();
        this.d = new Handler(applicationContext.getMainLooper());
        this.e = rd8.a(applicationContext);
        this.f = Collections.synchronizedSet(new HashSet());
    }

    public static pn6 k(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSessionService");
        if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof pn6)) {
            return (pn6) iInterfaceQueryLocalInterface;
        }
        on6 on6Var = new on6();
        on6Var.c = iBinder;
        return on6Var;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // defpackage.pn6
    public final void f0(hn6 hn6Var, Bundle bundle) {
        if (hn6Var == null || bundle == null) {
            return;
        }
        try {
            md3 md3VarA = md3.a(bundle);
            if (this.c.get() == null) {
                try {
                    hn6Var.c(0);
                    return;
                } catch (RemoteException unused) {
                    return;
                }
            }
            int callingPid = Binder.getCallingPid();
            int callingUid = Binder.getCallingUid();
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            if (callingPid == 0) {
                callingPid = md3VarA.d;
            }
            pd8 pd8Var = new pd8(md3VarA.c, callingPid, callingUid);
            boolean zB = this.e.b(pd8Var);
            this.f.add(hn6Var);
            try {
                this.d.post(new g88(1, this, hn6Var, pd8Var, md3VarA, zB));
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        } catch (RuntimeException e) {
            ez3.k0("Ignoring malformed Bundle for ConnectionRequest", e);
        }
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("androidx.media3.session.IMediaSessionService");
        }
        if (i == 1598968902) {
            parcel2.writeString("androidx.media3.session.IMediaSessionService");
            return true;
        }
        if (i != 3001) {
            return super.onTransact(i, parcel, parcel2, i2);
        }
        f0(z48.k(parcel.readStrongBinder()), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
        return true;
    }
}
