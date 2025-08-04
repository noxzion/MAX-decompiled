package defpackage;

/* loaded from: classes.dex */
public final class o73 extends dhd {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public o73(dhd dhdVar, v63 v63Var) {
        this.a = 3;
        this.c = dhdVar;
        this.b = v63Var;
    }

    @Override // defpackage.dhd
    public final void l(zhd zhdVar) {
        switch (this.a) {
            case 0:
                ((v63) this.b).i(new b2b(this, 12, zhdVar));
                break;
            case 1:
                ((ay7) this.b).a(new cy7(zhdVar, (dhd) this.c, 0));
                break;
            case 2:
                ((ay7) this.b).a(new i73(zhdVar, 3, this.c));
                break;
            case 3:
                ((v63) this.b).i(new cy7(zhdVar, (dhd) this.c, 1));
                break;
            case 4:
                ((dhd) this.b).k(new pn1(zhdVar, (j6) this.c));
                break;
            case 5:
                ((dhd) this.b).k(new d4b(this, zhdVar, false, 6));
                break;
            default:
                dhd[] dhdVarArr = (dhd[]) this.b;
                int length = dhdVarArr.length;
                if (length == 1) {
                    dhdVarArr[0].k(new v2b(zhdVar, new mb1(21, this), false, 7));
                    break;
                } else {
                    cjd cjdVar = new cjd(length, (j26) this.c, zhdVar);
                    zhdVar.d(cjdVar);
                    for (int i = 0; i < length && !cjdVar.h(); i++) {
                        dhd dhdVar = dhdVarArr[i];
                        if (dhdVar == null) {
                            cjdVar.a(new NullPointerException("One of the sources is null"), i);
                            break;
                        } else {
                            dhdVar.k(cjdVar.c[i]);
                        }
                    }
                }
        }
    }

    public /* synthetic */ o73(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
