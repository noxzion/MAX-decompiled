package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* loaded from: classes.dex */
public final class ea0 {
    public final Object a;
    public final i25 b;
    public final int c;
    public final Size d;
    public final Rect e;
    public final int f;
    public final Matrix g;
    public final ws1 h;

    public ea0(Object obj, i25 i25Var, int i, Size size, Rect rect, int i2, Matrix matrix, ws1 ws1Var) {
        if (obj == null) {
            throw new NullPointerException("Null data");
        }
        this.a = obj;
        this.b = i25Var;
        this.c = i;
        this.d = size;
        if (rect == null) {
            throw new NullPointerException("Null cropRect");
        }
        this.e = rect;
        this.f = i2;
        if (matrix == null) {
            throw new NullPointerException("Null sensorToBufferTransform");
        }
        this.g = matrix;
        if (ws1Var == null) {
            throw new NullPointerException("Null cameraCaptureResult");
        }
        this.h = ws1Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ea0)) {
            return false;
        }
        ea0 ea0Var = (ea0) obj;
        if (this.a.equals(ea0Var.a)) {
            i25 i25Var = ea0Var.b;
            i25 i25Var2 = this.b;
            if (i25Var2 != null ? i25Var2.equals(i25Var) : i25Var == null) {
                if (this.c == ea0Var.c && this.d.equals(ea0Var.d) && this.e.equals(ea0Var.e) && this.f == ea0Var.f && this.g.equals(ea0Var.g) && this.h.equals(ea0Var.h)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        i25 i25Var = this.b;
        return this.h.hashCode() ^ ((((((((((((iHashCode ^ (i25Var == null ? 0 : i25Var.hashCode())) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f) * 1000003) ^ this.g.hashCode()) * 1000003);
    }

    public final String toString() {
        return "Packet{data=" + this.a + ", exif=" + this.b + ", format=" + this.c + ", size=" + this.d + ", cropRect=" + this.e + ", rotationDegrees=" + this.f + ", sensorToBufferTransform=" + this.g + ", cameraCaptureResult=" + this.h + "}";
    }
}
