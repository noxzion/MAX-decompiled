package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class i97 extends o3 {
    public static final Parcelable.Creator<i97> CREATOR = new udf(15);
    public final long a;
    public final int b;
    public final boolean c;
    public final a3g o;

    public i97(long j, int i, boolean z, a3g a3gVar) {
        this.a = j;
        this.b = i;
        this.c = z;
        this.o = a3gVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i97)) {
            return false;
        }
        i97 i97Var = (i97) obj;
        return this.a == i97Var.a && this.b == i97Var.b && this.c == i97Var.c && x87.F(this.o, i97Var.o);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Integer.valueOf(this.b), Boolean.valueOf(this.c)});
    }

    public final String toString() {
        String str;
        StringBuilder sbL = hr1.l("LastLocationRequest[");
        long j = this.a;
        if (j != Long.MAX_VALUE) {
            sbL.append("maxAge=");
            g3g.a(j, sbL);
        }
        int i = this.b;
        if (i != 0) {
            sbL.append(", ");
            if (i == 0) {
                str = "GRANULARITY_PERMISSION_LEVEL";
            } else if (i == 1) {
                str = "GRANULARITY_COARSE";
            } else {
                if (i != 2) {
                    throw new IllegalArgumentException();
                }
                str = "GRANULARITY_FINE";
            }
            sbL.append(str);
        }
        if (this.c) {
            sbL.append(", bypass");
        }
        a3g a3gVar = this.o;
        if (a3gVar != null) {
            sbL.append(", impersonation=");
            sbL.append(a3gVar);
        }
        sbL.append(']');
        return sbL.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iN0 = ek8.n0(parcel, 20293);
        ek8.p0(parcel, 1, 8);
        parcel.writeLong(this.a);
        ek8.p0(parcel, 2, 4);
        parcel.writeInt(this.b);
        ek8.p0(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        ek8.j0(parcel, 5, this.o, i);
        ek8.o0(parcel, iN0);
    }
}
