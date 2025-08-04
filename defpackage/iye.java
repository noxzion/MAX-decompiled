package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class iye extends xo6 {
    public static final Parcelable.Creator<iye> CREATOR = new xkd(21);
    public final String b;
    public final String c;

    public iye(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || iye.class != obj.getClass()) {
            return false;
        }
        iye iyeVar = (iye) obj;
        return this.a.equals(iyeVar.a) && mze.a(this.b, iyeVar.b) && mze.a(this.c, iyeVar.c);
    }

    public final int hashCode() {
        int iD = me4.d(527, 31, this.a);
        String str = this.b;
        int iHashCode = (iD + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // defpackage.xo6
    public final String toString() {
        String str = this.a;
        int iE = me4.e(6, str);
        String str2 = this.c;
        StringBuilder sb = new StringBuilder(me4.e(iE, str2));
        sb.append(str);
        sb.append(": url=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public iye(Parcel parcel) {
        String string = parcel.readString();
        int i = mze.a;
        super(string);
        this.b = parcel.readString();
        this.c = parcel.readString();
    }
}
