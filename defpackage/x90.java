package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class x90 extends vn7 {
    public final long a;
    public final long b;
    public final d03 c;
    public final Integer d;
    public final String e;
    public final List f;
    public final ljb g;

    public x90(long j, long j2, y80 y80Var, Integer num, String str, ArrayList arrayList) {
        ljb ljbVar = ljb.a;
        this.a = j;
        this.b = j2;
        this.c = y80Var;
        this.d = num;
        this.e = str;
        this.f = arrayList;
        this.g = ljbVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vn7)) {
            return false;
        }
        vn7 vn7Var = (vn7) obj;
        if (this.a == ((x90) vn7Var).a) {
            x90 x90Var = (x90) vn7Var;
            if (this.b == x90Var.b) {
                d03 d03Var = x90Var.c;
                d03 d03Var2 = this.c;
                if (d03Var2 != null ? d03Var2.equals(d03Var) : d03Var == null) {
                    Integer num = x90Var.d;
                    Integer num2 = this.d;
                    if (num2 != null ? num2.equals(num) : num == null) {
                        String str = x90Var.e;
                        String str2 = this.e;
                        if (str2 != null ? str2.equals(str) : str == null) {
                            List list = x90Var.f;
                            List list2 = this.f;
                            if (list2 != null ? list2.equals(list) : list == null) {
                                ljb ljbVar = x90Var.g;
                                ljb ljbVar2 = this.g;
                                if (ljbVar2 == null) {
                                    if (ljbVar == null) {
                                        return true;
                                    }
                                } else if (ljbVar2.equals(ljbVar)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003;
        d03 d03Var = this.c;
        int iHashCode = (i ^ (d03Var == null ? 0 : d03Var.hashCode())) * 1000003;
        Integer num = this.d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        ljb ljbVar = this.g;
        return iHashCode4 ^ (ljbVar != null ? ljbVar.hashCode() : 0);
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.a + ", requestUptimeMs=" + this.b + ", clientInfo=" + this.c + ", logSource=" + this.d + ", logSourceName=" + this.e + ", logEvents=" + this.f + ", qosTier=" + this.g + "}";
    }
}
