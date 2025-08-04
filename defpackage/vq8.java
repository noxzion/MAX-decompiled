package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class vq8 implements Parcelable {
    public static final Parcelable.Creator<vq8> CREATOR = new vf7(18);
    public final sq8 a;

    public vq8(sq8 sq8Var) {
        this.a = sq8Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        sq8 sq8Var = this.a;
        parcel.writeByte(sq8Var == null ? (byte) 1 : (byte) 0);
        if (sq8Var != null) {
            parcel.writeParcelable(new nr8(sq8Var.c), i);
            parcel.writeInt(sq8Var.a);
            parcel.writeLong(sq8Var.b);
            parcel.writeString(sq8Var.d);
            parcel.writeString(sq8Var.e);
            parcel.writeLong(sq8Var.f);
            parcel.writeLong(sq8Var.g);
        }
    }

    public vq8(Parcel parcel) {
        if (!r1g.A(parcel)) {
            this.a = new sq8(parcel.readInt(), parcel.readLong(), ((nr8) parcel.readParcelable(nr8.class.getClassLoader())).a, parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong());
        } else {
            this.a = null;
        }
    }
}
