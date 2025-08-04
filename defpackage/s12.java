package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class s12 extends yo6 {
    public static final Parcelable.Creator<s12> CREATOR = new h6(22);
    public final String[] X;
    public final yo6[] Y;
    public final String b;
    public final boolean c;
    public final boolean o;

    public s12(String str, boolean z, boolean z2, String[] strArr, yo6[] yo6VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.o = z2;
        this.X = strArr;
        this.Y = yo6VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || s12.class != obj.getClass()) {
            return false;
        }
        s12 s12Var = (s12) obj;
        return this.c == s12Var.c && this.o == s12Var.o && oze.a(this.b, s12Var.b) && Arrays.equals(this.X, s12Var.X) && Arrays.equals(this.Y, s12Var.Y);
    }

    public final int hashCode() {
        int i = (((527 + (this.c ? 1 : 0)) * 31) + (this.o ? 1 : 0)) * 31;
        String str = this.b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
        parcel.writeStringArray(this.X);
        yo6[] yo6VarArr = this.Y;
        parcel.writeInt(yo6VarArr.length);
        for (yo6 yo6Var : yo6VarArr) {
            parcel.writeParcelable(yo6Var, 0);
        }
    }

    public s12(Parcel parcel) {
        super("CTOC");
        String string = parcel.readString();
        int i = oze.a;
        this.b = string;
        this.c = parcel.readByte() != 0;
        this.o = parcel.readByte() != 0;
        this.X = parcel.createStringArray();
        int i2 = parcel.readInt();
        this.Y = new yo6[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.Y[i3] = (yo6) parcel.readParcelable(yo6.class.getClassLoader());
        }
    }
}
