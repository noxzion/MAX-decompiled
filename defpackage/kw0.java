package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes.dex */
public final class kw0 implements Parcelable {
    public static final Parcelable.Creator<kw0> CREATOR = new h6(14);
    public final int X;
    public final int Y;
    public final int Z;
    public final e69 a;
    public final e69 b;
    public final t04 c;
    public final e69 o;

    public kw0(e69 e69Var, e69 e69Var2, t04 t04Var, e69 e69Var3, int i) {
        Objects.requireNonNull(e69Var, "start cannot be null");
        Objects.requireNonNull(e69Var2, "end cannot be null");
        Objects.requireNonNull(t04Var, "validator cannot be null");
        this.a = e69Var;
        this.b = e69Var2;
        this.o = e69Var3;
        this.X = i;
        this.c = t04Var;
        if (e69Var3 != null && e69Var.a.compareTo(e69Var3.a) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (e69Var3 != null && e69Var3.a.compareTo(e69Var2.a) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i < 0 || i > jze.d(null).getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.Z = e69Var.d(e69Var2) + 1;
        this.Y = (e69Var2.c - e69Var.c) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kw0)) {
            return false;
        }
        kw0 kw0Var = (kw0) obj;
        return this.a.equals(kw0Var.a) && this.b.equals(kw0Var.b) && Objects.equals(this.o, kw0Var.o) && this.X == kw0Var.X && this.c.equals(kw0Var.c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.o, Integer.valueOf(this.X), this.c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.a, 0);
        parcel.writeParcelable(this.b, 0);
        parcel.writeParcelable(this.o, 0);
        parcel.writeParcelable(this.c, 0);
        parcel.writeInt(this.X);
    }
}
