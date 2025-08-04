package defpackage;

import android.app.Application;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class rj9 extends taf {
    public final s0c A0;
    public final v11 B0;
    public final grd C0;
    public final u09 D0;
    public final grd X;
    public volatile int Y;
    public final l05 Z;
    public final /* synthetic */ ii9 b;
    public final zwc c;
    public volatile mi9 o;
    public final dcd w0;
    public final ghe x0;
    public final t0c y0;
    public final hcd z0;

    /* JADX WARN: Type inference failed for: r12v5, types: [mj9] */
    public rj9(Long l, z7c z7cVar, r7e r7eVar, r7e r7eVar2, r7e r7eVar3, t97 t97Var, t97 t97Var2) {
        zwc c8cVar;
        Continuation continuation = null;
        cxa cxaVar = cxa.a;
        final int i = 0;
        final int i2 = 1;
        ko7 ko7Var = ko7.a;
        r7e r7eVarD = ko7Var.getAccessor().d(qna.class);
        r7e r7eVarD2 = ko7Var.getAccessor().d(mg5.class);
        r7e r7eVarD3 = ko7Var.getAccessor().d(Application.class);
        r7e r7eVarD4 = ko7Var.getAccessor().d(xzc.class);
        r7e r7eVarD5 = ko7Var.getAccessor().d(pk.class);
        r7e r7eVarD6 = ko7Var.getAccessor().d(hba.class);
        r7e r7eVarD7 = ko7Var.getAccessor().d(ap3.class);
        r7e r7eVarD8 = ko7Var.getAccessor().d(c70.class);
        r7e r7eVarB = ko7Var.getAccessor().b(vw9.class);
        ii9 ii9Var = new ii9(r7eVarD, t97Var, r7eVarD2, r7eVarD3, r7eVarD4, r7eVarD6);
        this.b = ii9Var;
        if (z7cVar != null) {
            c8cVar = new c8c(z7cVar, this.a, new s16(this) { // from class: mj9
                public final /* synthetic */ rj9 b;

                {
                    this.b = this;
                }

                @Override // defpackage.s16
                public final Object invoke() {
                    switch (i) {
                        case 0:
                            taf.o(this.b.Z, ri9.b);
                            break;
                        default:
                            taf.o(this.b.Z, v03.b);
                            break;
                    }
                    return jue.a;
                }
            }, r7eVar3, t97Var2, r7eVar2, t97Var, r7eVarD5, r7eVarD8, r7eVarB);
        } else {
            if (l == null) {
                throw new IllegalStateException("Pass registrationData or contactId to work with NeuroAvatarsDelegate".toString());
            }
            long jLongValue = l.longValue();
            ContextScope contextScope = this.a;
            s16 s16Var = new s16(this) { // from class: mj9
                public final /* synthetic */ rj9 b;

                {
                    this.b = this;
                }

                @Override // defpackage.s16
                public final Object invoke() {
                    switch (i2) {
                        case 0:
                            taf.o(this.b.Z, ri9.b);
                            break;
                        default:
                            taf.o(this.b.Z, v03.b);
                            break;
                    }
                    return jue.a;
                }
            };
            ap3 ap3Var = (ap3) r7eVarD7.getValue();
            s30 s30Var = new s30();
            s30Var.a = s16Var;
            s30Var.b = r7eVarD5;
            hcd hcdVarA = icd.a(1, 1, 2);
            s30Var.c = hcdVarA;
            s30Var.o = new s0c(hcdVarA);
            grd grdVarA = hrd.a(cxaVar);
            s30Var.X = grdVarA;
            s30Var.Y = new t0c(grdVarA);
            ez3.N(new ck5(ap3Var.c(jLongValue), new dfb(s30Var, null), 5), contextScope);
            c8cVar = s30Var;
        }
        this.c = c8cVar;
        u09 u09Var = new u09(ii9Var.j, 4);
        grd grdVarA2 = hrd.a(hw4.a);
        this.X = grdVarA2;
        this.Z = new l05(0);
        bd3 bd3Var = c8cVar instanceof bd3 ? (bd3) c8cVar : null;
        this.w0 = bd3Var != null ? bd3Var.f() : null;
        this.x0 = c8cVar.g();
        this.y0 = ez3.d0(new ck5(ez3.z(new v11(ez3.Q(c8cVar.e(), u09Var), c8cVar.c(), new z9(3, continuation, 25), 4)), new oj9(this, null), 5), this.a, ucd.a, new kwc(null, cxaVar));
        hcd hcdVarB = icd.b(0, Integer.MAX_VALUE, 0, 4);
        this.z0 = hcdVarB;
        this.A0 = new s0c(hcdVarB);
        hcd hcdVarA2 = icd.a(1, 1, 2);
        this.B0 = new v11(new t0c(grdVarA2), hcdVarA2, new vp7(3, null, 2), 4);
        grd grdVarA3 = hrd.a(iw4.a);
        this.C0 = grdVarA3;
        this.D0 = new u09(new t0c(grdVarA3), 5);
        ArrayList arrayList = new ArrayList(16);
        while (i < 16) {
            arrayList.add(new jj9());
            i++;
        }
        hcdVarA2.g(arrayList);
        qi9 qi9Var = (qi9) r7eVar.getValue();
        qi9Var.getClass();
        ez3.N(ez3.J(new ck5(ez3.J(new djc(new pi9(qi9Var, null)), ((n3a) ((pae) qi9Var.c.getValue())).b()), new nj9(this, null), 5), ((n3a) ((pae) t97Var.getValue())).b()), this.a);
    }

    @Override // defpackage.taf
    public final void p() {
        lp.d(this.b.f.getCoroutineContext());
    }

    public final void q() {
        ii9 ii9Var = this.b;
        if (!((qna) ii9Var.a.getValue()).b(qna.l)) {
            ii9Var.g.g(bc0.a);
        } else {
            xs7.E(ii9Var.f, null, null, new hi9(ii9Var, null), 3);
        }
    }
}
