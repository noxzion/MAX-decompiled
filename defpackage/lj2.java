package defpackage;

/* loaded from: classes2.dex */
public final class lj2 extends taf {
    public final t0c X;
    public final t97 b;
    public final t97 c;
    public final grd o;

    public lj2() {
        mq9 mq9Var = mq9.a;
        r7e r7eVarD = mq9Var.getAccessor().d(ip.class);
        this.b = mq9Var.getAccessor().d(pk.class);
        this.c = r7eVarD;
        grd grdVarA = hrd.a(hw4.a);
        this.o = grdVarA;
        this.X = new t0c(grdVarA);
        grdVarA.setValue(q());
    }

    public final lg7 q() {
        lg7 lg7VarC = hwf.c();
        boolean z = ((qpc) r()).n() != 1;
        boolean z2 = ((qpc) r()).n() == 0;
        boolean z3 = ((qpc) r()).n() == 2;
        lg7VarC.add(new o7d(q7a.a, 0, new hge(r7a.a), null, null, null, new z6d(z, true), null, null, 0, null, 1976));
        if (z) {
            lg7VarC.add(new o7d(q7a.f, 1, new hge(r7a.e), null, null, null, new y6d(z2, true), null, null, 0, null, 1976));
            lg7VarC.add(new o7d(q7a.g, 1, new hge(r7a.f), null, null, null, new y6d(z3, true), null, null, 0, null, 1976));
        }
        return hwf.a(lg7VarC);
    }

    public final ip r() {
        return (ip) this.c.getValue();
    }

    public final void s(long j) {
        if (j == q7a.a) {
            t(((qpc) r()).n() == 1 ? ((qpc) r()).g.getInt("app.notification.chats.show.last", 0) : 1);
        } else if (j == q7a.f) {
            t(0);
        } else if (j == q7a.g) {
            t(2);
        }
    }

    public final void t(int i) {
        String str = i != 1 ? i != 2 ? "ON" : "REPLY" : "OFF";
        ((qpc) r()).r(i);
        pk pkVar = (pk) this.b.getValue();
        eze ezeVar = new eze();
        ezeVar.d = str;
        pkVar.a(new gze(ezeVar));
        this.o.setValue(q());
    }
}
