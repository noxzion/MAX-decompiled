package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class a3g extends o3 {
    public static final Parcelable.Creator<a3g> CREATOR = new o1g(9);
    public final k3g X;
    public final a3g Y;
    public final int a;
    public final String b;
    public final String c;
    public final String o;

    static {
        Process.myUid();
        Process.myPid();
    }

    public a3g(int i, String str, String str2, String str3, ArrayList arrayList, a3g a3gVar) {
        if (a3gVar != null && a3gVar.Y != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.a = i;
        this.b = str;
        this.c = str2;
        this.o = str3 == null ? a3gVar != null ? a3gVar.o : null : str3;
        AbstractCollection abstractCollection = arrayList;
        if (arrayList == null) {
            AbstractCollection abstractCollection2 = a3gVar != null ? a3gVar.X : null;
            abstractCollection = abstractCollection2;
            if (abstractCollection2 == null) {
                i3g i3gVar = k3g.b;
                abstractCollection = l3g.X;
            }
        }
        i3g i3gVar2 = k3g.b;
        Object[] array = abstractCollection.toArray();
        int length = array.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (array[i2] == null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 9);
                sb.append("at index ");
                sb.append(i2);
                throw new NullPointerException(sb.toString());
            }
        }
        this.X = length == 0 ? l3g.X : new l3g(length, array);
        this.Y = a3gVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a3g) {
            a3g a3gVar = (a3g) obj;
            if (this.a == a3gVar.a && hhd.f(this.b, a3gVar.b) && hhd.f(this.c, a3gVar.c) && hhd.f(this.o, a3gVar.o) && hhd.f(this.Y, a3gVar.Y) && hhd.f(this.X, a3gVar.X)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c, this.o, this.Y});
    }

    public final String toString() {
        String str = this.b;
        int length = str.length() + 18;
        String str2 = this.c;
        StringBuilder sb = new StringBuilder(length + (str2 != null ? str2.length() : 0));
        sb.append(this.a);
        sb.append("/");
        sb.append(str);
        if (str2 != null) {
            sb.append("[");
            if (p0e.Q(str2, str, false)) {
                sb.append((CharSequence) str2, str.length(), str2.length());
            } else {
                sb.append(str2);
            }
            sb.append("]");
        }
        String str3 = this.o;
        if (str3 != null) {
            sb.append("/");
            sb.append(Integer.toHexString(str3.hashCode()));
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iN0 = ek8.n0(parcel, 20293);
        ek8.p0(parcel, 1, 4);
        parcel.writeInt(this.a);
        ek8.k0(parcel, 3, this.b);
        ek8.k0(parcel, 4, this.c);
        ek8.k0(parcel, 6, this.o);
        ek8.j0(parcel, 7, this.Y, i);
        ek8.m0(parcel, this.X, 8);
        ek8.o0(parcel, iN0);
    }
}
