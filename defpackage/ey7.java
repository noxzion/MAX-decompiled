package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class ey7 implements w29 {
    public static final Parcelable.Creator<ey7> CREATOR = new vf7(7);
    public final String a;
    public final byte[] b;
    public final int c;
    public final int o;

    public ey7(byte[] bArr, int i, int i2, String str) {
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.o = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ey7.class != obj.getClass()) {
            return false;
        }
        ey7 ey7Var = (ey7) obj;
        return this.a.equals(ey7Var.a) && Arrays.equals(this.b, ey7Var.b) && this.c == ey7Var.c && this.o == ey7Var.o;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + me4.d(527, 31, this.a)) * 31) + this.c) * 31) + this.o;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        return strValueOf.length() != 0 ? "mdta: key=".concat(strValueOf) : new String("mdta: key=");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeByteArray(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.o);
    }

    public ey7(Parcel parcel) {
        String string = parcel.readString();
        int i = mze.a;
        this.a = string;
        this.b = parcel.createByteArray();
        this.c = parcel.readInt();
        this.o = parcel.readInt();
    }
}
