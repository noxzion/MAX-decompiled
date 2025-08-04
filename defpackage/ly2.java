package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes.dex */
public final class ly2 {
    public final i5g a;

    public ly2(i5g i5gVar) {
        a24.o(i5gVar);
        this.a = i5gVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ly2)) {
            return false;
        }
        try {
            i5g i5gVar = this.a;
            i5g i5gVar2 = ((ly2) obj).a;
            z4g z4gVar = (z4g) i5gVar;
            Parcel parcelG0 = z4gVar.G0();
            u1g.c(parcelG0, i5gVar2);
            Parcel parcelR = z4gVar.R(parcelG0, 17);
            boolean z = parcelR.readInt() != 0;
            parcelR.recycle();
            return z;
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public final int hashCode() {
        try {
            z4g z4gVar = (z4g) this.a;
            Parcel parcelR = z4gVar.R(z4gVar.G0(), 18);
            int i = parcelR.readInt();
            parcelR.recycle();
            return i;
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
