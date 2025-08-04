package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class qm7 extends o3 implements occ {
    public static final Parcelable.Creator<qm7> CREATOR = new udf(23);
    public final Status a;
    public final rm7 b;

    public qm7(Status status, rm7 rm7Var) {
        this.a = status;
        this.b = rm7Var;
    }

    @Override // defpackage.occ
    public final Status a() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iN0 = ek8.n0(parcel, 20293);
        ek8.j0(parcel, 1, this.a, i);
        ek8.j0(parcel, 2, this.b, i);
        ek8.o0(parcel, iN0);
    }
}
