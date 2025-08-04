package defpackage;

import java.util.Iterator;

/* loaded from: classes.dex */
public final /* synthetic */ class qo1 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ t97 b;
    public final /* synthetic */ t97 c;

    public /* synthetic */ qo1(t97 t97Var, t97 t97Var2, int i) {
        this.a = i;
        this.b = t97Var;
        this.c = t97Var2;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        Object next;
        switch (this.a) {
            case 0:
                return x87.c().plus(((n3a) ((pae) this.b.getValue())).b()).plus((hu3) this.c.getValue());
            case 1:
                ep5 ep5VarA = ((rq2) this.b.getValue()).a();
                or2 nr2Var = ep5VarA.b() ? mr2.a : new nr2(ep5VarA.z0, ep5VarA.Y, ep5VarA.A0, ep5VarA.B0, ep5VarA.E0);
                aw2 aw2Var = (aw2) ((tr2) this.c.getValue());
                aw2Var.getClass();
                i22 i22Var = (i22) myc.O(aw2Var.h(aw2.i(new es(2, aw2Var.l().D(nr2Var.a())), nr2Var), nr2Var));
                Long lValueOf = i22Var != null ? Long.valueOf(i22Var.a) : null;
                return Long.valueOf(lValueOf != null ? lValueOf.longValue() : -1L);
            case 2:
                ep5 ep5VarA2 = ((rq2) this.b.getValue()).a();
                or2 nr2Var2 = ep5VarA2.b() ? mr2.a : new nr2(ep5VarA2.z0, ep5VarA2.Y, ep5VarA2.A0, ep5VarA2.B0, ep5VarA2.E0);
                aw2 aw2Var2 = (aw2) ((tr2) this.c.getValue());
                aw2Var2.getClass();
                Iterator it = aw2Var2.h(aw2.i(new es(2, aw2Var2.l().D(nr2Var2.a())), nr2Var2), nr2Var2).iterator();
                if (it.hasNext()) {
                    next = it.next();
                    while (it.hasNext()) {
                        next = it.next();
                    }
                } else {
                    next = null;
                }
                i22 i22Var2 = (i22) next;
                Long lValueOf2 = i22Var2 != null ? Long.valueOf(i22Var2.a) : null;
                return Long.valueOf(lValueOf2 != null ? lValueOf2.longValue() : -1L);
            case 3:
                return n1g.a(lp.a().plus(((n3a) ((pae) this.b.getValue())).a().limitedParallelism(1, "non-contacts")).plus((hu3) this.c.getValue()));
            case 4:
                return n1g.a(((n3a) ((pae) this.b.getValue())).b().limitedParallelism(1, "shortcuts").plus((hu3) this.c.getValue()));
            default:
                return new ijb(this.b, this.c);
        }
    }

    public /* synthetic */ qo1(r7e r7eVar, t97 t97Var, gq2 gq2Var, int i) {
        this.a = i;
        this.b = r7eVar;
        this.c = t97Var;
    }
}
