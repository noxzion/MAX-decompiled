package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class lac {
    public dv0 a;
    public final sm6 b;
    public final String c;
    public final ye6 d;
    public final d8 e;
    public final Map f;

    public lac(sm6 sm6Var, String str, ye6 ye6Var, d8 d8Var, Map map) {
        this.b = sm6Var;
        this.c = str;
        this.d = ye6Var;
        this.e = d8Var;
        this.f = map;
    }

    public final s86 a() {
        s86 s86Var = new s86();
        s86Var.X = new LinkedHashMap();
        s86Var.a = this.b;
        s86Var.b = this.c;
        s86Var.o = this.e;
        Map map = this.f;
        s86Var.X = map.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(map);
        s86Var.c = this.d.c();
        return s86Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.c);
        sb.append(", url=");
        sb.append(this.b);
        ye6 ye6Var = this.d;
        if (ye6Var.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Object obj : ye6Var) {
                int i2 = i + 1;
                if (i < 0) {
                    p23.G();
                    throw null;
                }
                wia wiaVar = (wia) obj;
                String str = (String) wiaVar.a;
                String str2 = (String) wiaVar.b;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i = i2;
            }
            sb.append(']');
        }
        Map map = this.f;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append('}');
        return sb.toString();
    }
}
