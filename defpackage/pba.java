package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class pba implements Parcelable {
    public static final Parcelable.Creator<pba> CREATOR = new ch9(5);
    public final int a;
    public final int b;
    public final int c;

    public /* synthetic */ pba(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 2 : i, 0, (i3 & 4) != 0 ? 0 : i2, 0);
    }

    public static pba a(pba pbaVar, int i, int i2, int i3, int i4) {
        if ((i4 & 1) != 0) {
            i = pbaVar.a;
        }
        if ((i4 & 2) != 0) {
            i2 = pbaVar.b;
        }
        if ((i4 & 4) != 0) {
            i3 = pbaVar.c;
        }
        pbaVar.getClass();
        return new pba(i, i2, i3, 0);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pba)) {
            return false;
        }
        pba pbaVar = (pba) obj;
        return this.a == pbaVar.a && this.b == pbaVar.b && this.c == pbaVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + c3d.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbM = hr1.m("ContainerParams(gravity=", wn6.j(new StringBuilder("ContainerGravity(value="), this.a, ")"), ", topMargin=");
        sbM.append(this.b);
        sbM.append(", bottomMargin=");
        return wn6.j(sbM, this.c, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
    }

    public pba(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }
}
