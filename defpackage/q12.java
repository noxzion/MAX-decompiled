package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class q12 extends yo6 {
    public static final Parcelable.Creator<q12> CREATOR = new h6(20);
    public final long X;
    public final long Y;
    public final yo6[] Z;
    public final String b;
    public final int c;
    public final int o;

    public q12(String str, int i, int i2, long j, long j2, yo6[] yo6VarArr) {
        super("CHAP");
        this.b = str;
        this.c = i;
        this.o = i2;
        this.X = j;
        this.Y = j2;
        this.Z = yo6VarArr;
    }

    @Override // defpackage.yo6, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || q12.class != obj.getClass()) {
            return false;
        }
        q12 q12Var = (q12) obj;
        return this.c == q12Var.c && this.o == q12Var.o && this.X == q12Var.X && this.Y == q12Var.Y && oze.a(this.b, q12Var.b) && Arrays.equals(this.Z, q12Var.Z);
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
        yo6[] yo6VarArr = this.Z;
        parcel.writeInt(yo6VarArr.length);
        for (yo6 yo6Var : yo6VarArr) {
            parcel.writeParcelable(yo6Var, 0);
        }
    }

    public q12(Parcel parcel) {
        super("CHAP");
        String string = parcel.readString();
        int i = oze.a;
        this.b = string;
        this.c = parcel.readInt();
        this.o = parcel.readInt();
        this.X = parcel.readLong();
        this.Y = parcel.readLong();
        int i2 = parcel.readInt();
        this.Z = new yo6[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.Z[i3] = (yo6) parcel.readParcelable(yo6.class.getClassLoader());
        }
    }
}
