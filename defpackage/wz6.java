package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class wz6 implements sac, c5b {
    public final tac a;
    public final c5b b;
    public final tac c;
    public final sac d;

    public wz6(xw5 xw5Var, sac sacVar) {
        this.a = xw5Var;
        this.b = sacVar;
        this.c = xw5Var;
        this.d = sacVar;
    }

    @Override // defpackage.c5b
    public final void a(z4b z4bVar, String str, Map map) {
        tac tacVar = this.a;
        if (tacVar != null) {
            tacVar.i(((ji0) z4bVar).b, str, map);
        }
        c5b c5bVar = this.b;
        if (c5bVar != null) {
            c5bVar.a(z4bVar, str, map);
        }
    }

    @Override // defpackage.c5b
    public final void b(z4b z4bVar) {
        tac tacVar = this.a;
        if (tacVar != null) {
            tacVar.g(((ji0) z4bVar).b);
        }
        c5b c5bVar = this.b;
        if (c5bVar != null) {
            c5bVar.b(z4bVar);
        }
    }

    @Override // defpackage.sac
    public final void c(z4b z4bVar) {
        tac tacVar = this.c;
        if (tacVar != null) {
            ji0 ji0Var = (ji0) z4bVar;
            boolean zG = ji0Var.g();
            tacVar.b(ji0Var.a, ji0Var.o, ji0Var.b, zG);
        }
        sac sacVar = this.d;
        if (sacVar != null) {
            sacVar.c(z4bVar);
        }
    }

    @Override // defpackage.c5b
    public final void d(z4b z4bVar, String str, Throwable th, Map map) {
        tac tacVar = this.a;
        if (tacVar != null) {
            tacVar.j(((ji0) z4bVar).b, str, th, map);
        }
        c5b c5bVar = this.b;
        if (c5bVar != null) {
            c5bVar.d(z4bVar, str, th, map);
        }
    }

    @Override // defpackage.c5b
    public final void e(z4b z4bVar, String str, boolean z) {
        tac tacVar = this.a;
        if (tacVar != null) {
            tacVar.f(((ji0) z4bVar).b, str, z);
        }
        c5b c5bVar = this.b;
        if (c5bVar != null) {
            c5bVar.e(z4bVar, str, z);
        }
    }

    @Override // defpackage.sac
    public final void f(z4b z4bVar, Throwable th) {
        tac tacVar = this.c;
        if (tacVar != null) {
            ji0 ji0Var = (ji0) z4bVar;
            tacVar.c(ji0Var.a, ji0Var.b, th, ji0Var.g());
        }
        sac sacVar = this.d;
        if (sacVar != null) {
            sacVar.f(z4bVar, th);
        }
    }

    @Override // defpackage.sac
    public final void g(z4b z4bVar) {
        tac tacVar = this.c;
        if (tacVar != null) {
            ji0 ji0Var = (ji0) z4bVar;
            tacVar.a(ji0Var.a, ji0Var.b, ji0Var.g());
        }
        sac sacVar = this.d;
        if (sacVar != null) {
            sacVar.g(z4bVar);
        }
    }

    @Override // defpackage.sac
    public final void h(z4b z4bVar) {
        tac tacVar = this.c;
        if (tacVar != null) {
            tacVar.k(((ji0) z4bVar).b);
        }
        sac sacVar = this.d;
        if (sacVar != null) {
            sacVar.h(z4bVar);
        }
    }

    @Override // defpackage.c5b
    public final boolean i(z4b z4bVar, String str) {
        tac tacVar = this.a;
        Boolean boolValueOf = tacVar != null ? Boolean.valueOf(tacVar.h(((ji0) z4bVar).b)) : null;
        if (!hhd.f(boolValueOf, Boolean.TRUE)) {
            c5b c5bVar = this.b;
            boolValueOf = c5bVar != null ? Boolean.valueOf(c5bVar.i(z4bVar, str)) : null;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // defpackage.c5b
    public final void j(z4b z4bVar, String str) {
        tac tacVar = this.a;
        if (tacVar != null) {
            tacVar.d(((ji0) z4bVar).b, str);
        }
        c5b c5bVar = this.b;
        if (c5bVar != null) {
            c5bVar.j(z4bVar, str);
        }
    }

    @Override // defpackage.c5b
    public final void k(z4b z4bVar, String str) {
        tac tacVar = this.a;
        if (tacVar != null) {
            tacVar.e(((ji0) z4bVar).b, str);
        }
        c5b c5bVar = this.b;
        if (c5bVar != null) {
            c5bVar.k(z4bVar, str);
        }
    }
}
