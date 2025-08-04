package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class ne9 implements Parcelable {
    public static final Parcelable.Creator<ne9> CREATOR = new vf7(29);
    public final int a;
    public final boolean b;
    public final boolean c;

    public ne9(me9 me9Var) {
        this.a = me9Var.a;
        this.b = me9Var.b;
        this.c = me9Var.c;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeByte(this.b ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.c ? (byte) 1 : (byte) 0);
    }

    public ne9(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readByte() != 0;
        this.c = parcel.readByte() != 0;
    }
}
