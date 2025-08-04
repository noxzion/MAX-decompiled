package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class a6d implements Parcelable {
    public static final Parcelable.Creator<a6d> CREATOR = new x3b(20);
    public final int a;
    public final mge b;
    public final int c;

    public a6d(int i, int i2, mge mgeVar) {
        this.a = i;
        this.b = mgeVar;
        this.c = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a6d)) {
            return false;
        }
        a6d a6dVar = (a6d) obj;
        return this.a == a6dVar.a && hhd.f(this.b, a6dVar.b) && this.c == a6dVar.c;
    }

    public final int hashCode() {
        return hr1.t(this.c) + c3d.e(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Button(id=");
        sb.append(this.a);
        sb.append(", caption=");
        sb.append(this.b);
        sb.append(", type=");
        int i = this.c;
        sb.append(i != 1 ? i != 2 ? "null" : "NEUTRAL" : "LINK");
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        parcel.writeInt(this.a);
        parcel.writeParcelable(this.b, i);
        int i2 = this.c;
        if (i2 == 1) {
            str = "LINK";
        } else {
            if (i2 != 2) {
                throw null;
            }
            str = "NEUTRAL";
        }
        parcel.writeString(str);
    }
}
