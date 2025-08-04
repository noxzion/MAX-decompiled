package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class ejb implements Parcelable {
    public static final Parcelable.Creator<ejb> CREATOR = new x3b(8);
    public final long X;
    public final String Y;
    public final long Z;
    public final long a;
    public final String b;
    public final long c;
    public final Long o;
    public final ti2 w0;

    public ejb(long j, String str, long j2, Long l, long j3, String str2, long j4, ti2 ti2Var) {
        this.a = j;
        this.b = str;
        this.c = j2;
        this.o = l;
        this.X = j3;
        this.Y = str2;
        this.Z = j4;
        this.w0 = ti2Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ejb)) {
            return false;
        }
        ejb ejbVar = (ejb) obj;
        return this.a == ejbVar.a && hhd.f(this.b, ejbVar.b) && this.c == ejbVar.c && hhd.f(this.o, ejbVar.o) && this.X == ejbVar.X && hhd.f(this.Y, ejbVar.Y) && this.Z == ejbVar.Z && this.w0 == ejbVar.w0;
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iM = sxe.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        Long l = this.o;
        int iM2 = sxe.m((iM + (l == null ? 0 : l.hashCode())) * 31, 31, this.X);
        String str2 = this.Y;
        return this.w0.hashCode() + sxe.m((iM2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.Z);
    }

    public final String toString() {
        return "PushInfo(pushId=" + this.a + ", eventKey=" + this.b + ", chatServerId=" + this.c + ", chatId=" + this.o + ", messageServerId=" + this.X + ", pushType=" + this.Y + ", createdTime=" + this.Z + ", chatType=" + this.w0 + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeString(this.b);
        parcel.writeLong(this.c);
        Long l = this.o;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
        parcel.writeLong(this.X);
        parcel.writeString(this.Y);
        parcel.writeLong(this.Z);
        this.w0.writeToParcel(parcel, i);
    }
}
