package defpackage;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes.dex */
public final class azf implements h0g {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ Bundle b;
    public final /* synthetic */ Bundle c;
    public final /* synthetic */ yha d;

    public azf(yha yhaVar, Activity activity, Bundle bundle, Bundle bundle2) {
        this.d = yhaVar;
        this.a = activity;
        this.b = bundle;
        this.c = bundle2;
    }

    @Override // defpackage.h0g
    public final int a() {
        return 0;
    }

    @Override // defpackage.h0g
    public final void b() {
        v2b v2bVar = (v2b) this.d.a;
        Activity activity = this.a;
        Bundle bundle = this.c;
        v2bVar.getClass();
        GoogleMapOptions googleMapOptions = (GoogleMapOptions) this.b.getParcelable("MapOptions");
        try {
            Bundle bundle2 = new Bundle();
            h2g.I(bundle, bundle2);
            s4g s4gVar = (s4g) v2bVar.c;
            ks9 ks9Var = new ks9(activity);
            Parcel parcelG0 = s4gVar.G0();
            u1g.c(parcelG0, ks9Var);
            u1g.b(parcelG0, googleMapOptions);
            u1g.b(parcelG0, bundle2);
            s4gVar.H0(parcelG0, 2);
            h2g.I(bundle2, bundle);
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
