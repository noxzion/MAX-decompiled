package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class qz6 extends yo6 {
    public static final Parcelable.Creator<qz6> CREATOR = new ze6(11);
    public final String b;
    public final String c;
    public final String o;

    public qz6(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.o = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || qz6.class != obj.getClass()) {
            return false;
        }
        qz6 qz6Var = (qz6) obj;
        return oze.a(this.c, qz6Var.c) && oze.a(this.b, qz6Var.b) && oze.a(this.o, qz6Var.o);
    }

    public final int hashCode() {
        String str = this.b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.o;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // defpackage.yo6
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.o);
    }

    public qz6(Parcel parcel) {
        super("----");
        String string = parcel.readString();
        int i = oze.a;
        this.b = string;
        this.c = parcel.readString();
        this.o = parcel.readString();
    }
}
