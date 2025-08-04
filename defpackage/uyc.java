package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class uyc implements syc, gw0 {
    public final String a;
    public final d8 b;
    public final int c;
    public final List d;
    public final HashSet e;
    public final String[] f;
    public final syc[] g;
    public final List[] h;
    public final boolean[] i;
    public final Map j;
    public final syc[] k;
    public final r7e l;

    public uyc(String str, d8 d8Var, int i, List list, bd4 bd4Var) {
        this.a = str;
        this.b = d8Var;
        this.c = i;
        this.d = (List) bd4Var.b;
        ArrayList arrayList = (ArrayList) bd4Var.o;
        this.e = o23.q0(arrayList);
        int i2 = 0;
        this.f = (String[]) arrayList.toArray(new String[0]);
        this.g = ete.q((ArrayList) bd4Var.X);
        this.h = (List[]) ((ArrayList) bd4Var.c).toArray(new List[0]);
        ArrayList arrayList2 = (ArrayList) bd4Var.Y;
        boolean[] zArr = new boolean[arrayList2.size()];
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            zArr[i2] = ((Boolean) it.next()).booleanValue();
            i2++;
        }
        this.i = zArr;
        ds dsVar = new ds(2, new ke(1, this.f));
        ArrayList arrayList3 = new ArrayList(q23.H(dsVar, 10));
        Iterator it2 = dsVar.iterator();
        while (true) {
            gp4 gp4Var = (gp4) it2;
            if (!gp4Var.b.hasNext()) {
                this.j = ju7.V(arrayList3);
                this.k = ete.q(list);
                this.l = new r7e(new u5b(20, this));
                return;
            }
            uv6 uv6Var = (uv6) gp4Var.next();
            arrayList3.add(new wia(uv6Var.b, Integer.valueOf(uv6Var.a)));
        }
    }

    @Override // defpackage.syc
    public final String a() {
        return this.a;
    }

    @Override // defpackage.gw0
    public final Set b() {
        return this.e;
    }

    @Override // defpackage.syc
    public final boolean c() {
        return false;
    }

    @Override // defpackage.syc
    public final int d(String str) {
        Integer num = (Integer) this.j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // defpackage.syc
    public final d8 e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof uyc) {
            syc sycVar = (syc) obj;
            if (hhd.f(a(), sycVar.a()) && Arrays.equals(this.k, ((uyc) obj).k) && f() == sycVar.f()) {
                int iF = f();
                for (int i = 0; i < iF; i++) {
                    if (hhd.f(i(i).a(), sycVar.i(i).a()) && hhd.f(i(i).e(), sycVar.i(i).e())) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.syc
    public final int f() {
        return this.c;
    }

    @Override // defpackage.syc
    public final String g(int i) {
        return this.f[i];
    }

    @Override // defpackage.syc
    public final List getAnnotations() {
        return this.d;
    }

    @Override // defpackage.syc
    public final List h(int i) {
        return this.h[i];
    }

    public final int hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // defpackage.syc
    public final syc i(int i) {
        return this.g[i];
    }

    @Override // defpackage.syc
    public final boolean isInline() {
        return false;
    }

    @Override // defpackage.syc
    public final boolean j(int i) {
        return this.i[i];
    }

    public final String toString() {
        return o23.c0(gwf.S(0, this.c), ", ", me4.l(new StringBuilder(), this.a, '('), ")", new ljc(1, this), 24);
    }
}
