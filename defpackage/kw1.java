package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public class kw1 extends o3 {
    public static final Parcelable.Creator<kw1> CREATOR = new udf(27);
    public final int a;
    public final lhd b;
    public final Float c;

    public kw1(int i, lhd lhdVar, Float f) {
        boolean z = f != null && f.floatValue() > 0.0f;
        if (i == 3) {
            z = lhdVar != null && z;
            i = 3;
        }
        a24.h("Invalid Cap: type=" + i + " bitmapDescriptor=" + lhdVar + " bitmapRefWidth=" + f, z);
        this.a = i;
        this.b = lhdVar;
        this.c = f;
    }

    public final kw1 b() {
        int i = this.a;
        if (i == 0) {
            return new ut0();
        }
        lhd lhdVar = null;
        byte b = 0;
        byte b2 = 0;
        byte b3 = 0;
        boolean z = true;
        if (i == 1) {
            return new ut0(z ? 1 : 0, b2 == true ? 1 : 0, b == true ? 1 : 0, 2);
        }
        int i2 = 2;
        if (i == 2) {
            return new ut0(i2, lhdVar, b3 == true ? 1 : 0, 1);
        }
        if (i != 3) {
            return this;
        }
        lhd lhdVar2 = this.b;
        a24.q("bitmapDescriptor must not be null", lhdVar2 != null);
        Float f = this.c;
        a24.q("bitmapRefWidth must not be null", f != null);
        return new gx3(lhdVar2, f.floatValue());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kw1)) {
            return false;
        }
        kw1 kw1Var = (kw1) obj;
        return this.a == kw1Var.a && x87.F(this.b, kw1Var.b) && x87.F(this.c, kw1Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.a), this.b, this.c});
    }

    public String toString() {
        return wn6.j(new StringBuilder("[Cap: type="), this.a, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iN0 = ek8.n0(parcel, 20293);
        ek8.p0(parcel, 2, 4);
        parcel.writeInt(this.a);
        lhd lhdVar = this.b;
        ek8.i0(parcel, 3, lhdVar == null ? null : ((un6) lhdVar.b).asBinder());
        ek8.h0(parcel, 4, this.c);
        ek8.o0(parcel, iN0);
    }
}
