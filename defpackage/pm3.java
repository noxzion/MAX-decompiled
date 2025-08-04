package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import ru.ok.tamtam.nano.ProtoException;

/* loaded from: classes2.dex */
public final class pm3 implements Parcelable {
    public static final Parcelable.Creator<pm3> CREATOR = new w33(3);
    public final tf3 a;

    public pm3(tf3 tf3Var) {
        this.a = tf3Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        tf3 tf3Var = this.a;
        parcel.writeByte(tf3Var == null ? (byte) 1 : (byte) 0);
        if (tf3Var != null) {
            oi3 oi3Var = tf3Var.a;
            parcel.writeLong(oi3Var.b);
            byte[] bArrD = oi3Var.c.d();
            byte b = bArrD != null ? (byte) 1 : (byte) 0;
            parcel.writeByte(b);
            if (b != 0) {
                parcel.writeInt(bArrD.length);
                parcel.writeByteArray(bArrD);
            }
            parcel.writeParcelable(new r2b(oi3Var.o), i);
            parcel.writeByte(tf3Var.Y ? (byte) 1 : (byte) 0);
        }
    }

    public pm3(Parcel parcel) {
        try {
            byte[] bArr = null;
            if (!r1g.A(parcel)) {
                long j = parcel.readLong();
                boolean z = true;
                if (parcel.readByte() == 1) {
                    bArr = new byte[parcel.readInt()];
                    parcel.readByteArray(bArr);
                }
                ni3 ni3VarB = ni3.b(bArr);
                r2b r2bVar = (r2b) parcel.readParcelable(r2b.class.getClassLoader());
                if (parcel.readByte() != 1) {
                    z = false;
                }
                oi3 oi3Var = new oi3(j, ni3VarB, r2bVar.a);
                oae.a().getClass();
                this.a = new tf3(oi3Var, z, ((nqc) oae.b()).o());
                return;
            }
            this.a = null;
        } catch (ProtoException e) {
            throw new IllegalStateException(e);
        }
    }
}
