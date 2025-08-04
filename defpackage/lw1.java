package defpackage;

import android.util.Size;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class lw1 {
    public final LinkedHashMap a = new LinkedHashMap();
    public final TreeMap b = new TreeMap(new d63(false));
    public final nb0 c;
    public final nb0 d;

    public lw1(w4g w4gVar) {
        ma0 ma0Var = ma0.d;
        Iterator it = new ArrayList(ma0.l).iterator();
        while (true) {
            nb0 nb0Var = null;
            if (!it.hasNext()) {
                break;
            }
            ma0 ma0Var2 = (ma0) it.next();
            e07.p("Currently only support ConstantQuality", ma0Var2 instanceof ma0);
            zx4 zx4VarT = w4gVar.t(ma0Var2.a);
            if (zx4VarT != null) {
                zx4VarT.toString();
                if (!zx4VarT.d().isEmpty()) {
                    int iA = zx4VarT.a();
                    int iB = zx4VarT.b();
                    List listC = zx4VarT.c();
                    List listD = zx4VarT.d();
                    e07.j("Should contain at least one VideoProfile.", !listD.isEmpty());
                    nb0Var = new nb0(iA, iB, Collections.unmodifiableList(new ArrayList(listC)), Collections.unmodifiableList(new ArrayList(listD)), listC.isEmpty() ? null : (e90) listC.get(0), (g90) listD.get(0));
                }
                if (nb0Var == null) {
                    Objects.toString(ma0Var2);
                } else {
                    g90 g90Var = nb0Var.f;
                    this.b.put(new Size(g90Var.e, g90Var.f), ma0Var2);
                    this.a.put(ma0Var2, nb0Var);
                }
            }
        }
        if (this.a.isEmpty()) {
            this.d = null;
            this.c = null;
        } else {
            ArrayDeque arrayDeque = new ArrayDeque(this.a.values());
            this.c = (nb0) arrayDeque.peekFirst();
            this.d = (nb0) arrayDeque.peekLast();
        }
    }

    public final nb0 a(Size size) {
        Object value;
        TreeMap treeMap = this.b;
        Size size2 = hjd.a;
        Map.Entry entryCeilingEntry = treeMap.ceilingEntry(size);
        nb0 nb0VarB = null;
        if (entryCeilingEntry != null) {
            value = entryCeilingEntry.getValue();
        } else {
            Map.Entry entryFloorEntry = treeMap.floorEntry(size);
            value = entryFloorEntry != null ? entryFloorEntry.getValue() : null;
        }
        ma0 ma0Var = (ma0) value;
        if (ma0Var == null) {
            ma0Var = ma0.j;
        }
        Objects.toString(ma0Var);
        Objects.toString(size);
        if (ma0Var == ma0.j || (nb0VarB = b(ma0Var)) != null) {
            return nb0VarB;
        }
        throw new AssertionError("Camera advertised available quality but did not produce EncoderProfiles for advertised quality.");
    }

    public final nb0 b(ma0 ma0Var) {
        e07.j("Unknown quality: " + ma0Var, ma0.k.contains(ma0Var));
        return ma0Var == ma0.i ? this.c : ma0Var == ma0.h ? this.d : (nb0) this.a.get(ma0Var);
    }
}
