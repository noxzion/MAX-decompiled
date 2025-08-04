package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class lt7 implements Parcelable {
    public static final Parcelable.Creator<lt7> CREATOR = new vf7(5);
    public final kt7 a;

    public lt7(kt7 kt7Var) {
        this.a = kt7Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        kt7 kt7Var = this.a;
        parcel.writeByte(kt7Var == null ? (byte) 1 : (byte) 0);
        if (kt7Var != null) {
            parcel.writeDouble(kt7Var.a);
            parcel.writeDouble(kt7Var.b);
            parcel.writeByte(kt7Var.c ? (byte) 1 : (byte) 0);
            parcel.writeByte(kt7Var.d ? (byte) 1 : (byte) 0);
            parcel.writeByte(kt7Var.e ? (byte) 1 : (byte) 0);
            parcel.writeInt(kt7Var.f);
            parcel.writeFloat(kt7Var.g);
            parcel.writeFloat(kt7Var.h);
            parcel.writeFloat(kt7Var.i);
        }
    }

    public lt7(Parcel parcel) {
        if (!r1g.A(parcel)) {
            kt7 kt7Var = new kt7();
            kt7Var.a = parcel.readDouble();
            kt7Var.b = parcel.readDouble();
            kt7Var.c = parcel.readByte() == 1;
            kt7Var.d = parcel.readByte() == 1;
            kt7Var.e = parcel.readByte() == 1;
            kt7Var.f = parcel.readInt();
            kt7Var.g = parcel.readFloat();
            kt7Var.h = parcel.readFloat();
            kt7Var.i = parcel.readFloat();
            this.a = new kt7(kt7Var);
            return;
        }
        this.a = null;
    }
}
