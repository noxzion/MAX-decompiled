package defpackage;

/* loaded from: classes.dex */
public final class fxb extends taf {
    public final le1 b;
    public final po1 c;
    public final t0c o;

    public fxb(le1 le1Var, po1 po1Var) {
        Object value;
        hge hgeVar;
        jge jgeVar;
        this.b = le1Var;
        this.c = po1Var;
        grd grdVarA = hrd.a(ixb.c);
        this.o = new t0c(grdVarA);
        do {
            value = grdVarA.getValue();
            ixb ixbVar = (ixb) value;
            qja qjaVarD = this.c.d();
            qja qjaVar = (qja) ((bka) ((t0c) this.c.e()).a.getValue()).c.get(this.b);
            hgeVar = hhd.f(qjaVarD.a.getId(), this.b) ? new hge(r1a.l1) : new hge(r1a.k1);
            ne1 ne1Var = qjaVarD.a;
            jgeVar = null;
            jgeVar = null;
            if (!hhd.f(ne1Var.getId(), this.b) && ne1Var.m()) {
                int i = r1a.j1;
                String name = qjaVar != null ? qjaVar.b.getName() : null;
                jgeVar = new jge(i, cs.g0(new Object[]{name == null ? "" : name}));
            }
            ixbVar.getClass();
        } while (!grdVarA.b(value, new ixb(hgeVar, jgeVar)));
    }
}
