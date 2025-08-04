package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* loaded from: classes.dex */
public final class xn4 implements Comparator, Parcelable {
    public static final Parcelable.Creator<xn4> CREATOR = new w33(13);
    public final vn4[] a;
    public int b;
    public final String c;
    public final int o;

    public xn4(String str, ArrayList arrayList) {
        this(str, false, (vn4[]) arrayList.toArray(new vn4[0]));
    }

    public final xn4 a(String str) {
        return oze.a(this.c, str) ? this : new xn4(str, false, this.a);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        vn4 vn4Var = (vn4) obj;
        vn4 vn4Var2 = (vn4) obj2;
        UUID uuid = yu0.a;
        return uuid.equals(vn4Var.b) ? uuid.equals(vn4Var2.b) ? 0 : 1 : vn4Var.b.compareTo(vn4Var2.b);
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
        if (obj == null || xn4.class != obj.getClass()) {
            return false;
        }
        xn4 xn4Var = (xn4) obj;
        return oze.a(this.c, xn4Var.c) && Arrays.equals(this.a, xn4Var.a);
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

    public xn4(String str, boolean z, vn4... vn4VarArr) {
        this.c = str;
        vn4VarArr = z ? (vn4[]) vn4VarArr.clone() : vn4VarArr;
        this.a = vn4VarArr;
        this.o = vn4VarArr.length;
        Arrays.sort(vn4VarArr, this);
    }

    public xn4(Parcel parcel) {
        this.c = parcel.readString();
        vn4[] vn4VarArr = (vn4[]) parcel.createTypedArray(vn4.CREATOR);
        int i = oze.a;
        this.a = vn4VarArr;
        this.o = vn4VarArr.length;
    }
}
