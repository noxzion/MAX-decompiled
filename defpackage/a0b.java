package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* loaded from: classes.dex */
public final class a0b {
    public final k1g a;

    public a0b(k1g k1gVar) {
        a24.o(k1gVar);
        this.a = k1gVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a0b)) {
            return false;
        }
        try {
            k1g k1gVar = this.a;
            k1g k1gVar2 = ((a0b) obj).a;
            i1g i1gVar = (i1g) k1gVar;
            Parcel parcelG0 = i1gVar.G0();
            u1g.c(parcelG0, k1gVar2);
            Parcel parcelR = i1gVar.R(parcelG0, 15);
            boolean z = parcelR.readInt() != 0;
            parcelR.recycle();
            return z;
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }

    public final int hashCode() {
        try {
            i1g i1gVar = (i1g) this.a;
            Parcel parcelR = i1gVar.R(i1gVar.G0(), 16);
            int i = parcelR.readInt();
            parcelR.recycle();
            return i;
        } catch (RemoteException e) {
            throw new RuntimeRemoteException(e);
        }
    }
}
