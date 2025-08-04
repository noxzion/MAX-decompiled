package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.a24;
import defpackage.ek8;
import defpackage.o3;
import defpackage.udf;

/* loaded from: classes.dex */
public final class Scope extends o3 implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new udf(14);
    public final int a;
    public final String b;

    public Scope(int i, String str) {
        a24.l(str, "scopeUri must not be null or empty");
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.b.equals(((Scope) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iN0 = ek8.n0(parcel, 20293);
        ek8.p0(parcel, 1, 4);
        parcel.writeInt(this.a);
        ek8.k0(parcel, 2, this.b);
        ek8.o0(parcel, iN0);
    }
}
