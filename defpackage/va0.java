package defpackage;

import android.util.Range;
import android.util.Size;

/* loaded from: classes.dex */
public final class va0 {
    public static final Range f = new Range(0, 0);
    public final Size a;
    public final zq4 b;
    public final Range c;
    public final ia3 d;
    public final boolean e;

    public va0(Size size, zq4 zq4Var, Range range, ia3 ia3Var, boolean z) {
        this.a = size;
        this.b = zq4Var;
        this.c = range;
        this.d = ia3Var;
        this.e = z;
    }

    public final uwb a() {
        uwb uwbVar = new uwb(1);
        uwbVar.b = this.a;
        uwbVar.c = this.b;
        uwbVar.d = this.c;
        uwbVar.e = this.d;
        uwbVar.f = Boolean.valueOf(this.e);
        return uwbVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof va0)) {
            return false;
        }
        va0 va0Var = (va0) obj;
        if (this.a.equals(va0Var.a) && this.b.equals(va0Var.b) && this.c.equals(va0Var.c)) {
            ia3 ia3Var = va0Var.d;
            ia3 ia3Var2 = this.d;
            if (ia3Var2 != null ? ia3Var2.equals(ia3Var) : ia3Var == null) {
                if (this.e == va0Var.e) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        ia3 ia3Var = this.d;
        return (this.e ? 1231 : 1237) ^ ((iHashCode ^ (ia3Var == null ? 0 : ia3Var.hashCode())) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StreamSpec{resolution=");
        sb.append(this.a);
        sb.append(", dynamicRange=");
        sb.append(this.b);
        sb.append(", expectedFrameRateRange=");
        sb.append(this.c);
        sb.append(", implementationOptions=");
        sb.append(this.d);
        sb.append(", zslDisabled=");
        return hr1.j(sb, this.e, "}");
    }
}
