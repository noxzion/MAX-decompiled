package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class wdf implements w29 {
    public static final Parcelable.Creator<wdf> CREATOR = new xkd(28);
    public final String a;
    public final String b;

    public wdf(String str, String str2) {
        this.a = str;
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
        wdf wdfVar = (wdf) obj;
        return this.a.equals(wdfVar.a) && this.b.equals(wdfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + me4.d(527, 31, this.a);
    }

    @Override // defpackage.w29
    public final void p(w78 w78Var) {
        String str;
        String str2 = this.a;
        str2.getClass();
        str = this.b;
        switch (str2) {
            case "ALBUM":
                w78Var.c = str;
                break;
            case "TITLE":
                w78Var.a = str;
                break;
            case "DESCRIPTION":
                w78Var.g = str;
                break;
            case "ALBUMARTIST":
                w78Var.d = str;
                break;
            case "ARTIST":
                w78Var.b = str;
                break;
        }
    }

    public final String toString() {
        String str = this.a;
        int iE = me4.e(5, str);
        String str2 = this.b;
        StringBuilder sb = new StringBuilder(me4.e(iE, str2));
        sb.append("VC: ");
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
    }

    public wdf(Parcel parcel) {
        String string = parcel.readString();
        int i = mze.a;
        this.a = string;
        this.b = parcel.readString();
    }
}
