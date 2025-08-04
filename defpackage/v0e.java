package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class v0e extends o3 {
    public static final Parcelable.Creator<v0e> CREATOR = new udf(19);
    public final s0e a;
    public final double b;

    public v0e(s0e s0eVar, double d) {
        if (d <= 0.0d) {
            throw new IllegalArgumentException("A style must be applied to some segments on a polyline.");
        }
        this.a = s0eVar;
        this.b = d;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iN0 = ek8.n0(parcel, 20293);
        ek8.j0(parcel, 2, this.a, i);
        ek8.p0(parcel, 3, 8);
        parcel.writeDouble(this.b);
        ek8.o0(parcel, iN0);
    }
}
