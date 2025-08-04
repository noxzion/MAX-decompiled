package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes.dex */
public class xu7 {
    public final f1g a;

    public xu7(f1g f1gVar) {
        this.a = f1gVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xu7)) {
            return false;
        }
        try {
            f1g f1gVar = this.a;
            f1g f1gVar2 = ((xu7) obj).a;
            d1g d1gVar = (d1g) f1gVar;
            Parcel parcelG0 = d1gVar.G0();
            u1g.c(parcelG0, f1gVar2);
            Parcel parcelR = d1gVar.R(parcelG0, 16);
            boolean z = parcelR.readInt() != 0;
            parcelR.recycle();
            return z;
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public final int hashCode() {
        try {
            d1g d1gVar = (d1g) this.a;
            Parcel parcelR = d1gVar.R(d1gVar.G0(), 17);
            int i = parcelR.readInt();
            parcelR.recycle();
            return i;
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
