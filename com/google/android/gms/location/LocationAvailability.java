package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import defpackage.ek8;
import defpackage.h1g;
import defpackage.o3;
import defpackage.udf;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class LocationAvailability extends o3 implements ReflectedParcelable {
    public static final Parcelable.Creator<LocationAvailability> CREATOR = new udf(16);
    public final h1g[] X;
    public final int a;
    public final int b;
    public final long c;
    public final int o;

    public LocationAvailability(int i, int i2, int i3, long j, h1g[] h1gVarArr) {
        this.o = i < 1000 ? 0 : 1000;
        this.a = i2;
        this.b = i3;
        this.c = j;
        this.X = h1gVarArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof LocationAvailability) {
            LocationAvailability locationAvailability = (LocationAvailability) obj;
            if (this.a == locationAvailability.a && this.b == locationAvailability.b && this.c == locationAvailability.c && this.o == locationAvailability.o && Arrays.equals(this.X, locationAvailability.X)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.o)});
    }

    public final String toString() {
        boolean z = this.o < 1000;
        StringBuilder sb = new StringBuilder(String.valueOf(z).length() + 22);
        sb.append("LocationAvailability[");
        sb.append(z);
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iN0 = ek8.n0(parcel, 20293);
        ek8.p0(parcel, 1, 4);
        parcel.writeInt(this.a);
        ek8.p0(parcel, 2, 4);
        parcel.writeInt(this.b);
        ek8.p0(parcel, 3, 8);
        parcel.writeLong(this.c);
        ek8.p0(parcel, 4, 4);
        int i2 = this.o;
        parcel.writeInt(i2);
        ek8.l0(parcel, 5, this.X, i);
        int i3 = i2 >= 1000 ? 0 : 1;
        ek8.p0(parcel, 6, 4);
        parcel.writeInt(i3);
        ek8.o0(parcel, iN0);
    }
}
