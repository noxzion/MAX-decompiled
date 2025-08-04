package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class ydf implements x29 {
    public static final Parcelable.Creator<ydf> CREATOR = new udf(0);
    public final String a;
    public final String b;

    public ydf(String str, String str2) {
        this.a = fja.C(str);
        this.b = str2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ydf ydfVar = (ydf) obj;
        return this.a.equals(ydfVar.a) && this.b.equals(ydfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + me4.d(527, 31, this.a);
    }

    public final String toString() {
        return "VC: " + this.a + "=" + this.b;
    }

    @Override // defpackage.x29
    public final void w(x78 x78Var) {
        String str;
        String str2 = this.a;
        str2.getClass();
        str = this.b;
        switch (str2) {
            case "ALBUM":
                x78Var.c = str;
                break;
            case "TITLE":
                x78Var.a = str;
                break;
            case "DESCRIPTION":
                x78Var.g = str;
                break;
            case "ALBUMARTIST":
                x78Var.d = str;
                break;
            case "ARTIST":
                x78Var.b = str;
                break;
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }

    public ydf(Parcel parcel) {
        String string = parcel.readString();
        int i = oze.a;
        this.a = string;
        this.b = parcel.readString();
    }
}
