package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class r12 extends xo6 {
    public static final Parcelable.Creator<r12> CREATOR = new h6(21);
    public final String[] X;
    public final xo6[] Y;
    public final String b;
    public final boolean c;
    public final boolean o;

    public r12(String str, boolean z, boolean z2, String[] strArr, xo6[] xo6VarArr) {
        super("CTOC");
        this.b = str;
        this.c = z;
        this.o = z2;
        this.X = strArr;
        this.Y = xo6VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r12.class != obj.getClass()) {
            return false;
        }
        r12 r12Var = (r12) obj;
        return this.c == r12Var.c && this.o == r12Var.o && mze.a(this.b, r12Var.b) && Arrays.equals(this.X, r12Var.X) && Arrays.equals(this.Y, r12Var.Y);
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
        xo6[] xo6VarArr = this.Y;
        parcel.writeInt(xo6VarArr.length);
        for (xo6 xo6Var : xo6VarArr) {
            parcel.writeParcelable(xo6Var, 0);
        }
    }

    public r12(Parcel parcel) {
        super("CTOC");
        String string = parcel.readString();
        int i = mze.a;
        this.b = string;
        this.c = parcel.readByte() != 0;
        this.o = parcel.readByte() != 0;
        this.X = parcel.createStringArray();
        int i2 = parcel.readInt();
        this.Y = new xo6[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            this.Y[i3] = (xo6) parcel.readParcelable(xo6.class.getClassLoader());
        }
    }
}
