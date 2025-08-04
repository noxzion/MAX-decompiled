package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public final class fca implements Parcelable {
    public static final Parcelable.Creator<fca> CREATOR = new ch9(6);
    public static final fca Z = new fca(wba.a, "", null, cca.a, new pba(0, 0, 7), rba.b);
    public final pba X;
    public final tba Y;
    public final zba a;
    public final CharSequence b;
    public final CharSequence c;
    public final eca o;

    public fca(zba zbaVar, CharSequence charSequence, CharSequence charSequence2, eca ecaVar, pba pbaVar, tba tbaVar) {
        this.a = zbaVar;
        this.b = charSequence;
        this.c = charSequence2;
        this.o = ecaVar;
        this.X = pbaVar;
        this.Y = tbaVar;
    }

    public static fca a(fca fcaVar, zba zbaVar, CharSequence charSequence, CharSequence charSequence2, eca ecaVar, pba pbaVar, tba tbaVar, int i) {
        if ((i & 1) != 0) {
            zbaVar = fcaVar.a;
        }
        zba zbaVar2 = zbaVar;
        if ((i & 2) != 0) {
            charSequence = fcaVar.b;
        }
        CharSequence charSequence3 = charSequence;
        if ((i & 4) != 0) {
            charSequence2 = fcaVar.c;
        }
        CharSequence charSequence4 = charSequence2;
        if ((i & 8) != 0) {
            ecaVar = fcaVar.o;
        }
        eca ecaVar2 = ecaVar;
        if ((i & 16) != 0) {
            pbaVar = fcaVar.X;
        }
        pba pbaVar2 = pbaVar;
        if ((i & 32) != 0) {
            tbaVar = fcaVar.Y;
        }
        fcaVar.getClass();
        return new fca(zbaVar2, charSequence3, charSequence4, ecaVar2, pbaVar2, tbaVar);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fca)) {
            return false;
        }
        fca fcaVar = (fca) obj;
        return hhd.f(this.a, fcaVar.a) && hhd.f(this.b, fcaVar.b) && hhd.f(this.c, fcaVar.c) && hhd.f(this.o, fcaVar.o) && hhd.f(this.X, fcaVar.X) && hhd.f(this.Y, fcaVar.Y);
    }

    public final int hashCode() {
        int iF = me4.f(this.b, this.a.hashCode() * 31, 31);
        CharSequence charSequence = this.c;
        return this.Y.hashCode() + ((this.X.hashCode() + ((this.o.hashCode() + ((iF + (charSequence == null ? 0 : charSequence.hashCode())) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "OneMeSnackbarModel(left=" + this.a + ", title=" + ((Object) this.b) + ", caption=" + ((Object) this.c) + ", right=" + this.o + ", params=" + this.X + ", duration=" + this.Y + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, i);
        TextUtils.writeToParcel(this.b, parcel, i);
        TextUtils.writeToParcel(this.c, parcel, i);
        parcel.writeParcelable(this.o, i);
        this.X.writeToParcel(parcel, i);
        parcel.writeParcelable(this.Y, i);
    }

    public /* synthetic */ fca(zba zbaVar, String str, String str2, pba pbaVar) {
        this(zbaVar, str, str2, cca.a, pbaVar, rba.b);
    }
}
