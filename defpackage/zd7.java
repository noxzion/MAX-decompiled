package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class zd7 implements ne7 {
    public static final zd7 a = new zd7();
    public static final Parcelable.Creator<zd7> CREATOR = new ze6(17);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof zd7);
    }

    public final int hashCode() {
        return 1103229132;
    }

    public final String toString() {
        return "ItsYou";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(1);
    }
}
