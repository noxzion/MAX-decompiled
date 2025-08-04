package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class jp0 extends h5b {
    public final t97 f;
    public final t97 g;
    public final t97 h;
    public final t97 i;
    public final t97 j;
    public final t97 k;
    public final qg4 l;

    public jp0(long j, ou3 ou3Var) {
        super(j);
        i6b i6bVar = i6b.a;
        t97 t97VarE = i6bVar.e();
        this.f = t97VarE;
        this.g = i6bVar.c();
        this.h = i6bVar.getAccessor().d(zod.class);
        this.i = i6bVar.getAccessor().d(g5e.class);
        t97 t97VarF = i6bVar.f();
        this.j = i6bVar.getAccessor().d(xzc.class);
        this.k = ez3.O(3, new m(20));
        qg4 qg4VarA = ((o5b) i6bVar.getAccessor().c(o5b.class)).a(j);
        this.l = qg4VarA;
        ez3.N(ez3.J(new ck5(new bc(new ik5(((ap3) t97VarE.getValue()).c(j), 2), 4, this), new hp0(2, this, jp0.class, "emitState", "emitState(Lone/me/profile/viewmodel/logic/Profile$State;)V", 4, 0), 5), ((n3a) ((pae) t97VarF.getValue())).a()), ou3Var);
        ez3.N(ez3.J(new ck5(new s0c(qg4VarA.d), new hp0(2, this, jp0.class, "handleProfileEvent", "handleProfileEvent(Lone/me/profile/viewmodel/logic/DialogProfileEvent;)V", 4, 1), 5), ((n3a) ((pae) t97VarF.getValue())).a()), ou3Var);
    }

    @Override // defpackage.h5b
    public final Object B(Continuation continuation) {
        Long lI = i();
        jue jueVar = jue.a;
        if (lI != null) {
            Object objA = ((zod) this.h.getValue()).a(lI.longValue(), continuation);
            if (objA == pu3.a) {
                return objA;
            }
        }
        return jueVar;
    }

    @Override // defpackage.h5b
    public final Object C(Continuation continuation) {
        Long lI = i();
        jue jueVar = jue.a;
        if (lI != null) {
            Object objA = ((g5e) this.i.getValue()).a(lI.longValue(), continuation);
            if (objA == pu3.a) {
                return objA;
            }
        }
        return jueVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x022b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.g5b E(defpackage.tf3 r25) {
        /*
            Method dump skipped, instructions count: 613
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp0.E(tf3):g5b");
    }

    public final i22 F() {
        return ((aw2) ((bv2) this.g.getValue())).q(this.a);
    }

    @Override // defpackage.h5b
    public final void d() {
        qg4 qg4Var = this.l;
        qg4Var.b.f(qg4Var);
    }

    @Override // defpackage.h5b
    public final String h() {
        tf3 tf3Var = (tf3) ((ap3) this.f.getValue()).c(this.a).a.getValue();
        if (tf3Var != null) {
            return tf3Var.g();
        }
        return null;
    }

    @Override // defpackage.h5b
    public final Long i() {
        i22 i22VarF = F();
        if (i22VarF != null) {
            return Long.valueOf(i22VarF.a);
        }
        return null;
    }

    @Override // defpackage.h5b
    public final Long j() {
        i22 i22VarF = F();
        if (i22VarF != null) {
            return Long.valueOf(i22VarF.b.a);
        }
        return null;
    }

    @Override // defpackage.h5b
    public final int k() {
        return 2;
    }

    @Override // defpackage.h5b
    public final r6b l() {
        return r6b.X;
    }

    @Override // defpackage.h5b
    public final Object n(Continuation continuation) {
        return ((aw2) ((bv2) this.g.getValue())).u(this.a, continuation);
    }

    @Override // defpackage.h5b
    public final a34 x() {
        y76 y76Var = r6b.b;
        kdb.c.getClass();
        return new a34(":profile/avatars?id=" + this.a + "&type=contact");
    }
}
