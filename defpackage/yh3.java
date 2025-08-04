package defpackage;

import android.net.Uri;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yh3 extends dz1 {
    public final t97 j;
    public final t97 k;
    public final t97 l;
    public final pj5 m;
    public final hcd n;
    public final s0c o;
    public final AtomicLong p;

    public yh3(long j, ou3 ou3Var) {
        z7b z7bVar = z7b.a;
        t97 t97VarD = z7bVar.d();
        r7e r7eVarD = z7bVar.getAccessor().d(ap3.class);
        r7e r7eVar = new r7e(new xd3(1));
        t97 t97VarB = z7bVar.b();
        r7e r7eVar2 = new r7e(new xd3(2));
        r7e r7eVarD2 = z7bVar.getAccessor().d(ng0.class);
        super(j, ou3Var);
        this.j = t97VarD;
        this.k = r7eVar;
        this.l = t97VarB;
        r7e r7eVar3 = (r7e) t97VarD;
        this.m = ez3.J(new v11(new ik5(this.c, 2), this.d, th3.w0, 4), ((n3a) ((pae) r7eVar3.getValue())).a());
        hcd hcdVarB = icd.b(0, 0, 0, 7);
        this.n = hcdVarB;
        this.o = new s0c(hcdVarB);
        this.p = new AtomicLong();
        ez3.N(ez3.J(new ck5(this.i, new lh3(this, null), 5), ((n3a) ((pae) r7eVar3.getValue())).a()), ou3Var);
        ez3.N(ez3.J(new ck5(new ph3(new djc(new sh3(new ik5(((ap3) r7eVarD.getValue()).c(j), 2), null, this)), this, 0), new hp0(2, this, yh3.class, "emitState", "emitState(Lone/me/profileedit/screens/changelink/ChangeLink$State;)V", 4, 11), 5), ((n3a) ((pae) r7eVar3.getValue())).b()), ou3Var);
        ez3.N(new ck5(new ph3(((ng0) r7eVarD2.getValue()).b, this, 1), new zv(2, this, yh3.class, "handleError", "handleError(Lone/me/profileedit/screens/changelink/ChangeLinkErrors;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 16), 5), ou3Var);
        ez3.N(new ck5(new s0c(((p8b) r7eVar2.getValue()).a), new mh3(this, null), 5), ou3Var);
    }

    public static final tz1 m(yh3 yh3Var, tf3 tf3Var) {
        Uri uri;
        yh3Var.getClass();
        String str = tf3Var.a.c.p;
        return new tz1(i8a.f2, (str == null || (uri = Uri.parse(str)) == null) ? null : uri.getLastPathSegment(), null, null, false);
    }

    @Override // defpackage.dz1
    public final void b() {
    }

    @Override // defpackage.dz1
    public final pj5 f() {
        return this.m;
    }

    @Override // defpackage.dz1
    public final Object j(Continuation continuation) throws Throwable {
        tz1 tz1Var = (tz1) this.i.getValue();
        jue jueVar = jue.a;
        if (tz1Var == null) {
            return jueVar;
        }
        pu3 pu3Var = pu3.a;
        Integer num = null;
        if (tz1Var.e) {
            Object objA = this.f.a(new f6b(tz1Var.c, num, 14), continuation);
            return objA == pu3Var ? objA : jueVar;
        }
        String str = tz1Var.b;
        String string = str != null ? h0e.B0(str).toString() : null;
        if (string == null || string.length() == 0) {
            str = "$REMOVE$";
        }
        Object objU = xs7.U(((n3a) ((pae) this.j.getValue())).b(), new uh3(this, str, null), continuation);
        return objU == pu3Var ? objU : jueVar;
    }

    @Override // defpackage.dz1
    public final void k(String str) {
        xs7.E(this.b, ((n3a) ((pae) this.j.getValue())).c().getImmediate(), null, new xh3(this, str, null), 2);
    }

    public final Object n(iz1 iz1Var, Continuation continuation) {
        boolean zF = hhd.f(iz1Var, fz1.a);
        jue jueVar = jue.a;
        pu3 pu3Var = pu3.a;
        hcd hcdVar = this.f;
        if (zF) {
            Object objA = hcdVar.a(new f6b(new hge(i8a.i2), new hge(i8a.g2), true, new Integer(phc.J)), continuation);
            return objA == pu3Var ? objA : jueVar;
        }
        if (hhd.f(iz1Var, gz1.a)) {
            Object objA2 = hcdVar.a(new f6b(new hge(i8a.j2), new hge(i8a.h2), true, new Integer(phc.J)), continuation);
            return objA2 == pu3Var ? objA2 : jueVar;
        }
        Integer num = null;
        int i = 14;
        if (iz1Var instanceof ez1) {
            Object objA3 = hcdVar.a(new f6b(((ez1) iz1Var).a, num, i), continuation);
            return objA3 == pu3Var ? objA3 : jueVar;
        }
        if (!(iz1Var instanceof hz1)) {
            throw new NoWhenBranchMatchedException();
        }
        Object objA4 = hcdVar.a(new f6b(((hz1) iz1Var).a, num, i), continuation);
        return objA4 == pu3Var ? objA4 : jueVar;
    }
}
