package defpackage;

import android.os.Parcel;
import java.util.List;

/* loaded from: classes2.dex */
public final class fge extends mge {
    public static final ege CREATOR = new ege();
    public final int b;
    public final int c;
    public final List o;

    public fge(List list, int i, int i2) {
        this.b = i;
        this.c = i2;
        this.o = list;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fge)) {
            return false;
        }
        fge fgeVar = (fge) obj;
        return this.b == fgeVar.b && this.c == fgeVar.c && hhd.f(this.o, fgeVar.o);
    }

    public final int hashCode() {
        return this.o.hashCode() + c3d.d(this.c, Integer.hashCode(this.b) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PluralsParams(resId=");
        sb.append(this.b);
        sb.append(", quantity=");
        sb.append(this.c);
        sb.append(", args=");
        return hr1.i(sb, this.o, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeList(this.o);
    }
}
