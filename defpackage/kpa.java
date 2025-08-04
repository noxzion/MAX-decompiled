package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class kpa implements Parcelable {
    public static final Parcelable.Creator<kpa> CREATOR = new ch9(22);
    public final Uri X;
    public final Uri Y;
    public final Uri a;
    public final Uri b;
    public final jw3 c;
    public final js4 o;

    public kpa(Uri uri, Uri uri2, jw3 jw3Var, js4 js4Var, Uri uri3, Uri uri4) {
        this.a = uri;
        this.b = uri2;
        this.c = jw3Var;
        this.o = js4Var;
        this.X = uri3;
        this.Y = uri4;
    }

    public static Uri a(kpa kpaVar, tk7 tk7Var) {
        if (kpaVar == null) {
            return Uri.parse(tk7Var.a());
        }
        Uri uri = kpaVar.Y;
        if (uri != null) {
            return uri;
        }
        Uri uri2 = kpaVar.b;
        if (uri2 != null) {
            return uri2;
        }
        Uri uri3 = kpaVar.a;
        return uri3 != null ? uri3 : Uri.parse(tk7Var.a());
    }

    public static boolean b(kpa kpaVar, tk7 tk7Var) {
        if (kpaVar == null) {
            return false;
        }
        return (kpaVar.o == null && kpaVar.c == null && a(kpaVar, tk7Var).equals(Uri.parse(tk7Var.a()))) ? false : true;
    }

    public final mif c() {
        mif mifVar = new mif();
        mifVar.a = this.a;
        mifVar.b = this.b;
        mifVar.c = this.c;
        mifVar.o = this.o;
        mifVar.X = this.X;
        mifVar.Y = this.Y;
        return mifVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || kpa.class != obj.getClass()) {
            return false;
        }
        kpa kpaVar = (kpa) obj;
        if (Objects.equals(this.a, kpaVar.a) && Objects.equals(this.b, kpaVar.b) && Objects.equals(this.c, kpaVar.c) && Objects.equals(this.o, kpaVar.o) && Objects.equals(this.X, kpaVar.X)) {
            return Objects.equals(this.Y, kpaVar.Y);
        }
        return false;
    }

    public final int hashCode() {
        Uri uri = this.a;
        int iHashCode = (uri != null ? uri.hashCode() : 0) * 31;
        Uri uri2 = this.b;
        int iHashCode2 = (iHashCode + (uri2 != null ? uri2.hashCode() : 0)) * 31;
        jw3 jw3Var = this.c;
        int iHashCode3 = (iHashCode2 + (jw3Var != null ? jw3Var.hashCode() : 0)) * 31;
        js4 js4Var = this.o;
        int iHashCode4 = (iHashCode3 + (js4Var != null ? js4Var.hashCode() : 0)) * 31;
        Uri uri3 = this.X;
        int iHashCode5 = (iHashCode4 + (uri3 != null ? uri3.hashCode() : 0)) * 31;
        Uri uri4 = this.Y;
        return iHashCode5 + (uri4 != null ? uri4.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        parcel.writeParcelable(this.b, i);
        parcel.writeParcelable(this.c, i);
        parcel.writeParcelable(this.o, i);
        parcel.writeParcelable(this.X, i);
        parcel.writeParcelable(this.Y, i);
    }
}
