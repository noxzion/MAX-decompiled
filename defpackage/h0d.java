package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes2.dex */
public final class h0d extends f1d {
    public final /* synthetic */ int D0 = 0;
    public final Object E0;

    public h0d(g0d g0dVar) {
        super(g0dVar);
        this.E0 = (xm8) g0dVar.m;
    }

    @Override // defpackage.f1d
    public final uo8 y() {
        List arrayList;
        jj7 jj7VarC;
        List list;
        switch (this.D0) {
            case 0:
                xm8 xm8Var = (xm8) this.E0;
                jj7 jj7Var = xm8Var.a.D0;
                if (jj7Var == null || (list = (List) jj7Var.a) == null) {
                    arrayList = hw4.a;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : list) {
                        if (((o10) obj).g == null) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList = new ArrayList(q23.H(arrayList2, 10));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        m00 m00VarJ = ((o10) it.next()).j();
                        m00VarJ.l = UUID.randomUUID().toString();
                        arrayList.add(m00VarJ.a());
                    }
                }
                uo8 uo8VarE = xm8Var.a.E();
                uo8VarE.b = 0L;
                uo8VarE.u = true;
                jj7 jj7Var2 = xm8Var.a.D0;
                if (jj7Var2 != null) {
                    p10 p10VarI = jj7Var2.I();
                    p10VarI.c = null;
                    p10VarI.b = null;
                    p10VarI.a = arrayList;
                    jj7VarC = p10VarI.c();
                } else {
                    jj7VarC = null;
                }
                uo8VarE.n = jj7VarC;
                uo8VarE.p = 0;
                uo8VarE.q = 0L;
                uo8VarE.s = null;
                uo8VarE.t = null;
                uo8VarE.x = 0L;
                uo8VarE.y = 0L;
                uo8VarE.r = null;
                uo8VarE.G = null;
                return uo8VarE;
            default:
                m00 m00Var = new m00();
                m00Var.c = (t00) this.E0;
                m00Var.a = j10.b;
                o10 o10VarA = m00Var.a();
                p10 p10Var = new p10();
                p10Var.a = Collections.singletonList(o10VarA);
                jj7 jj7VarC2 = p10Var.c();
                uo8 uo8Var = new uo8();
                uo8Var.n = jj7VarC2;
                return uo8Var;
        }
    }

    public h0d(g0d g0dVar, byte b) {
        super(g0dVar);
        this.E0 = (t00) g0dVar.m;
    }
}
