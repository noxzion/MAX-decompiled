package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class q2f extends r2f {
    public static final Parcelable.Creator<q2f> CREATOR = new xkd(24);
    public final n2f a;

    public q2f(n2f n2fVar) {
        this.a = n2fVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a.name());
    }
}
