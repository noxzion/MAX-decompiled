package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class v7f extends w7f {
    public static final Parcelable.Creator<v7f> CREATOR = new xkd(26);
    public final qjb a;

    public v7f(qjb qjbVar) {
        this.a = qjbVar;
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
