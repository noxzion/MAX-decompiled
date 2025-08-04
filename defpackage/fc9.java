package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class fc9 extends hga implements ob9 {
    public static fc9 c() {
        return new fc9(new TreeMap(hga.b));
    }

    public static fc9 e(ia3 ia3Var) {
        TreeMap treeMap = new TreeMap(hga.b);
        for (z80 z80Var : ia3Var.f()) {
            Set<ha3> setI = ia3Var.i(z80Var);
            ArrayMap arrayMap = new ArrayMap();
            for (ha3 ha3Var : setI) {
                arrayMap.put(ha3Var, ia3Var.k(z80Var, ha3Var));
            }
            treeMap.put(z80Var, arrayMap);
        }
        return new fc9(treeMap);
    }

    public final void g(z80 z80Var, ha3 ha3Var, Object obj) {
        ha3 ha3Var2;
        TreeMap treeMap = this.a;
        Map map = (Map) treeMap.get(z80Var);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put(z80Var, arrayMap);
            arrayMap.put(ha3Var, obj);
            return;
        }
        ha3 ha3Var3 = (ha3) Collections.min(map.keySet());
        if (Objects.equals(map.get(ha3Var3), obj) || ha3Var3 != (ha3Var2 = ha3.c) || ha3Var != ha3Var2) {
            map.put(ha3Var, obj);
            return;
        }
        throw new IllegalArgumentException("Option values conflicts: " + z80Var.a + ", existing value (" + ha3Var3 + ")=" + map.get(ha3Var3) + ", conflicting (" + ha3Var + ")=" + obj);
    }

    public final void j(z80 z80Var, Object obj) {
        g(z80Var, ha3.o, obj);
    }
}
