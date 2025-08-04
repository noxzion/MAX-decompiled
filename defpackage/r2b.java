package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class r2b implements Parcelable {
    public static final Parcelable.Creator<r2b> CREATOR = new ch9(28);
    public final l2b a;

    public r2b(l2b l2bVar) {
        this.a = l2bVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        l2b l2bVar = this.a;
        parcel.writeInt(l2bVar.a);
        parcel.writeInt(l2bVar.b);
    }

    public r2b(Parcel parcel) {
        this.a = new l2b(parcel.readInt(), parcel.readInt());
    }
}
