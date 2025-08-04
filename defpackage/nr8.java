package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class nr8 implements Parcelable {
    public static final Parcelable.Creator<nr8> CREATOR = new vf7(19);
    public final xm8 a;

    public nr8(xm8 xm8Var) {
        this.a = xm8Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        xm8 xm8Var = this.a;
        parcel.writeByte(xm8Var == null ? (byte) 1 : (byte) 0);
        if (xm8Var != null) {
            parcel.writeParcelable(new wo8(xm8Var.a), i);
            parcel.writeParcelable(new pm3(xm8Var.b), i);
            parcel.writeParcelable(new vq8(xm8Var.c), i);
            parcel.writeParcelable(new nr8(xm8Var.o), i);
        }
    }

    public nr8(Parcel parcel) {
        if (!r1g.A(parcel)) {
            vo8 vo8Var = ((wo8) parcel.readParcelable(wo8.class.getClassLoader())).a;
            tf3 tf3Var = ((pm3) parcel.readParcelable(pm3.class.getClassLoader())).a;
            sq8 sq8Var = ((vq8) parcel.readParcelable(vq8.class.getClassLoader())).a;
            nr8 nr8Var = (nr8) parcel.readParcelable(nr8.class.getClassLoader());
            oae.a().getClass();
            nqc nqcVar = (nqc) oae.b();
            this.a = new xm8(vo8Var, tf3Var, sq8Var, nr8Var.a, ((n1b) nqcVar.getAccessor().c(n1b.class)).c(vo8Var), (ir8) nqcVar.getAccessor().c(ir8.class), (os8) nqcVar.getAccessor().c(os8.class), (ho2) nqcVar.getAccessor().c(ho2.class));
            return;
        }
        this.a = null;
    }
}
