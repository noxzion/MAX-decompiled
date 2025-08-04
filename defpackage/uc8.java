package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class uc8 implements Parcelable {
    public static final Parcelable.Creator<uc8> CREATOR = new vf7(14);
    public final Object b;
    public mn6 c;
    public final Object a = new Object();
    public i1f o = null;

    public uc8(Object obj, mn6 mn6Var) {
        this.b = obj;
        this.c = mn6Var;
    }

    public final mn6 a() {
        mn6 mn6Var;
        synchronized (this.a) {
            mn6Var = this.c;
        }
        return mn6Var;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uc8)) {
            return false;
        }
        uc8 uc8Var = (uc8) obj;
        Object obj2 = this.b;
        if (obj2 == null) {
            return uc8Var.b == null;
        }
        Object obj3 = uc8Var.b;
        if (obj3 == null) {
            return false;
        }
        return obj2.equals(obj3);
    }

    public final int hashCode() {
        Object obj = this.b;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable((Parcelable) this.b, i);
    }
}
