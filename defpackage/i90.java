package defpackage;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class i90 {
    public final String a;
    public final Integer b;
    public final cx4 c;
    public final long d;
    public final long e;
    public final Map f;

    public i90(String str, Integer num, cx4 cx4Var, long j, long j2, Map map) {
        this.a = str;
        this.b = num;
        this.c = cx4Var;
        this.d = j;
        this.e = j2;
        this.f = map;
    }

    public final String a(String str) {
        String str2 = (String) this.f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final yd3 c() {
        yd3 yd3Var = new yd3();
        String str = this.a;
        if (str == null) {
            throw new NullPointerException("Null transportName");
        }
        yd3Var.a = str;
        yd3Var.b = this.b;
        cx4 cx4Var = this.c;
        if (cx4Var == null) {
            throw new NullPointerException("Null encodedPayload");
        }
        yd3Var.c = cx4Var;
        yd3Var.d = Long.valueOf(this.d);
        yd3Var.e = Long.valueOf(this.e);
        yd3Var.f = new HashMap(this.f);
        return yd3Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i90)) {
            return false;
        }
        i90 i90Var = (i90) obj;
        if (this.a.equals(i90Var.a)) {
            Integer num = i90Var.b;
            Integer num2 = this.b;
            if (num2 != null ? num2.equals(num) : num == null) {
                if (this.c.equals(i90Var.c) && this.d == i90Var.d && this.e == i90Var.e && this.f.equals(i90Var.f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        return this.f.hashCode() ^ ((i ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + "}";
    }
}
