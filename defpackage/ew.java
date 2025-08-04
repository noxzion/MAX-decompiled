package defpackage;

import android.net.Uri;

/* loaded from: classes2.dex */
public final class ew implements p0c, t55 {
    public final /* synthetic */ int a;
    public final Object b;
    public Object c;
    public volatile Object o;

    public /* synthetic */ ew(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.n0c
    public Object T0(Object obj, k77 k77Var) {
        switch (this.a) {
            case 0:
                Object obj2 = this.o;
                if (obj2 != null) {
                    return obj2;
                }
                Object value = ((t97) this.b).getValue();
                this.o = value;
                return value;
            default:
                Object obj3 = this.o;
                if (obj3 != null) {
                    return obj3;
                }
                Object value2 = ((t97) this.b).getValue();
                this.o = value2;
                return value2;
        }
    }

    @Override // defpackage.t55
    public void e() {
        ((nl) this.b).setSessionInfo(null);
        ppc ppcVar = ppc.c;
        ((jj7) this.c).getClass();
        g(ppcVar.b("CGPGAGLGDIHBABABA"));
    }

    @Override // defpackage.t55
    public ppc f() {
        String str;
        ppc ppcVarC = (ppc) this.o;
        if (ppcVarC == null) {
            ml sessionInfo = ((nl) this.b).getSessionInfo();
            ppc ppcVar = ppc.c;
            ((jj7) this.c).getClass();
            ppc ppcVarB = ppcVar.b("CGPGAGLGDIHBABABA");
            if ((sessionInfo != null ? sessionInfo.c : null) != null) {
                ppcVarB = ppcVarB.d(Uri.parse(sessionInfo.c));
            }
            ppcVarC = ((sessionInfo != null ? sessionInfo.a : null) == null || (str = sessionInfo.b) == null) ? ppcVarB : ppcVarB.c(sessionInfo.a, str);
        }
        this.o = ppcVarC;
        return ppcVarC;
    }

    @Override // defpackage.t55
    public void g(ppc ppcVar) {
        this.o = ppcVar;
        Uri uriA = ppcVar.a();
        wk wkVar = ppcVar.a;
        ((nl) this.b).setSessionInfo(new ml(wkVar.d, wkVar.e, uriA != null ? uriA.toString() : null));
    }

    @Override // defpackage.p0c
    public void o1(Object obj, k77 k77Var, Object obj2) {
        switch (this.a) {
            case 0:
                Object obj3 = this.o;
                this.o = obj2;
                ((fw) this.c).k.c((og6) obj2);
                break;
            default:
                Object obj4 = this.o;
                this.o = obj2;
                ((jh6) this.c).c.getClass();
                break;
        }
    }

    public ew() {
        this.a = 1;
        this.b = new ydc(5);
    }

    public ew(eje ejeVar) {
        this.a = 3;
        this.b = ejeVar;
        this.o = new zz5(0, 0L);
    }
}
