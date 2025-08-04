package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class bl0 extends xo6 {
    public static final Parcelable.Creator<bl0> CREATOR = new h6(12);
    public final byte[] b;

    public bl0(byte[] bArr, String str) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bl0.class != obj.getClass()) {
            return false;
        }
        bl0 bl0Var = (bl0) obj;
        return this.a.equals(bl0Var.a) && Arrays.equals(this.b, bl0Var.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + me4.d(527, 31, this.a);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeByteArray(this.b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bl0(Parcel parcel) {
        String string = parcel.readString();
        int i = mze.a;
        super(string);
        this.b = parcel.createByteArray();
    }
}
