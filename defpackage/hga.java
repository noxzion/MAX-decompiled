package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes.dex */
public class hga implements ia3 {
    public static final xb4 b;
    public static final hga c;
    public final TreeMap a;

    static {
        xb4 xb4Var = new xb4(13);
        b = xb4Var;
        c = new hga(new TreeMap(xb4Var));
    }

    public hga(TreeMap treeMap) {
        this.a = treeMap;
    }

    public static hga a(ia3 ia3Var) {
        if (hga.class.equals(ia3Var.getClass())) {
            return (hga) ia3Var;
        }
        TreeMap treeMap = new TreeMap(b);
        for (z80 z80Var : ia3Var.f()) {
            Set<ha3> setI = ia3Var.i(z80Var);
            ArrayMap arrayMap = new ArrayMap();
            for (ha3 ha3Var : setI) {
                arrayMap.put(ha3Var, ia3Var.k(z80Var, ha3Var));
            }
            treeMap.put(z80Var, arrayMap);
        }
        return new hga(treeMap);
    }

    @Override // defpackage.ia3
    public final void b(j9 j9Var) {
        for (Map.Entry entry : this.a.tailMap(new z80(Void.class, null, "camera2.captureRequest.option.")).entrySet()) {
            if (!((z80) entry.getKey()).a.startsWith("camera2.captureRequest.option.")) {
                return;
            }
            z80 z80Var = (z80) entry.getKey();
            fc9 fc9Var = (fc9) ((lv1) j9Var.b).b;
            ia3 ia3Var = (ia3) j9Var.c;
            fc9Var.g(z80Var, ia3Var.m(z80Var), ia3Var.h(z80Var));
        }
    }

    @Override // defpackage.ia3
    public final Object d(z80 z80Var, Object obj) {
        try {
            return h(z80Var);
        } catch (IllegalArgumentException unused) {
            return obj;
        }
    }

    @Override // defpackage.ia3
    public final Set f() {
        return Collections.unmodifiableSet(this.a.keySet());
    }

    @Override // defpackage.ia3
    public final Object h(z80 z80Var) {
        Map map = (Map) this.a.get(z80Var);
        if (map != null) {
            return map.get((ha3) Collections.min(map.keySet()));
        }
        throw new IllegalArgumentException("Option does not exist: " + z80Var);
    }

    @Override // defpackage.ia3
    public final Set i(z80 z80Var) {
        Map map = (Map) this.a.get(z80Var);
        return map == null ? Collections.emptySet() : Collections.unmodifiableSet(map.keySet());
    }

    @Override // defpackage.ia3
    public final Object k(z80 z80Var, ha3 ha3Var) {
        Map map = (Map) this.a.get(z80Var);
        if (map == null) {
            throw new IllegalArgumentException("Option does not exist: " + z80Var);
        }
        if (map.containsKey(ha3Var)) {
            return map.get(ha3Var);
        }
        throw new IllegalArgumentException("Option does not exist: " + z80Var + " with priority=" + ha3Var);
    }

    @Override // defpackage.ia3
    public final boolean l(z80 z80Var) {
        return this.a.containsKey(z80Var);
    }

    @Override // defpackage.ia3
    public final ha3 m(z80 z80Var) {
        Map map = (Map) this.a.get(z80Var);
        if (map != null) {
            return (ha3) Collections.min(map.keySet());
        }
        throw new IllegalArgumentException("Option does not exist: " + z80Var);
    }
}
