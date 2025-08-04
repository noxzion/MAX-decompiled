package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public abstract class bdc implements Parcelable {
    public static final Parcelable.Creator<bdc> CREATOR = new udf(28);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        t0g t0gVar = (t0g) this;
        parcel.writeParcelable(t0gVar.a, 0);
        parcel.writeInt(t0gVar.b ? 1 : 0);
    }
}
