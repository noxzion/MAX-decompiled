package defpackage;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class qt5 extends taf {
    public final t0c A0;
    public boolean B0;
    public final s5a X;
    public final kdf Y;
    public final t97 Z;
    public final pae b;
    public final g5a c;
    public final td3 o;
    public final grd w0;
    public final t0c x0;
    public final grd y0;
    public final t0c z0;

    public qt5() {
        t97 t97Var = mqc.y;
        tp2 tp2Var = tp2.a;
        c5a c5aVar = (c5a) tp2Var.getAccessor().c(c5a.class);
        nqc nqcVar = nqc.a;
        pae paeVarS = nqcVar.s();
        g5a g5aVar = (g5a) nqcVar.getAccessor().c(g5a.class);
        td3 td3Var = (td3) tp2Var.getAccessor().c(td3.class);
        s5a s5aVar = (s5a) tp2Var.getAccessor().c(s5a.class);
        tp2Var.getAccessor().d(v6a.class);
        kdf kdfVar = (kdf) tp2Var.getAccessor().c(kdf.class);
        this.b = paeVarS;
        this.c = g5aVar;
        this.o = td3Var;
        this.X = s5aVar;
        this.Y = kdfVar;
        this.Z = t97Var;
        lg7 lg7VarC = hwf.c();
        List<r49> list = (List) ((AtomicReference) ((s49) s5aVar.c.getValue()).c).get();
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        boolean z = false;
        for (r49 r49Var : list) {
            if (hhd.f(r49Var.a, "all.chat.folder")) {
                z = true;
            }
            arrayList.add(new dr5(r49Var.a, r49Var.b, null, r49Var.c, r49Var.d));
        }
        lg7VarC.addAll(arrayList);
        if (!z) {
            lg7VarC.add(0, new dr5("all.chat.folder", this.c.a.getString(cic.e0), null, dv3.b, EnumSet.allOf(fr5.class)));
        }
        grd grdVarA = hrd.a(hwf.a(lg7VarC));
        this.w0 = grdVarA;
        this.x0 = new t0c(grdVarA);
        grd grdVarA2 = hrd.a(0);
        this.y0 = grdVarA2;
        this.z0 = new t0c(grdVarA2);
        ez3.N(ez3.J(new ck5(ez3.J(new v11(((b92) ((v72) this.Z.getValue())).g(), c5aVar.f, new c3(this, null, 12), 4), ((n3a) this.b).a()), new kt5(this, null), 5), ((n3a) this.b).b()), this.a);
        int i = zp4.o;
        long jE = zp4.e(mt0.P(2, eq4.SECONDS));
        k7c k7cVar = new k7c();
        k7cVar.a = System.currentTimeMillis();
        this.A0 = ez3.d0(ez3.z(ez3.P(ez3.z(vx3.M(new v11(ez3.h(new pt5(this, k7cVar, null)), new bc(new t0c(this.o.a), 22, this), new ah1(3, null, 1), 4), mt0.P(500, eq4.MILLISECONDS))), new nt5(k7cVar, jE, null))), this.a, ucd.b, te6.c);
    }

    public final void q(String str) {
        if (str == null) {
            return;
        }
        Iterator it = ((List) this.w0.getValue()).iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            } else if (hhd.f(((dr5) it.next()).a, str)) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            this.y0.m(null, Integer.valueOf(i));
        }
    }
}
