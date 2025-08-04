package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class xh8 implements Parcelable {
    public static final Parcelable.Creator<xh8> CREATOR = new vf7(15);
    public final b7d X;
    public final int a;
    public final mge b;
    public final d7d c;
    public final Integer o;

    public /* synthetic */ xh8(int i, hge hgeVar, Integer num) {
        this(i, hgeVar, d7d.a, num, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xh8)) {
            return false;
        }
        xh8 xh8Var = (xh8) obj;
        return this.a == xh8Var.a && hhd.f(this.b, xh8Var.b) && this.c == xh8Var.c && hhd.f(this.o, xh8Var.o) && hhd.f(this.X, xh8Var.X);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + c3d.e(Integer.hashCode(this.a) * 31, 31, this.b)) * 31;
        Integer num = this.o;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        b7d b7dVar = this.X;
        return iHashCode2 + (b7dVar != null ? b7dVar.hashCode() : 0);
    }

    public final String toString() {
        return "MemberListAction(id=" + this.a + ", text=" + this.b + ", type=" + this.c + ", startIconRes=" + this.o + ", endViewType=" + this.X + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iIntValue;
        parcel.writeInt(this.a);
        parcel.writeParcelable(this.b, i);
        parcel.writeString(this.c.name());
        Integer num = this.o;
        if (num == null) {
            iIntValue = 0;
        } else {
            parcel.writeInt(1);
            iIntValue = num.intValue();
        }
        parcel.writeInt(iIntValue);
        parcel.writeParcelable(this.X, i);
    }

    public xh8(int i, mge mgeVar, d7d d7dVar, Integer num, b7d b7dVar) {
        this.a = i;
        this.b = mgeVar;
        this.c = d7dVar;
        this.o = num;
        this.X = b7dVar;
    }
}
