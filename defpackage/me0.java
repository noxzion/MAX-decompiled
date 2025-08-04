package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final class me0 {
    public final boolean d;
    public final boolean l;
    public boolean m;
    public boolean n;
    public double o;
    public double p;
    public final xwf a = new xwf();
    public final CopyOnWriteArraySet k = new CopyOnWriteArraySet();
    public final et4 b = new et4();
    public final et4 c = new et4();
    public final yq7 g = new yq7();
    public final yq7 h = new yq7();
    public final p7 e = new p7(11, false);
    public final p7 f = new p7(11, false);
    public final exf i = new exf();
    public final exf j = new exf();

    public me0(boolean z, boolean z2) {
        this.l = z2;
        this.d = z;
    }

    public static boolean b(xwf xwfVar, double d, double d2, double d3, ke0 ke0Var) {
        if (d > d3 && d3 > 0.0d) {
            return xwfVar.a(ke0Var, true);
        }
        if (d >= d2 || d2 <= 0.0d) {
            return false;
        }
        return xwfVar.a(ke0Var, false);
    }

    public final void a() {
        boolean zA;
        boolean zA2;
        ge1 ge1VarQ;
        boolean z = this.a.b == 0;
        double d = this.b.b;
        xwf xwfVar = this.a;
        double d2 = this.i.a;
        double d3 = this.j.a;
        ke0 ke0Var = ke0.b;
        boolean zB = b(xwfVar, d, d2, d3, ke0Var);
        double d4 = this.c.b;
        xwf xwfVar2 = this.a;
        double d5 = this.i.b;
        double d6 = this.j.b;
        ke0 ke0Var2 = ke0.c;
        boolean zB2 = zB | b(xwfVar2, d4, d5, d6, ke0Var2);
        boolean z2 = this.n;
        ke0 ke0Var3 = ke0.a;
        boolean zA3 = zB2 | (z2 ? this.a.a(ke0Var3, this.m) : this.a.a(ke0Var3, false));
        boolean z3 = this.l;
        ke0 ke0Var4 = ke0.X;
        ke0 ke0Var5 = ke0.o;
        if (!z3 || Double.isNaN(this.o) || Double.isNaN(this.p)) {
            zA = zA3 | this.a.a(ke0Var4, false);
            zA2 = this.a.a(ke0Var5, false);
        } else {
            zA = zA3 | b(this.a, this.o, this.i.a, this.j.a, ke0Var5);
            zA2 = b(this.a, this.p, this.i.b, this.j.b, ke0Var4);
        }
        if (zA || zA2) {
            xwf xwfVar3 = this.a;
            boolean z4 = xwfVar3.b == 0;
            HashSet hashSet = new HashSet();
            ke0[] ke0VarArrValues = ke0.values();
            int i = 0;
            while (true) {
                boolean[] zArr = xwfVar3.a;
                if (i >= zArr.length) {
                    break;
                }
                if (zArr[i]) {
                    hashSet.add(ke0VarArrValues[i]);
                }
                i++;
            }
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                le0 le0Var = (le0) it.next();
                if (z4 != z) {
                    if (z4) {
                        le0Var.getClass();
                    } else {
                        le0Var.getClass();
                    }
                }
                jyf jyfVar = (jyf) le0Var;
                gx0 gx0Var = jyfVar.b;
                boolean z5 = gx0Var.y0.A.c.a;
                if (!gx0Var.E0 && gx0Var.x1.H(ane.b) && !z5 && (ge1VarQ = gx0Var.q()) != null) {
                    if (!jyfVar.a && (hashSet.contains(ke0Var) || hashSet.contains(ke0Var2))) {
                        jyfVar.a = true;
                        gx0Var.Z.i(ct0.g(ge1VarQ, true));
                    } else if (jyfVar.a && !hashSet.contains(ke0Var) && !hashSet.contains(ke0Var2)) {
                        jyfVar.a = false;
                        gx0Var.Z.i(ct0.g(ge1VarQ, false));
                    }
                }
            }
        }
    }
}
