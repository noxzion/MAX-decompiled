package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class o97 implements Parcelable {
    public static final Parcelable.Creator<o97> CREATOR = new ze6(12);
    public final List X;
    public final int a;
    public final int b;
    public final int c;
    public final float o;

    public o97(int i, int i2, float f, ArrayList arrayList) {
        this.a = i;
        this.b = 1;
        this.c = i2;
        this.o = f;
        this.X = arrayList;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || o97.class != obj.getClass()) {
            return false;
        }
        o97 o97Var = (o97) obj;
        if (this.a != o97Var.a || this.c != o97Var.c || Float.compare(o97Var.o, this.o) != 0 || this.b != o97Var.b) {
            return false;
        }
        List list = o97Var.X;
        List list2 = this.X;
        return list2 != null ? list2.equals(list) : list == null;
    }

    public final int hashCode() {
        int i = this.a * 31;
        int i2 = this.b;
        int iT = (((i + (i2 != 0 ? hr1.t(i2) : 0)) * 31) + this.c) * 31;
        float f = this.o;
        int iFloatToIntBits = (iT + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        List list = this.X;
        return iFloatToIntBits + (list != null ? list.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        if (this.b != 1) {
            throw null;
        }
        parcel.writeString("DRAWING");
        parcel.writeInt(this.a);
        parcel.writeInt(this.c);
        parcel.writeFloat(this.o);
        parcel.writeTypedList(this.X);
    }

    public o97(Parcel parcel) {
        String string = parcel.readString();
        if (string == null) {
            throw new NullPointerException("Name is null");
        }
        if (string.equals("DRAWING")) {
            this.b = 1;
            this.a = parcel.readInt();
            this.c = parcel.readInt();
            this.o = parcel.readFloat();
            this.X = parcel.createTypedArrayList(sn4.CREATOR);
            return;
        }
        throw new IllegalArgumentException("No enum constant ru.ok.tamtam.photoeditor.state.LayerState.Type.".concat(string));
    }
}
