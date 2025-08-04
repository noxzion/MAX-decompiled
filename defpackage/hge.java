package defpackage;

import android.os.Parcel;

/* loaded from: classes2.dex */
public final class hge extends mge {
    public static final gge CREATOR = new gge();
    public final int b;

    public hge(int i) {
        this.b = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof hge) && this.b == ((hge) obj).b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b);
    }

    public final String toString() {
        return wn6.j(new StringBuilder("Resource(resId="), this.b, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.b);
    }
}
