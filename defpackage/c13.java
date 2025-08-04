package defpackage;

/* loaded from: classes.dex */
public final class c13 extends g0 {
    public final d4d h;
    public final sac i;
    public final /* synthetic */ int j;

    public c13(y4b y4bVar, d4d d4dVar, wz6 wz6Var, int i) {
        this.j = i;
        this.h = d4dVar;
        this.i = wz6Var;
        n06.s();
        this.a = d4dVar.Y;
        n06.s();
        wz6Var.c(d4dVar);
        n06.s();
        y4bVar.a(new g3(0, this), d4dVar);
    }

    @Override // defpackage.g0
    public final boolean a() {
        if (!super.a()) {
            return false;
        }
        if (h()) {
            return true;
        }
        sac sacVar = this.i;
        d4d d4dVar = this.h;
        sacVar.h(d4dVar);
        d4dVar.e();
        return true;
    }

    @Override // defpackage.g0
    public void b(Object obj) {
        switch (this.j) {
            case 0:
                e13.S((e13) obj);
                break;
        }
    }

    @Override // defpackage.g0
    public Object e() {
        switch (this.j) {
            case 0:
                return e13.o((e13) super.e());
            default:
                return super.e();
        }
    }

    public void o(Object obj, int i, z4b z4bVar) {
        switch (this.j) {
            case 0:
                p(e13.o((e13) obj), i, z4bVar);
                break;
            default:
                p(obj, i, z4bVar);
                break;
        }
    }

    public final void p(Object obj, int i, z4b z4bVar) {
        boolean zA = ah0.a(i);
        if (l(obj, zA, ((ji0) z4bVar).Y) && zA) {
            this.i.g(this.h);
        }
    }
}
