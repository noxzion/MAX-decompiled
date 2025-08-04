package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes2.dex */
public final class sn4 implements Parcelable {
    public static final Parcelable.Creator<sn4> CREATOR = new w33(11);
    public final int a;
    public final float[] b;

    public sn4(int i, float[] fArr) {
        this.a = i;
        this.b = fArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || sn4.class != obj.getClass()) {
            return false;
        }
        sn4 sn4Var = (sn4) obj;
        if (this.a != sn4Var.a) {
            return false;
        }
        return Arrays.equals(this.b, sn4Var.b);
    }

    public final int hashCode() {
        int i = this.a;
        return Arrays.hashCode(this.b) + ((i != 0 ? hr1.t(i) : 0) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str;
        parcel.writeFloatArray(this.b);
        int i2 = this.a;
        if (i2 == 1) {
            str = "LINE";
        } else {
            if (i2 != 2) {
                throw null;
            }
            str = "CUBIC_BEZIER";
        }
        parcel.writeString(str);
    }

    public sn4(Parcel parcel) {
        int i;
        this.b = parcel.createFloatArray();
        String string = parcel.readString();
        if (string == null) {
            throw new NullPointerException("Name is null");
        }
        if (string.equals("LINE")) {
            i = 1;
        } else {
            if (!string.equals("CUBIC_BEZIER")) {
                throw new IllegalArgumentException("No enum constant ru.ok.tamtam.photoeditor.state.DrawingPrimitive.Type.".concat(string));
            }
            i = 2;
        }
        this.a = i;
    }
}
