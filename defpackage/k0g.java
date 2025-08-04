package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class k0g extends o3 {
    public static final Parcelable.Creator<k0g> CREATOR = new udf(8);
    public final int a;
    public final nd3 b;
    public final q0g c;

    public k0g(int i, nd3 nd3Var, q0g q0gVar) {
        this.a = i;
        this.b = nd3Var;
        this.c = q0gVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iN0 = ek8.n0(parcel, 20293);
        ek8.p0(parcel, 1, 4);
        parcel.writeInt(this.a);
        ek8.j0(parcel, 2, this.b, i);
        ek8.j0(parcel, 3, this.c, i);
        ek8.o0(parcel, iN0);
    }
}
