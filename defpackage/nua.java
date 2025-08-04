package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class nua implements w29 {
    public static final Parcelable.Creator<nua> CREATOR = new ch9(24);
    public final int X;
    public final int Y;
    public final int Z;
    public final int a;
    public final String b;
    public final String c;
    public final int o;
    public final byte[] w0;

    public nua(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.o = i2;
        this.X = i3;
        this.Y = i4;
        this.Z = i5;
        this.w0 = bArr;
    }

    public static nua a(yze yzeVar) {
        int iH = yzeVar.h();
        String strT = yzeVar.t(yzeVar.h(), f22.a);
        String strT2 = yzeVar.t(yzeVar.h(), f22.c);
        int iH2 = yzeVar.h();
        int iH3 = yzeVar.h();
        int iH4 = yzeVar.h();
        int iH5 = yzeVar.h();
        int iH6 = yzeVar.h();
        byte[] bArr = new byte[iH6];
        yzeVar.g(0, bArr, iH6);
        return new nua(iH, strT, strT2, iH2, iH3, iH4, iH5, bArr);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nua.class != obj.getClass()) {
            return false;
        }
        nua nuaVar = (nua) obj;
        return this.a == nuaVar.a && this.b.equals(nuaVar.b) && this.c.equals(nuaVar.c) && this.o == nuaVar.o && this.X == nuaVar.X && this.Y == nuaVar.Y && this.Z == nuaVar.Z && Arrays.equals(this.w0, nuaVar.w0);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.w0) + ((((((((me4.d(me4.d((527 + this.a) * 31, 31, this.b), 31, this.c) + this.o) * 31) + this.X) * 31) + this.Y) * 31) + this.Z) * 31);
    }

    @Override // defpackage.w29
    public final void p(w78 w78Var) {
        w78Var.a(this.a, this.w0);
    }

    public final String toString() {
        String str = this.b;
        int iE = me4.e(32, str);
        String str2 = this.c;
        StringBuilder sb = new StringBuilder(me4.e(iE, str2));
        sb.append("Picture: mimeType=");
        sb.append(str);
        sb.append(", description=");
        sb.append(str2);
        return sb.toString();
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

    public nua(Parcel parcel) {
        this.a = parcel.readInt();
        String string = parcel.readString();
        int i = mze.a;
        this.b = string;
        this.c = parcel.readString();
        this.o = parcel.readInt();
        this.X = parcel.readInt();
        this.Y = parcel.readInt();
        this.Z = parcel.readInt();
        this.w0 = parcel.createByteArray();
    }
}
