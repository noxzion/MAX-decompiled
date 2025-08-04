package defpackage;

import java.util.Map;

/* loaded from: classes2.dex */
public final class ra3 {
    public final String a;
    public final zzc b;
    public final Map c;
    public final gze d;
    public final u72 e;

    public /* synthetic */ ra3(gze gzeVar) {
        this(null, null, null, gzeVar, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ra3)) {
            return false;
        }
        ra3 ra3Var = (ra3) obj;
        return hhd.f(this.a, ra3Var.a) && hhd.f(this.b, ra3Var.b) && hhd.f(this.c, ra3Var.c) && hhd.f(this.d, ra3Var.d) && hhd.f(this.e, ra3Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        zzc zzcVar = this.b;
        int iHashCode2 = (iHashCode + (zzcVar == null ? 0 : zzcVar.hashCode())) * 31;
        Map map = this.c;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        gze gzeVar = this.d;
        int iHashCode4 = (iHashCode3 + (gzeVar == null ? 0 : gzeVar.hashCode())) * 31;
        u72 u72Var = this.e;
        return iHashCode4 + (u72Var != null ? u72Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb;
        Map map = this.c;
        if (map == null || map.isEmpty()) {
            sb = null;
        } else {
            sb = new StringBuilder();
            sb.append('[');
            for (Map.Entry entry : map.entrySet()) {
                long jLongValue = ((Number) entry.getKey()).longValue();
                tn2 tn2Var = (tn2) entry.getValue();
                sb.append('#');
                sb.append(jLongValue);
                sb.append(':');
                sb.append(tn2Var);
            }
            sb.append(']');
        }
        return "Configuration: user=" + this.d + ", hash=" + this.a + ", chatsCount=" + (map != null ? Integer.valueOf(map.size()) : null) + ", chats=" + ((Object) sb) + ", server=" + this.b;
    }

    public ra3(String str, zzc zzcVar, Map map, gze gzeVar, u72 u72Var) {
        this.a = str;
        this.b = zzcVar;
        this.c = map;
        this.d = gzeVar;
        this.e = u72Var;
    }
}
