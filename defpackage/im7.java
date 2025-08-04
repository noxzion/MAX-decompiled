package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class im7 implements Parcelable {
    public static final Parcelable.Creator<im7> CREATOR = new vf7(4);
    public final hm7 a;

    public im7(hm7 hm7Var) {
        this.a = hm7Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        hm7 hm7Var = this.a;
        parcel.writeByte(hm7Var == null ? (byte) 1 : (byte) 0);
        if (hm7Var != null) {
            parcel.writeByte(hm7Var.a ? (byte) 1 : (byte) 0);
            parcel.writeByte(hm7Var.b ? (byte) 1 : (byte) 0);
            parcel.writeInt(hr1.t(hm7Var.c));
            parcel.writeInt(hr1.t(hm7Var.d));
            parcel.writeInt(hm7Var.e.ordinal());
            parcel.writeLong(hm7Var.h);
            parcel.writeByte(hm7Var.i ? (byte) 1 : (byte) 0);
            parcel.writeByte(hm7Var.f ? (byte) 1 : (byte) 0);
            parcel.writeByte(hm7Var.g ? (byte) 1 : (byte) 0);
            parcel.writeByte(hm7Var.j ? (byte) 1 : (byte) 0);
            parcel.writeByte(hm7Var.k ? (byte) 1 : (byte) 0);
            parcel.writeByte(hm7Var.l ? (byte) 1 : (byte) 0);
            parcel.writeByte(hm7Var.m ? (byte) 1 : (byte) 0);
            parcel.writeByte(hm7Var.n ? (byte) 1 : (byte) 0);
            parcel.writeLong(hm7Var.o);
            parcel.writeLong(hm7Var.p);
            parcel.writeLong(hm7Var.q);
            parcel.writeByte(hm7Var.r ? (byte) 1 : (byte) 0);
        }
    }

    public im7(Parcel parcel) {
        if (!r1g.A(parcel)) {
            fm7 fm7Var = new fm7();
            fm7Var.a = parcel.readByte() == 1;
            fm7Var.b = parcel.readByte() == 1;
            fm7Var.c = hr1.w(3)[parcel.readInt()];
            fm7Var.d = hr1.w(3)[parcel.readInt()];
            fm7Var.e = gm7.values()[parcel.readInt()];
            fm7Var.f = parcel.readByte() == 1;
            fm7Var.g = parcel.readByte() == 1;
            fm7Var.h = parcel.readLong();
            fm7Var.i = parcel.readByte() == 1;
            fm7Var.j = parcel.readByte() == 1;
            fm7Var.k = parcel.readByte() == 1;
            fm7Var.l = parcel.readByte() == 1;
            fm7Var.m = parcel.readByte() == 1;
            fm7Var.n = parcel.readByte() == 1;
            fm7Var.o = parcel.readLong();
            fm7Var.p = parcel.readLong();
            fm7Var.q = parcel.readLong();
            fm7Var.r = parcel.readByte() == 1;
            this.a = new hm7(fm7Var);
            return;
        }
        this.a = null;
    }
}
