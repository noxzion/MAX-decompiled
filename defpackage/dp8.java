package defpackage;

import java.io.Serializable;
import java.util.Map;

/* loaded from: classes2.dex */
public final class dp8 implements Serializable {
    public final short X;
    public final Map Y;
    public final long a;
    public final String b;
    public final hp8 c;
    public final short o;

    public dp8(long j, String str, hp8 hp8Var, short s, short s2, Map map) {
        this.a = j;
        this.b = str;
        this.c = hp8Var;
        this.o = s;
        this.X = s2;
        this.Y = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dp8)) {
            return false;
        }
        dp8 dp8Var = (dp8) obj;
        return this.a == dp8Var.a && hhd.f(this.b, dp8Var.b) && this.c == dp8Var.c && this.o == dp8Var.o && this.X == dp8Var.X && hhd.f(this.Y, dp8Var.Y);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (Short.hashCode(this.X) + ((Short.hashCode(this.o) + ((this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31)) * 31;
        Map map = this.Y;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "MessageElement(entityId=" + this.a + ", entityName=" + this.b + ", type=" + this.c + ", from=" + ((int) this.o) + ", length=" + ((int) this.X) + ", attributes=" + this.Y + ")";
    }
}
