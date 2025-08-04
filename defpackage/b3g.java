package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* loaded from: classes.dex */
public final class b3g extends vyf {
    public final m1g I0() {
        m1g m1gVar;
        Parcel parcelR = R(G0(), 4);
        IBinder strongBinder = parcelR.readStrongBinder();
        if (strongBinder == null) {
            m1gVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
            m1gVar = iInterfaceQueryLocalInterface instanceof m1g ? (m1g) iInterfaceQueryLocalInterface : new m1g(strongBinder, "com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate", 3);
        }
        parcelR.recycle();
        return m1gVar;
    }

    public final s4g J0(ks9 ks9Var) {
        s4g s4gVar;
        Parcel parcelG0 = G0();
        u1g.c(parcelG0, ks9Var);
        Parcel parcelR = R(parcelG0, 2);
        IBinder strongBinder = parcelR.readStrongBinder();
        if (strongBinder == null) {
            s4gVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IMapFragmentDelegate");
            s4gVar = iInterfaceQueryLocalInterface instanceof s4g ? (s4g) iInterfaceQueryLocalInterface : new s4g(strongBinder, "com.google.android.gms.maps.internal.IMapFragmentDelegate", 3);
        }
        parcelR.recycle();
        return s4gVar;
    }

    public final r4g K0() {
        r4g e4gVar;
        Parcel parcelR = R(G0(), 5);
        IBinder strongBinder = parcelR.readStrongBinder();
        int i = k4g.d;
        if (strongBinder == null) {
            e4gVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
            e4gVar = iInterfaceQueryLocalInterface instanceof r4g ? (r4g) iInterfaceQueryLocalInterface : new e4g(strongBinder, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate", 3);
        }
        parcelR.recycle();
        return e4gVar;
    }
}
