package defpackage;

import android.util.Range;
import android.util.Size;
import java.util.List;

/* loaded from: classes.dex */
public final class k80 {
    public final xa0 a;
    public final int b;
    public final Size c;
    public final zq4 d;
    public final List e;
    public final ia3 f;
    public final Range g;

    public k80(xa0 xa0Var, int i, Size size, zq4 zq4Var, List list, ia3 ia3Var, Range range) {
        if (xa0Var == null) {
            throw new NullPointerException("Null surfaceConfig");
        }
        this.a = xa0Var;
        this.b = i;
        if (size == null) {
            throw new NullPointerException("Null size");
        }
        this.c = size;
        if (zq4Var == null) {
            throw new NullPointerException("Null dynamicRange");
        }
        this.d = zq4Var;
        if (list == null) {
            throw new NullPointerException("Null captureTypes");
        }
        this.e = list;
        this.f = ia3Var;
        this.g = range;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k80)) {
            return false;
        }
        k80 k80Var = (k80) obj;
        if (this.a.equals(k80Var.a) && this.b == k80Var.b && this.c.equals(k80Var.c) && this.d.equals(k80Var.d) && this.e.equals(k80Var.e)) {
            ia3 ia3Var = k80Var.f;
            ia3 ia3Var2 = this.f;
            if (ia3Var2 != null ? ia3Var2.equals(ia3Var) : ia3Var == null) {
                Range range = k80Var.g;
                Range range2 = this.g;
                if (range2 == null) {
                    if (range == null) {
                        return true;
                    }
                } else if (range2.equals(range)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        ia3 ia3Var = this.f;
        int iHashCode2 = (iHashCode ^ (ia3Var == null ? 0 : ia3Var.hashCode())) * 1000003;
        Range range = this.g;
        return iHashCode2 ^ (range != null ? range.hashCode() : 0);
    }

    public final String toString() {
        return "AttachedSurfaceInfo{surfaceConfig=" + this.a + ", imageFormat=" + this.b + ", size=" + this.c + ", dynamicRange=" + this.d + ", captureTypes=" + this.e + ", implementationOptions=" + this.f + ", targetFrameRate=" + this.g + "}";
    }
}
