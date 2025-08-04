package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class kc3 implements Parcelable {
    public static final Parcelable.Creator<kc3> CREATOR = new w33(1);
    public final int a;
    public final mge b;
    public final int c;
    public final boolean o;

    public kc3(int i, mge mgeVar, int i2, boolean z) {
        this.a = i;
        this.b = mgeVar;
        this.c = i2;
        this.o = z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kc3)) {
            return false;
        }
        kc3 kc3Var = (kc3) obj;
        return this.a == kc3Var.a && hhd.f(this.b, kc3Var.b) && this.c == kc3Var.c && this.o == kc3Var.o;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.o) + us8.h(this.c, c3d.e(Integer.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Button(id=");
        sb.append(this.a);
        sb.append(", caption=");
        sb.append(this.b);
        sb.append(", type=");
        int i = this.c;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "THEMED" : "PRIMARY" : "NEUTRAL" : "NEGATIVE");
        sb.append(", filledButton=");
        return hr1.j(sb, this.o, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        parcel.writeInt(this.a);
        parcel.writeParcelable(this.b, i);
        int i2 = this.c;
        if (i2 == 1) {
            str = "NEGATIVE";
        } else if (i2 == 2) {
            str = "NEUTRAL";
        } else if (i2 == 3) {
            str = "PRIMARY";
        } else {
            if (i2 != 4) {
                throw null;
            }
            str = "THEMED";
        }
        parcel.writeString(str);
        parcel.writeInt(this.o ? 1 : 0);
    }
}
