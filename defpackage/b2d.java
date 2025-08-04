package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.util.Range;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class b2d extends x1d {
    public final ga3 j = new ga3(6);
    public boolean k = true;
    public boolean l = false;
    public final ArrayList m = new ArrayList();

    public final void a(c2d c2dVar) {
        Map map;
        Object objH;
        pw1 pw1Var = c2dVar.g;
        int i = pw1Var.c;
        w30 w30Var = this.b;
        if (i != -1) {
            this.l = true;
            int i2 = w30Var.c;
            Integer numValueOf = Integer.valueOf(i);
            List list = c2d.j;
            if (list.indexOf(numValueOf) < list.indexOf(Integer.valueOf(i2))) {
                i = i2;
            }
            w30Var.c = i;
        }
        z80 z80Var = pw1.k;
        Range range = va0.f;
        ia3 ia3Var = pw1Var.b;
        Range range2 = (Range) ia3Var.d(z80Var, range);
        Objects.requireNonNull(range2);
        if (!range2.equals(range)) {
            fc9 fc9Var = (fc9) w30Var.f;
            fc9Var.getClass();
            try {
                objH = fc9Var.h(z80Var);
            } catch (IllegalArgumentException unused) {
                objH = range;
            }
            if (((Range) objH).equals(range)) {
                ((fc9) w30Var.f).j(pw1.k, range2);
            } else {
                fc9 fc9Var2 = (fc9) w30Var.f;
                z80 z80Var2 = pw1.k;
                Object objH2 = va0.f;
                fc9Var2.getClass();
                try {
                    objH2 = fc9Var2.h(z80Var2);
                } catch (IllegalArgumentException unused2) {
                }
                if (!((Range) objH2).equals(range2)) {
                    this.k = false;
                }
            }
        }
        int iB = pw1Var.b();
        if (iB != 0) {
            w30Var.getClass();
            if (iB != 0) {
                ((fc9) w30Var.f).j(pye.t0, Integer.valueOf(iB));
            }
        }
        int iC = pw1Var.c();
        if (iC != 0) {
            w30Var.getClass();
            if (iC != 0) {
                ((fc9) w30Var.f).j(pye.u0, Integer.valueOf(iC));
            }
        }
        pw1 pw1Var2 = c2dVar.g;
        s9e s9eVar = pw1Var2.g;
        Map map2 = ((nc9) w30Var.g).a;
        if (map2 != null && (map = s9eVar.a) != null) {
            map2.putAll(map);
        }
        this.c.addAll(c2dVar.c);
        this.d.addAll(c2dVar.d);
        w30Var.a(pw1Var2.e);
        this.e.addAll(c2dVar.e);
        a2d a2dVar = c2dVar.f;
        if (a2dVar != null) {
            this.m.add(a2dVar);
        }
        InputConfiguration inputConfiguration = c2dVar.i;
        if (inputConfiguration != null) {
            this.g = inputConfiguration;
        }
        LinkedHashSet<ra0> linkedHashSet = this.a;
        linkedHashSet.addAll(c2dVar.a);
        HashSet hashSet = (HashSet) w30Var.e;
        hashSet.addAll(Collections.unmodifiableList(pw1Var.a));
        ArrayList arrayList = new ArrayList();
        for (ra0 ra0Var : linkedHashSet) {
            arrayList.add(ra0Var.a);
            Iterator it = ra0Var.b.iterator();
            while (it.hasNext()) {
                arrayList.add((xc4) it.next());
            }
        }
        if (!arrayList.containsAll(hashSet)) {
            this.k = false;
        }
        int i3 = this.h;
        int i4 = c2dVar.h;
        if (i4 != i3 && i4 != 0 && i3 != 0) {
            this.k = false;
        } else if (i4 != 0) {
            this.h = i4;
        }
        ra0 ra0Var2 = c2dVar.b;
        if (ra0Var2 != null) {
            ra0 ra0Var3 = this.i;
            if (ra0Var3 == ra0Var2 || ra0Var3 == null) {
                this.i = ra0Var2;
            } else {
                this.k = false;
            }
        }
        w30Var.c(ia3Var);
    }

    public final c2d b() {
        if (!this.k) {
            throw new IllegalArgumentException("Unsupported session configuration combination");
        }
        ArrayList arrayList = new ArrayList(this.a);
        ga3 ga3Var = this.j;
        if (ga3Var.b) {
            Collections.sort(arrayList, new i63(5, ga3Var));
        }
        return new c2d(arrayList, new ArrayList(this.c), new ArrayList(this.d), new ArrayList(this.e), this.b.d(), !this.m.isEmpty() ? new fp6(4, this) : null, this.g, this.h, this.i);
    }
}
