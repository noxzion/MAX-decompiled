package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class cl0 extends yo6 {
    public static final Parcelable.Creator<cl0> CREATOR = new h6(13);
    public final byte[] b;

    public cl0(byte[] bArr, String str) {
        super(str);
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cl0.class != obj.getClass()) {
            return false;
        }
        cl0 cl0Var = (cl0) obj;
        return this.a.equals(cl0Var.a) && Arrays.equals(this.b, cl0Var.b);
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
    public cl0(Parcel parcel) {
        String string = parcel.readString();
        int i = oze.a;
        super(string);
        this.b = parcel.createByteArray();
    }
}
