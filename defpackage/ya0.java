package defpackage;

import android.graphics.Rect;
import android.util.Size;

/* loaded from: classes.dex */
public final class ya0 {
    public final Size a;
    public final Rect b;
    public final hu1 c;
    public final int d;
    public final boolean e;

    public ya0(Size size, Rect rect, hu1 hu1Var, int i, boolean z) {
        if (size == null) {
            throw new NullPointerException("Null inputSize");
        }
        this.a = size;
        if (rect == null) {
            throw new NullPointerException("Null inputCropRect");
        }
        this.b = rect;
        this.c = hu1Var;
        this.d = i;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ya0)) {
            return false;
        }
        ya0 ya0Var = (ya0) obj;
        if (this.a.equals(ya0Var.a) && this.b.equals(ya0Var.b)) {
            hu1 hu1Var = ya0Var.c;
            hu1 hu1Var2 = this.c;
            if (hu1Var2 != null ? hu1Var2.equals(hu1Var) : hu1Var == null) {
                if (this.d == ya0Var.d && this.e == ya0Var.e) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        hu1 hu1Var = this.c;
        return (this.e ? 1231 : 1237) ^ ((((iHashCode ^ (hu1Var == null ? 0 : hu1Var.hashCode())) * 1000003) ^ this.d) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraInputInfo{inputSize=");
        sb.append(this.a);
        sb.append(", inputCropRect=");
        sb.append(this.b);
        sb.append(", cameraInternal=");
        sb.append(this.c);
        sb.append(", rotationDegrees=");
        sb.append(this.d);
        sb.append(", mirroring=");
        return hr1.j(sb, this.e, "}");
    }
}
