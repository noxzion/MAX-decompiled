package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class me7 implements ne7 {
    public static final me7 a = new me7();
    public static final Parcelable.Creator<me7> CREATOR = new ze6(29);

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof me7);
    }

    public final int hashCode() {
        return -939562363;
    }

    public final String toString() {
        return "UnknownFolderError";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(1);
    }
}
