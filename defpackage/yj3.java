package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class yj3 implements Parcelable {
    public static final Parcelable.Creator<yj3> CREATOR = new w33(2);
    public final uj3 a;

    public yj3(uj3 uj3Var) {
        this.a = uj3Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        uj3 uj3Var = this.a;
        parcel.writeByte(uj3Var == null ? (byte) 1 : (byte) 0);
        if (uj3Var != null) {
            parcel.writeLong(uj3Var.a);
            parcel.writeLong(uj3Var.b);
            r1g.H(parcel, uj3Var.c);
            r1g.H(parcel, uj3Var.o);
            parcel.writeSerializable((Serializable) uj3Var.X);
            parcel.writeLong(uj3Var.Y);
            parcel.writeLong(uj3Var.Z);
            parcel.writeSerializable(uj3Var.w0);
            parcel.writeInt(hr1.t(uj3Var.x0));
            parcel.writeSerializable((Serializable) uj3Var.y0);
        }
    }

    public yj3(Parcel parcel) {
        if (!r1g.A(parcel)) {
            long j = parcel.readLong();
            long j2 = parcel.readLong();
            String strB = r1g.B(parcel);
            String strB2 = r1g.B(parcel);
            List list = (List) parcel.readSerializable();
            long j3 = parcel.readLong();
            long j4 = parcel.readLong();
            ln3 ln3Var = (ln3) parcel.readSerializable();
            int i = parcel.readInt();
            int i2 = 1;
            if (i == 1) {
                i2 = 2;
            } else if (i == 2) {
                i2 = 3;
            }
            List list2 = (List) parcel.readSerializable();
            this.a = new uj3(j, j2, strB, strB2, list, j3, j4, ln3Var, i2, list2 == null ? new ArrayList() : list2, null, null, null, null, null);
            return;
        }
        this.a = null;
    }
}
