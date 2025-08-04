package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.fragment.app.a;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes.dex */
public final class jzf implements h0g {
    public final /* synthetic */ Bundle a;
    public final /* synthetic */ yha b;

    public jzf(yha yhaVar, Bundle bundle) {
        this.b = yhaVar;
        this.a = bundle;
    }

    @Override // defpackage.h0g
    public final int a() {
        return 1;
    }

    @Override // defpackage.h0g
    public final void b() {
        v2b v2bVar = (v2b) this.b.a;
        Bundle bundle = this.a;
        v2bVar.getClass();
        try {
            Bundle bundle2 = new Bundle();
            h2g.I(bundle, bundle2);
            Bundle bundle3 = ((a) v2bVar.b).Z;
            if (bundle3 != null && bundle3.containsKey("MapOptions")) {
                h2g.J(bundle2, "MapOptions", bundle3.getParcelable("MapOptions"));
            }
            s4g s4gVar = (s4g) v2bVar.c;
            Parcel parcelG0 = s4gVar.G0();
            u1g.b(parcelG0, bundle2);
            s4gVar.H0(parcelG0, 3);
            h2g.I(bundle2, bundle);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
