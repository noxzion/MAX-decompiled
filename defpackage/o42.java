package defpackage;

import android.net.Uri;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class o42 extends dz1 {
    public static final /* synthetic */ k77[] x;
    public final c8b j;
    public final t97 k;
    public final t97 l;
    public final t97 m;
    public final t97 n;
    public final t97 o;
    public final pj5 p;
    public final hcd q;
    public final s0c r;
    public final e3 s;
    public final AtomicLong t;
    public final AtomicLong u;
    public final AtomicLong v;
    public final AtomicBoolean w;

    static {
        hc9 hc9Var = new hc9(o42.class, "generateLinkJob", "getGenerateLinkJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        x = new k77[]{hc9Var};
    }

    public o42(long j, ou3 ou3Var, c8b c8bVar) {
        z7b z7bVar = z7b.a;
        t97 t97VarD = z7bVar.d();
        t97 t97VarC = z7bVar.c();
        r7e r7eVarD = z7bVar.getAccessor().d(gg7.class);
        r7e r7eVar = new r7e(new p22(4));
        t97 t97VarB = z7bVar.b();
        r7e r7eVar2 = new r7e(new p22(5));
        r7e r7eVarD2 = z7bVar.getAccessor().d(ng0.class);
        super(j, ou3Var);
        this.j = c8bVar;
        this.k = t97VarD;
        this.l = t97VarC;
        this.m = r7eVarD;
        this.n = r7eVar;
        this.o = t97VarB;
        r7e r7eVar3 = (r7e) t97VarD;
        this.p = ez3.J(new v11(new ik5(this.c, 2), this.d, j42.w0, 4), ((n3a) ((pae) r7eVar3.getValue())).a());
        hcd hcdVarB = icd.b(0, 0, 0, 7);
        this.q = hcdVarB;
        this.r = new s0c(hcdVarB);
        this.s = hwf.t();
        this.t = new AtomicLong();
        this.u = new AtomicLong();
        this.v = new AtomicLong();
        this.w = new AtomicBoolean();
        ez3.N(ez3.J(new ck5(this.i, new s32(this, null), 5), ((n3a) ((pae) r7eVar3.getValue())).a()), ou3Var);
        ez3.N(ez3.J(new ck5(new e42(new ck5(new djc(new i42(new ik5(((aw2) ((bv2) ((r7e) t97VarC).getValue())).m(j), 2), null, this)), new t32(this, null), 5), this, 0), new u32(this, null), 5), ((n3a) ((pae) r7eVar3.getValue())).b()), ou3Var);
        ez3.N(new ck5(new e42(((ng0) r7eVarD2.getValue()).b, this, 1), new zv(2, this, o42.class, "handleError", "handleError(Lone/me/profileedit/screens/changelink/ChangeLinkErrors;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 2), 5), ou3Var);
        ez3.N(new ck5(new s0c(((p8b) r7eVar2.getValue()).a), new q32(this, j, null), 5), ou3Var);
    }

    public static final void m(o42 o42Var, i22 i22Var) {
        o42Var.getClass();
        sz1 sz1VarT = t(i22Var);
        o42Var.h.m(null, sz1VarT);
        grd grdVar = o42Var.i;
        grdVar.m(null, sz1VarT);
        sz1 sz1Var = (sz1) grdVar.getValue();
        if ((sz1Var != null ? sz1Var.b : null) == rz1.c) {
            grdVar.m(null, sz1VarT);
        }
        o42Var.d(o42Var.s());
    }

    public static sz1 t(i22 i22Var) {
        String str;
        String lastPathSegment;
        Object next;
        Uri uri;
        m54 m54Var = rz1.a;
        int i = i22Var.b.r0;
        if (i == 1) {
            str = "PUBLIC";
        } else {
            if (i != 2) {
                throw null;
            }
            str = "PRIVATE";
        }
        m54Var.getClass();
        Iterator it = rz1.X.iterator();
        while (true) {
            u1 u1Var = (u1) it;
            lastPathSegment = null;
            if (!u1Var.hasNext()) {
                next = null;
                break;
            }
            next = u1Var.next();
            if (hhd.f(((rz1) next).name(), str)) {
                break;
            }
        }
        rz1 rz1Var = (rz1) next;
        if (rz1Var == null) {
            rz1Var = rz1.c;
        }
        rz1 rz1Var2 = rz1.c;
        o62 o62Var = i22Var.b;
        if (rz1Var == rz1Var2) {
            lastPathSegment = o62Var.I;
        } else {
            String str2 = o62Var.I;
            if (str2 != null && (uri = Uri.parse(str2)) != null) {
                lastPathSegment = uri.getLastPathSegment();
            }
        }
        return new sz1(rz1Var, lastPathSegment);
    }

    @Override // defpackage.dz1
    public final void a() {
        xs7.E(this.b, ((n3a) p()).a(), null, new w32(this, null), 2);
    }

    @Override // defpackage.dz1
    public final void b() {
        k77[] k77VarArr = x;
        k77 k77Var = k77VarArr[0];
        e3 e3Var = this.s;
        g37 g37Var = (g37) e3Var.T0(this, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(this, k77VarArr[0], null);
    }

    @Override // defpackage.dz1
    public final Object c(Continuation continuation) {
        Object objN = n(continuation);
        return objN == pu3.a ? objN : jue.a;
    }

    @Override // defpackage.dz1
    public final void e() {
        qod qodVarE = xs7.E(this.b, ((n3a) p()).b(), null, new y32(this, true, null), 2);
        this.s.o1(this, x[0], qodVarE);
    }

    @Override // defpackage.dz1
    public final pj5 f() {
        return this.p;
    }

    @Override // defpackage.dz1
    public final void g(int i) {
        xs7.E(this.b, null, null, new z32(i, this, null), 3);
    }

    @Override // defpackage.dz1
    public final void h(int i) {
        xs7.E(this.b, ((n3a) p()).a(), null, new a42(i, this, null), 2);
    }

    @Override // defpackage.dz1
    public final void i(int i) {
        xs7.E(this.b, ((n3a) p()).a(), null, new b42(i, this, null), 2);
    }

    @Override // defpackage.dz1
    public final Object j(Continuation continuation) throws Throwable {
        sz1 sz1Var;
        i22 i22VarO = o();
        jue jueVar = jue.a;
        if (i22VarO == null || (sz1Var = (sz1) this.i.getValue()) == null) {
            return jueVar;
        }
        c8b c8bVar = c8b.c;
        hcd hcdVar = this.f;
        pu3 pu3Var = pu3.a;
        if (this.j == c8bVar && i22VarO.G() && hhd.f(q(), Boolean.FALSE)) {
            Object objA = hcdVar.a(new b6b(this.a), continuation);
            return objA == pu3Var ? objA : jueVar;
        }
        Integer num = null;
        if (sz1Var.f) {
            Object objA2 = hcdVar.a(new f6b(sz1Var.d, num, 14), continuation);
            return objA2 == pu3Var ? objA2 : jueVar;
        }
        Object objU = xs7.U(((n3a) p()).b(), new k42(this, sz1Var, i22VarO, null), continuation);
        return objU == pu3Var ? objU : jueVar;
    }

    @Override // defpackage.dz1
    public final void k(String str) {
        xs7.E(this.b, ((n3a) p()).c().getImmediate(), null, new n42(this, str, null), 2);
    }

    @Override // defpackage.dz1
    public final void l(int i) {
        int i2 = f8a.i0;
        String str = null;
        grd grdVar = this.i;
        grd grdVar2 = this.h;
        if (i == i2) {
            sz1 sz1Var = (sz1) grdVar2.getValue();
            rz1 rz1Var = sz1Var != null ? sz1Var.b : null;
            rz1 rz1Var2 = rz1.c;
            grdVar.setValue(rz1Var == rz1Var2 ? (sz1) grdVar2.getValue() : new sz1(rz1Var2, str));
            return;
        }
        if (i == f8a.j0) {
            sz1 sz1Var2 = (sz1) grdVar2.getValue();
            rz1 rz1Var3 = sz1Var2 != null ? sz1Var2.b : null;
            rz1 rz1Var4 = rz1.b;
            grdVar.setValue(rz1Var3 == rz1Var4 ? (sz1) grdVar2.getValue() : new sz1(rz1Var4, str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object n(kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o42.n(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final i22 o() {
        return (i22) ((aw2) ((bv2) this.l.getValue())).m(this.a).a.getValue();
    }

    public final pae p() {
        return (pae) this.k.getValue();
    }

    public final Boolean q() {
        sz1 sz1Var = (sz1) this.h.getValue();
        if (sz1Var != null) {
            return Boolean.valueOf(sz1Var.b((uz1) this.i.getValue()));
        }
        return null;
    }

    public final Object r(iz1 iz1Var, Continuation continuation) {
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

    public final cz1 s() {
        i22 i22VarO = o();
        return new cz1(new qz1((i22VarO == null || !i22VarO.G()) ? i8a.d2 : i8a.X1, false, true, false), ((jz1) this.g.getValue()).a(this));
    }
}
