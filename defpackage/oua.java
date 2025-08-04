package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class oua implements x29 {
    public static final Parcelable.Creator<oua> CREATOR = new ch9(25);
    public final int X;
    public final int Y;
    public final int Z;
    public final int a;
    public final String b;
    public final String c;
    public final int o;
    public final byte[] w0;

    public oua(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.o = i2;
        this.X = i3;
        this.Y = i4;
        this.Z = i5;
        this.w0 = bArr;
    }

    public static oua a(ija ijaVar) {
        int iG = ijaVar.g();
        String strL = c49.l(ijaVar.s(ijaVar.g(), f22.a));
        String strS = ijaVar.s(ijaVar.g(), f22.c);
        int iG2 = ijaVar.g();
        int iG3 = ijaVar.g();
        int iG4 = ijaVar.g();
        int iG5 = ijaVar.g();
        int iG6 = ijaVar.g();
        byte[] bArr = new byte[iG6];
        ijaVar.e(0, bArr, iG6);
        return new oua(iG, strL, strS, iG2, iG3, iG4, iG5, bArr);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || oua.class != obj.getClass()) {
            return false;
        }
        oua ouaVar = (oua) obj;
        return this.a == ouaVar.a && this.b.equals(ouaVar.b) && this.c.equals(ouaVar.c) && this.o == ouaVar.o && this.X == ouaVar.X && this.Y == ouaVar.Y && this.Z == ouaVar.Z && Arrays.equals(this.w0, ouaVar.w0);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.w0) + ((((((((me4.d(me4.d((527 + this.a) * 31, 31, this.b), 31, this.c) + this.o) * 31) + this.X) * 31) + this.Y) * 31) + this.Z) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }

    @Override // defpackage.x29
    public final void w(x78 x78Var) {
        x78Var.b(this.a, this.w0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.o);
        parcel.writeInt(this.X);
        parcel.writeInt(this.Y);
        parcel.writeInt(this.Z);
        parcel.writeByteArray(this.w0);
    }

    public oua(Parcel parcel) {
        this.a = parcel.readInt();
        String string = parcel.readString();
        int i = oze.a;
        this.b = string;
        this.c = parcel.readString();
        this.o = parcel.readInt();
        this.X = parcel.readInt();
        this.Y = parcel.readInt();
        this.Z = parcel.readInt();
        this.w0 = parcel.createByteArray();
    }
}
