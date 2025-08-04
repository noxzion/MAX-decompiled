package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class z7c implements Parcelable {
    public static final Parcelable.Creator<z7c> CREATOR = new x3b(11);
    public final Long X;
    public final String a;
    public final String b;
    public final String c;
    public final String o;

    public z7c(String str, String str2, String str3, String str4, Long l) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.o = str4;
        this.X = l;
    }

    public static z7c a(z7c z7cVar, Long l) {
        String str = z7cVar.a;
        String str2 = z7cVar.b;
        String str3 = z7cVar.c;
        String str4 = z7cVar.o;
        z7cVar.getClass();
        return new z7c(str, str2, str3, str4, l);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z7c)) {
            return false;
        }
        z7c z7cVar = (z7c) obj;
        return hhd.f(this.a, z7cVar.a) && hhd.f(this.b, z7cVar.b) && hhd.f(this.c, z7cVar.c) && hhd.f(this.o, z7cVar.o) && hhd.f(this.X, z7cVar.X);
    }

    public final int hashCode() {
        int iD = me4.d(me4.d(me4.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.o);
        Long l = this.X;
        return iD + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "RegistrationData(token=" + this.a + ", phone=" + this.b + ", name=" + this.c + ", surname=" + this.o + ", photoId=" + this.X + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeString(this.o);
        Long l = this.X;
        if (l == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeLong(l.longValue());
        }
    }
}
