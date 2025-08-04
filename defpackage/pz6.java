package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class pz6 extends xo6 {
    public static final Parcelable.Creator<pz6> CREATOR = new ze6(10);
    public final String b;
    public final String c;
    public final String o;

    public pz6(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.o = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pz6.class != obj.getClass()) {
            return false;
        }
        pz6 pz6Var = (pz6) obj;
        return mze.a(this.c, pz6Var.c) && mze.a(this.b, pz6Var.b) && mze.a(this.o, pz6Var.o);
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.o;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // defpackage.xo6
    public final String toString() {
        String str = this.a;
        int iE = me4.e(23, str);
        String str2 = this.b;
        int iE2 = me4.e(iE, str2);
        String str3 = this.c;
        StringBuilder sb = new StringBuilder(me4.e(iE2, str3));
        sb.append(str);
        sb.append(": domain=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.o);
    }

    public pz6(Parcel parcel) {
        super("----");
        String string = parcel.readString();
        int i = mze.a;
        this.b = string;
        this.c = parcel.readString();
        this.o = parcel.readString();
    }
}
