package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Calendar;

/* loaded from: classes2.dex */
public final class k04 implements Parcelable {
    public static final Parcelable.Creator<k04> CREATOR = new w33(6);
    public final v04 a;
    public final zie b;
    public final zie c;

    public k04(v04 v04Var, zie zieVar, zie zieVar2) {
        this.a = v04Var;
        this.b = zieVar;
        this.c = zieVar2;
    }

    public static k04 a(k04 k04Var, v04 v04Var, zie zieVar, zie zieVar2, int i) {
        if ((i & 1) != 0) {
            v04Var = k04Var.a;
        }
        if ((i & 2) != 0) {
            zieVar = k04Var.b;
        }
        if ((i & 4) != 0) {
            zieVar2 = k04Var.c;
        }
        return new k04(v04Var, zieVar, zieVar2);
    }

    public final long b() {
        Calendar calendar = Calendar.getInstance();
        v04 v04Var = this.a;
        calendar.set(1, v04Var.o);
        calendar.set(2, v04Var.c);
        calendar.set(5, v04Var.b);
        calendar.set(11, this.b.a);
        calendar.set(12, this.c.a);
        calendar.set(13, 0);
        calendar.set(14, 0);
        udd.q("DateTime", calendar.getTime().toString());
        return calendar.getTimeInMillis();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k04)) {
            return false;
        }
        k04 k04Var = (k04) obj;
        return hhd.f(this.a, k04Var.a) && hhd.f(this.b, k04Var.b) && hhd.f(this.c, k04Var.c);
    }

    public final int hashCode() {
        return Integer.hashCode(this.c.a) + c3d.d(this.b.a, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "DateTime(day=" + this.a + ", hour=" + this.b + ", minutes=" + this.c + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        this.a.writeToParcel(parcel, i);
        this.b.writeToParcel(parcel, i);
        this.c.writeToParcel(parcel, i);
    }
}
