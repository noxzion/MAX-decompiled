package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class hzd implements Comparable, Parcelable {
    public static final Parcelable.Creator<hzd> CREATOR = new xkd(11);
    public final int a;
    public final int b;
    public final int c;

    public hzd() {
        this.a = -1;
        this.b = -1;
        this.c = -1;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        hzd hzdVar = (hzd) obj;
        int i = this.a - hzdVar.a;
        if (i != 0) {
            return i;
        }
        int i2 = this.b - hzdVar.b;
        return i2 == 0 ? this.c - hzdVar.c : i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hzd.class != obj.getClass()) {
            return false;
        }
        hzd hzdVar = (hzd) obj;
        return this.a == hzdVar.a && this.b == hzdVar.b && this.c == hzdVar.c;
    }

    public final int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(35);
        sb.append(this.a);
        sb.append(".");
        sb.append(this.b);
        sb.append(".");
        sb.append(this.c);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
    }

    public hzd(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }
}
