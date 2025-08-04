package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.NoSuchElementException;
import ru.ok.tamtam.nano.ProtoException;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public final class wo8 implements Parcelable {
    public static final Parcelable.Creator<wo8> CREATOR = new vf7(17);
    public final vo8 a;

    public wo8(vo8 vo8Var) {
        this.a = vo8Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        vo8 vo8Var = this.a;
        parcel.writeByte(vo8Var == null ? (byte) 1 : (byte) 0);
        if (vo8Var != null) {
            parcel.writeLong(vo8Var.b);
            parcel.writeLong(vo8Var.c);
            parcel.writeLong(vo8Var.o);
            parcel.writeLong(vo8Var.X);
            parcel.writeLong(vo8Var.Y);
            parcel.writeLong(vo8Var.Z);
            r1g.H(parcel, vo8Var.w0);
            parcel.writeLong(vo8Var.x0);
            parcel.writeInt(vo8Var.y0.a);
            parcel.writeInt(vo8Var.z0.a);
            parcel.writeLong(vo8Var.A0);
            r1g.H(parcel, vo8Var.B0);
            r1g.H(parcel, vo8Var.C0);
            jj7 jj7Var = vo8Var.D0;
            byte[] byteArray = jj7Var != null ? gr8.toByteArray(b.f(jj7Var)) : null;
            byte b = byteArray != null ? (byte) 1 : (byte) 0;
            parcel.writeByte(b);
            if (b != 0) {
                parcel.writeInt(byteArray.length);
                parcel.writeByteArray(byteArray);
            }
            parcel.writeInt(vo8Var.J0);
            parcel.writeLong(vo8Var.F0);
            parcel.writeInt(vo8Var.E0);
            parcel.writeParcelable(new wo8(vo8Var.G0), 0);
            parcel.writeString(vo8Var.H0);
            parcel.writeString(vo8Var.I0);
            parcel.writeByte(vo8Var.K0 ? (byte) 1 : (byte) 0);
            parcel.writeInt(vo8Var.L0);
            parcel.writeInt(vo8Var.M0);
            parcel.writeInt(us8.e(vo8Var.Z0));
            parcel.writeLong(vo8Var.N0);
            parcel.writeLong(vo8Var.O0);
            parcel.writeParcelable(new wo8(vo8Var.P0), 0);
            parcel.writeInt(vo8Var.Q0);
            parcel.writeLong(vo8Var.R0);
            parcel.writeInt(vo8Var.S0);
            parcel.writeInt(vo8Var.T0);
            parcel.writeLong(vo8Var.U0);
            List list = vo8Var.V0;
            byte[] bArrB = list != null ? gp8.b(list) : null;
            byte b2 = bArrB == null ? (byte) 0 : (byte) 1;
            parcel.writeByte(b2);
            if (b2 != 0) {
                parcel.writeInt(bArrB.length);
                parcel.writeByteArray(bArrB);
            }
            parcel.writeByte(vo8Var.n() ? (byte) 1 : (byte) 0);
            if (vo8Var.n()) {
                nd4 nd4Var = vo8Var.X0;
                parcel.writeLong(nd4Var.a);
                parcel.writeByte(nd4Var.b ? (byte) 1 : (byte) 0);
            }
        }
    }

    public wo8(Parcel parcel) throws ProtoException {
        byte[] bArr;
        byte[] bArr2;
        ArrayList arrayListA;
        wo8 wo8Var;
        ArrayList arrayList;
        long j;
        nd4 nd4Var;
        if (!r1g.A(parcel)) {
            long j2 = parcel.readLong();
            long j3 = parcel.readLong();
            long j4 = parcel.readLong();
            long j5 = parcel.readLong();
            long j6 = parcel.readLong();
            long j7 = parcel.readLong();
            String strB = r1g.B(parcel);
            long j8 = parcel.readLong();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            long j9 = parcel.readLong();
            String strB2 = r1g.B(parcel);
            String strB3 = r1g.B(parcel);
            if (parcel.readByte() == 1) {
                bArr = new byte[parcel.readInt()];
                parcel.readByteArray(bArr);
            } else {
                bArr = null;
            }
            jj7 jj7VarB = fu7.b(bArr);
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            long j10 = parcel.readLong();
            wo8 wo8Var2 = (wo8) parcel.readParcelable(wo8.class.getClassLoader());
            String string = parcel.readString();
            String string2 = parcel.readString();
            boolean z = parcel.readByte() == 1;
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            long j11 = parcel.readLong();
            long j12 = parcel.readLong();
            wo8 wo8Var3 = (wo8) parcel.readParcelable(wo8.class.getClassLoader());
            int i8 = parcel.readInt();
            long j13 = parcel.readLong();
            int i9 = parcel.readInt();
            int i10 = parcel.readInt();
            long j14 = parcel.readLong();
            boolean z2 = z;
            if (parcel.readByte() == 1) {
                bArr2 = new byte[parcel.readInt()];
                parcel.readByteArray(bArr2);
            } else {
                bArr2 = null;
            }
            if (bArr2 != null) {
                try {
                    Protos.MessageElements messageElements = new Protos.MessageElements();
                    gr8.mergeFrom(messageElements, bArr2);
                    arrayListA = gp8.a(messageElements);
                } catch (Exception unused) {
                }
            } else {
                arrayListA = null;
            }
            if (parcel.readByte() == 1) {
                try {
                    wo8Var = wo8Var2;
                    try {
                        arrayList = arrayListA;
                        try {
                            j = j4;
                            try {
                                nd4Var = new nd4(parcel.readLong(), parcel.readByte() == 1);
                            } catch (Exception unused2) {
                            }
                        } catch (Exception unused3) {
                        }
                    } catch (Exception unused4) {
                        arrayList = arrayListA;
                    }
                } catch (Exception unused5) {
                }
            } else {
                arrayList = arrayListA;
                wo8Var = wo8Var2;
                j = j4;
                nd4Var = null;
            }
            yr8 yr8Var = new yr8(Collections.emptyList(), 0, null);
            bp8.b.getClass();
            bp8 bp8VarT = s59.t(i);
            ls8[] ls8VarArrValues = ls8.values();
            int length = ls8VarArrValues.length;
            int i11 = 0;
            while (i11 < length) {
                ls8 ls8Var = ls8VarArrValues[i11];
                ls8[] ls8VarArr = ls8VarArrValues;
                if (ls8Var.a == i2) {
                    this.a = new vo8(j2, j3, j8, j, j5, j6, j7, strB, bp8VarT, ls8Var, j9, strB2, strB3, jj7VarB, i3, i4, j10, wo8Var.a, string, string2, z2, i5, i6, us8.a(i7), j11, j12, wo8Var3.a, i8, j13, i9, i10, j14, arrayList, yr8Var, nd4Var);
                    return;
                } else {
                    i11++;
                    ls8VarArrValues = ls8VarArr;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        }
        this.a = null;
    }
}
