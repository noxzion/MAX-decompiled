package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.apache.http.cookie.ClientCookie;

/* loaded from: classes.dex */
public final class ib5 extends o3 {
    public static final Parcelable.Creator<ib5> CREATOR = new o1g(3);
    public final String a;
    public final int b;
    public final long c;

    public ib5(long j, String str, int i) {
        this.a = str;
        this.b = i;
        this.c = j;
    }

    public final long b() {
        long j = this.c;
        return j == -1 ? this.b : j;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ib5) {
            ib5 ib5Var = (ib5) obj;
            String str = this.a;
            if (((str != null && str.equals(ib5Var.a)) || (str == null && ib5Var.a == null)) && b() == ib5Var.b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Long.valueOf(b())});
    }

    public final String toString() {
        mn mnVar = new mn(this);
        mnVar.r(this.a, "name");
        mnVar.r(Long.valueOf(b()), ClientCookie.VERSION_ATTR);
        return mnVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iN0 = ek8.n0(parcel, 20293);
        ek8.k0(parcel, 1, this.a);
        ek8.p0(parcel, 2, 4);
        parcel.writeInt(this.b);
        long jB = b();
        ek8.p0(parcel, 3, 8);
        parcel.writeLong(jB);
        ek8.o0(parcel, iN0);
    }

    public ib5(String str, long j) {
        this.a = str;
        this.c = j;
        this.b = -1;
    }
}
