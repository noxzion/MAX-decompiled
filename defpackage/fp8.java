package defpackage;

import java.util.EnumSet;
import java.util.Map;

/* loaded from: classes2.dex */
public final class fp8 {
    public static final EnumSet g = EnumSet.of(ep8.c, ep8.o, ep8.X, ep8.Y, ep8.Z, ep8.x0, ep8.y0, ep8.w0);
    public final long a;
    public final String b;
    public final ep8 c;
    public final int d;
    public final int e;
    public final Map f;

    public fp8(long j, String str, ep8 ep8Var, int i, int i2, Map map) {
        this.a = j;
        this.b = str;
        this.c = ep8Var;
        this.d = i;
        this.e = i2;
        this.f = map;
    }

    public static fp8 a(fp8 fp8Var, int i, int i2, int i3) {
        long j = fp8Var.a;
        String str = fp8Var.b;
        ep8 ep8Var = fp8Var.c;
        if ((i3 & 8) != 0) {
            i = fp8Var.d;
        }
        int i4 = i;
        if ((i3 & 16) != 0) {
            i2 = fp8Var.e;
        }
        Map map = fp8Var.f;
        fp8Var.getClass();
        return new fp8(j, str, ep8Var, i4, i2, map);
    }

    public final fp8 b() {
        if (this.e <= 0 || this.d < 0) {
            return null;
        }
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fp8)) {
            return false;
        }
        fp8 fp8Var = (fp8) obj;
        return this.a == fp8Var.a && hhd.f(this.b, fp8Var.b) && this.c == fp8Var.c && this.d == fp8Var.d && this.e == fp8Var.e && hhd.f(this.f, fp8Var.f);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iD = c3d.d(this.e, c3d.d(this.d, (this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31), 31);
        Map map = this.f;
        return iD + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "MessageElementData(entityId=" + this.a + ", entityName=" + this.b + ", type=" + this.c + ", from=" + this.d + ", length=" + this.e + ", attributes=" + this.f + ")";
    }
}
