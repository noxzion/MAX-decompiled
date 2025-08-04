package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class a39 implements Parcelable {
    public static final Parcelable.Creator<a39> CREATOR = new vf7(21);
    public final x29[] a;
    public final long b;

    public a39(x29... x29VarArr) {
        this(-9223372036854775807L, x29VarArr);
    }

    public final a39 a(x29... x29VarArr) {
        if (x29VarArr.length == 0) {
            return this;
        }
        int i = oze.a;
        x29[] x29VarArr2 = this.a;
        Object[] objArrCopyOf = Arrays.copyOf(x29VarArr2, x29VarArr2.length + x29VarArr.length);
        System.arraycopy(x29VarArr, 0, objArrCopyOf, x29VarArr2.length, x29VarArr.length);
        return new a39(this.b, (x29[]) objArrCopyOf);
    }

    public final a39 b(a39 a39Var) {
        return a39Var == null ? this : a(a39Var.a);
    }

    public final x29 c(int i) {
        return this.a[i];
    }

    public final int d() {
        return this.a.length;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a39.class != obj.getClass()) {
            return false;
        }
        a39 a39Var = (a39) obj;
        return Arrays.equals(this.a, a39Var.a) && this.b == a39Var.b;
    }

    public final int hashCode() {
        return js.w(this.b) + (Arrays.hashCode(this.a) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.a));
        long j = this.b;
        if (j == -9223372036854775807L) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j;
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        x29[] x29VarArr = this.a;
        parcel.writeInt(x29VarArr.length);
        for (x29 x29Var : x29VarArr) {
            parcel.writeParcelable(x29Var, 0);
        }
        parcel.writeLong(this.b);
    }

    public a39(long j, x29... x29VarArr) {
        this.b = j;
        this.a = x29VarArr;
    }

    public a39(List list) {
        this((x29[]) list.toArray(new x29[0]));
    }

    public a39(Parcel parcel) {
        this.a = new x29[parcel.readInt()];
        int i = 0;
        while (true) {
            x29[] x29VarArr = this.a;
            if (i < x29VarArr.length) {
                x29VarArr[i] = (x29) parcel.readParcelable(x29.class.getClassLoader());
                i++;
            } else {
                this.b = parcel.readLong();
                return;
            }
        }
    }
}
