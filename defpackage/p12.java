package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class p12 extends xo6 {
    public static final Parcelable.Creator<p12> CREATOR = new h6(19);
    public final long X;
    public final long Y;
    public final xo6[] Z;
    public final String b;
    public final int c;
    public final int o;

    public p12(String str, int i, int i2, long j, long j2, xo6[] xo6VarArr) {
        super("CHAP");
        this.b = str;
        this.c = i;
        this.o = i2;
        this.X = j;
        this.Y = j2;
        this.Z = xo6VarArr;
    }

    @Override // defpackage.xo6, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p12.class != obj.getClass()) {
            return false;
        }
        p12 p12Var = (p12) obj;
        return this.c == p12Var.c && this.o == p12Var.o && this.X == p12Var.X && this.Y == p12Var.Y && mze.a(this.b, p12Var.b) && Arrays.equals(this.Z, p12Var.Z);
    }

    public final int hashCode() {
        int i = (((((((527 + this.c) * 31) + this.o) * 31) + ((int) this.X)) * 31) + ((int) this.Y)) * 31;
        String str = this.b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.o);
        parcel.writeLong(this.X);
        parcel.writeLong(this.Y);
        xo6[] xo6VarArr = this.Z;
        parcel.writeInt(xo6VarArr.length);
        for (xo6 xo6Var : xo6VarArr) {
            parcel.writeParcelable(xo6Var, 0);
        }
    }

    public p12(Parcel parcel) {
        super("CHAP");
        String string = parcel.readString();
        int i = mze.a;
        this.b = string;
        this.c = parcel.readInt();
        this.o = parcel.readInt();
        this.X = parcel.readLong();
        this.Y = parcel.readLong();
        int i2 = parcel.readInt();
        this.Z = new xo6[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.Z[i3] = (xo6) parcel.readParcelable(xo6.class.getClassLoader());
        }
    }
}
