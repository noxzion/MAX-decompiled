package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class u59 extends yo6 {
    public static final Parcelable.Creator<u59> CREATOR = new vf7(23);
    public final int[] X;
    public final int[] Y;
    public final int b;
    public final int c;
    public final int o;

    public u59(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        super("MLLT");
        this.b = i;
        this.c = i2;
        this.o = i3;
        this.X = iArr;
        this.Y = iArr2;
    }

    @Override // defpackage.yo6, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || u59.class != obj.getClass()) {
            return false;
        }
        u59 u59Var = (u59) obj;
        return this.b == u59Var.b && this.c == u59Var.c && this.o == u59Var.o && Arrays.equals(this.X, u59Var.X) && Arrays.equals(this.Y, u59Var.Y);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.Y) + ((Arrays.hashCode(this.X) + ((((((527 + this.b) * 31) + this.c) * 31) + this.o) * 31)) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.o);
        parcel.writeIntArray(this.X);
        parcel.writeIntArray(this.Y);
    }

    public u59(Parcel parcel) {
        super("MLLT");
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.o = parcel.readInt();
        int[] iArrCreateIntArray = parcel.createIntArray();
        int i = oze.a;
        this.X = iArrCreateIntArray;
        this.Y = parcel.createIntArray();
    }
}
