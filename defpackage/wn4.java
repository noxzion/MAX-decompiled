package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* loaded from: classes.dex */
public final class wn4 implements Comparator, Parcelable {
    public static final Parcelable.Creator<wn4> CREATOR = new w33(12);
    public final un4[] a;
    public int b;
    public final String c;
    public final int o;

    public wn4(String str, ArrayList arrayList) {
        this(str, false, (un4[]) arrayList.toArray(new un4[0]));
    }

    public final wn4 a(String str) {
        return mze.a(this.c, str) ? this : new wn4(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        un4 un4Var = (un4) obj;
        un4 un4Var2 = (un4) obj2;
        UUID uuid = vu0.a;
        return uuid.equals(un4Var.b) ? uuid.equals(un4Var2.b) ? 0 : 1 : un4Var.b.compareTo(un4Var2.b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wn4.class != obj.getClass()) {
            return false;
        }
        wn4 wn4Var = (wn4) obj;
        return mze.a(this.c, wn4Var.c) && Arrays.equals(this.a, wn4Var.a);
    }

    public final int hashCode() {
        if (this.b == 0) {
            String str = this.c;
            this.b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.a);
        }
        return this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeTypedArray(this.a, 0);
    }

    public wn4(String str, boolean z, un4... un4VarArr) {
        this.c = str;
        un4VarArr = z ? (un4[]) un4VarArr.clone() : un4VarArr;
        this.a = un4VarArr;
        this.o = un4VarArr.length;
        Arrays.sort(un4VarArr, this);
    }

    public wn4(Parcel parcel) {
        this.c = parcel.readString();
        un4[] un4VarArr = (un4[]) parcel.createTypedArray(un4.CREATOR);
        int i = mze.a;
        this.a = un4VarArr;
        this.o = un4VarArr.length;
    }
}
