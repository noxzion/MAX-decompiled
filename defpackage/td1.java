package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.ListIterator;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class td1 extends taf implements vj1 {
    public String A0;
    public final grd B0;
    public final grd C0;
    public final al1 D0;
    public final grd E0;
    public final t0c F0;
    public final l05 G0;
    public final po1 X;
    public final m54 Y;
    public final t97 Z;
    public final yl1 b;
    public final aka c;
    public final pae o;
    public final t97 w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    public td1(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, yl1 yl1Var, aka akaVar, pae paeVar, po1 po1Var, m54 m54Var) {
        Object value;
        t97 t97Var6 = mqc.h;
        this.b = yl1Var;
        this.c = akaVar;
        this.o = paeVar;
        this.X = po1Var;
        this.Y = m54Var;
        this.Z = t97Var6;
        this.w0 = t97Var4;
        this.x0 = t97Var2;
        this.y0 = t97Var;
        this.z0 = ez3.O(3, new a01(17));
        this.A0 = "";
        grd grdVarA = hrd.a(be1.g);
        this.B0 = grdVarA;
        this.C0 = grdVarA;
        this.D0 = new al1();
        grd grdVarA2 = hrd.a(qa.c);
        this.E0 = grdVarA2;
        this.F0 = new t0c(grdVarA2);
        this.G0 = new l05(0);
        ez3.N(new ck5(((py0) ((vx0) t97Var4.getValue())).w0, new jd1(this, null), 5), this.a);
        xs7.E(this.a, ((n3a) paeVar).e(), null, new ld1(this, null), 2);
        ez3.N(new ck5(yl1Var.j, new md1(this, null), 5), this.a);
        ez3.N(new ck5(((x11) po1Var.f).k, new nd1(this, null), 5), this.a);
        ez3.N(new v11(po1Var.c.e, new s01(po1Var.e(), t97Var3, 1), new od1(t97Var3, this, (Continuation) null, 0), 4), this.a);
        if (((kb5) ((jb5) t97Var5.getValue())).p()) {
            ez3.N(new ck5(((py0) ((vx0) t97Var4.getValue())).F0, new pd1(this, t97Var5, null), 5), this.a);
        } else {
            do {
                value = grdVarA.getValue();
            } while (!grdVarA.b(value, be1.a((be1) value, null, r(), null, false, null, false, 29)));
        }
        ez3.N(new ck5(((py0) this.X.l).D0, new qd1(this, null), 5), this.a);
        ((ep1) ((so1) this.x0.getValue())).d(this);
    }

    public static final void q(td1 td1Var, lg7 lg7Var, Map map) {
        Object value;
        be1 be1Var;
        ArrayList arrayList;
        grd grdVar = td1Var.B0;
        do {
            value = grdVar.getValue();
            be1Var = (be1) value;
            arrayList = new ArrayList(q23.H(lg7Var, 10));
            ListIterator listIterator = lg7Var.listIterator(0);
            while (true) {
                jg7 jg7Var = (jg7) listIterator;
                if (!jg7Var.hasNext()) {
                    break;
                }
                qja qjaVar = (qja) jg7Var.next();
                le1 id = qjaVar.a.getId();
                vl1 vl1Var = qjaVar.b;
                String strQ = vl1Var.q();
                if (strQ == null) {
                    strQ = "";
                }
                String str = strQ;
                String name = vl1Var.getName();
                ne1 ne1Var = qjaVar.a;
                boolean zM = ne1Var.m();
                boolean zO = ne1Var.o();
                boolean zH = ne1Var.h();
                Long l = (Long) map.get(ne1Var.getId());
                arrayList.add(new ad1(id, name, str, zO, zM, zH, l != null ? l.longValue() : -1L, Integer.valueOf((ne1Var.m() && ne1Var.o()) ? r1a.X1 : ne1Var.m() ? r1a.U1 : ne1Var.o() ? r1a.W1 : r1a.Y1)));
            }
        } while (!grdVar.b(value, be1.a(be1Var, o23.m0(arrayList, (Comparator) td1Var.z0.getValue()), null, null, false, null, false, 62)));
    }

    public static lg7 r() {
        lg7 lg7VarC = hwf.c();
        lg7VarC.add(new c1a(o1a.U0, Integer.valueOf(r1a.e1), (Integer) null, Integer.valueOf(n1a.R), (Integer) null, 52));
        lg7VarC.add(new c1a(o1a.T0, Integer.valueOf(r1a.b1), (Integer) null, Integer.valueOf(n1a.d), (Integer) null, 52));
        return hwf.a(lg7VarC);
    }

    @Override // defpackage.vj1
    public final void j() {
        taf.o(this.G0, ch1.C);
    }
}
