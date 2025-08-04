package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
public final class v3a implements Parcelable {
    public static final Parcelable.Creator<v3a> CREATOR = new ch9(3);
    public final String a;
    public final int b;
    public final int c;
    public final Integer o;

    public v3a(int i, int i2, Integer num, String str) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.o = num;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v3a)) {
            return false;
        }
        v3a v3aVar = (v3a) obj;
        return hhd.f(this.a, v3aVar.a) && this.b == v3aVar.b && this.c == v3aVar.c && hhd.f(this.o, v3aVar.o);
    }

    public final int hashCode() {
        int iD = c3d.d(this.c, c3d.d(this.b, this.a.hashCode() * 31, 31), 31);
        Integer num = this.o;
        return iD + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "OneMeCountryModel(countryNameCode=" + this.a + ", countryPhoneCode=" + this.b + ", countryName=" + this.c + ", flagDrawable=" + this.o + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iIntValue;
        parcel.writeString(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        Integer num = this.o;
        if (num == null) {
            iIntValue = 0;
        } else {
            parcel.writeInt(1);
            iIntValue = num.intValue();
        }
        parcel.writeInt(iIntValue);
    }
}
