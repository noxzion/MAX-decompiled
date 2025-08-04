package defpackage;

/* loaded from: classes.dex */
public final class v9 implements y4b {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ v9(y4b y4bVar, int i) {
        this.a = i;
        this.b = y4bVar;
    }

    @Override // defpackage.y4b
    public final void a(ah0 ah0Var, z4b z4bVar) {
        switch (this.a) {
            case 0:
                ((y4b) this.b).a(new u9(ah0Var, 0), z4bVar);
                break;
            case 1:
                ((y4b) this.b).a(new u9(ah0Var, 2), z4bVar);
                break;
            case 2:
                ((y4b) this.b).a(new u9(ah0Var, 3), z4bVar);
                break;
            default:
                if (((ji0) z4bVar).a.i != null) {
                    if (!c(0, ah0Var, z4bVar)) {
                        ah0Var.g(1, null);
                        break;
                    }
                } else {
                    ah0Var.g(1, null);
                    break;
                }
                break;
        }
    }

    public boolean c(int i, ah0 ah0Var, z4b z4bVar) {
        wie[] wieVarArr;
        hbc hbcVar = ((ji0) z4bVar).a.i;
        while (true) {
            wieVarArr = (wie[]) this.b;
            if (i >= wieVarArr.length) {
                i = -1;
                break;
            }
            if (wieVarArr[i].b(hbcVar)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            return false;
        }
        wieVarArr[i].a(new vie(this, ah0Var, z4bVar, i), z4bVar);
        return true;
    }

    public v9(wie[] wieVarArr) {
        this.a = 3;
        wie[] wieVarArr2 = wieVarArr;
        this.b = wieVarArr2;
        ez3.m(0, wieVarArr2.length);
    }
}
