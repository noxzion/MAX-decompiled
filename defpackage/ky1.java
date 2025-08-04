package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class ky1 extends lrf {
    public final ArrayList k;
    public int l;

    public ky1(ff3 ff3Var, int i) {
        ff3 ff3Var2;
        super(ff3Var);
        this.k = new ArrayList();
        this.f = i;
        ff3 ff3Var3 = this.b;
        ff3 ff3VarM = ff3Var3.m(i);
        while (true) {
            ff3 ff3Var4 = ff3VarM;
            ff3Var2 = ff3Var3;
            ff3Var3 = ff3Var4;
            if (ff3Var3 == null) {
                break;
            } else {
                ff3VarM = ff3Var3.m(this.f);
            }
        }
        this.b = ff3Var2;
        int i2 = this.f;
        lrf lrfVar = i2 == 0 ? ff3Var2.d : i2 == 1 ? ff3Var2.e : null;
        ArrayList arrayList = this.k;
        arrayList.add(lrfVar);
        ff3 ff3VarL = ff3Var2.l(this.f);
        while (ff3VarL != null) {
            int i3 = this.f;
            arrayList.add(i3 == 0 ? ff3VarL.d : i3 == 1 ? ff3VarL.e : null);
            ff3VarL = ff3VarL.l(this.f);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            lrf lrfVar2 = (lrf) it.next();
            int i4 = this.f;
            if (i4 == 0) {
                lrfVar2.b.b = this;
            } else if (i4 == 1) {
                lrfVar2.b.c = this;
            }
        }
        if (this.f == 0 && ((gf3) this.b.T).v0 && arrayList.size() > 1) {
            this.b = ((lrf) rf0.e(arrayList, 1)).b;
        }
        this.l = this.f == 0 ? this.b.i0 : this.b.j0;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0153  */
    @Override // defpackage.pe4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(defpackage.pe4 r27) {
        /*
            Method dump skipped, instructions count: 967
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ky1.a(pe4):void");
    }

    @Override // defpackage.lrf
    public final void d() {
        ArrayList arrayList = this.k;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((lrf) it.next()).d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        ff3 ff3Var = ((lrf) arrayList.get(0)).b;
        ff3 ff3Var2 = ((lrf) arrayList.get(size - 1)).b;
        int i = this.f;
        se4 se4Var = this.i;
        se4 se4Var2 = this.h;
        if (i == 0) {
            me3 me3Var = ff3Var.I;
            me3 me3Var2 = ff3Var2.K;
            se4 se4VarI = lrf.i(me3Var, 0);
            int iE = me3Var.e();
            ff3 ff3VarM = m();
            if (ff3VarM != null) {
                iE = ff3VarM.I.e();
            }
            if (se4VarI != null) {
                lrf.b(se4Var2, se4VarI, iE);
            }
            se4 se4VarI2 = lrf.i(me3Var2, 0);
            int iE2 = me3Var2.e();
            ff3 ff3VarN = n();
            if (ff3VarN != null) {
                iE2 = ff3VarN.K.e();
            }
            if (se4VarI2 != null) {
                lrf.b(se4Var, se4VarI2, -iE2);
            }
        } else {
            me3 me3Var3 = ff3Var.J;
            me3 me3Var4 = ff3Var2.L;
            se4 se4VarI3 = lrf.i(me3Var3, 1);
            int iE3 = me3Var3.e();
            ff3 ff3VarM2 = m();
            if (ff3VarM2 != null) {
                iE3 = ff3VarM2.J.e();
            }
            if (se4VarI3 != null) {
                lrf.b(se4Var2, se4VarI3, iE3);
            }
            se4 se4VarI4 = lrf.i(me3Var4, 1);
            int iE4 = me3Var4.e();
            ff3 ff3VarN2 = n();
            if (ff3VarN2 != null) {
                iE4 = ff3VarN2.L.e();
            }
            if (se4VarI4 != null) {
                lrf.b(se4Var, se4VarI4, -iE4);
            }
        }
        se4Var2.a = this;
        se4Var.a = this;
    }

    @Override // defpackage.lrf
    public final void e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return;
            }
            ((lrf) arrayList.get(i)).e();
            i++;
        }
    }

    @Override // defpackage.lrf
    public final void f() {
        this.c = null;
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((lrf) it.next()).f();
        }
    }

    @Override // defpackage.lrf
    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = r4.i.f + ((lrf) arrayList.get(i)).j() + j + r4.h.f;
        }
        return j;
    }

    @Override // defpackage.lrf
    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((lrf) arrayList.get(i)).k()) {
                return false;
            }
        }
        return true;
    }

    public final ff3 m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return null;
            }
            ff3 ff3Var = ((lrf) arrayList.get(i)).b;
            if (ff3Var.g0 != 8) {
                return ff3Var;
            }
            i++;
        }
    }

    public final ff3 n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ff3 ff3Var = ((lrf) arrayList.get(size)).b;
            if (ff3Var.g0 != 8) {
                return ff3Var;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            lrf lrfVar = (lrf) it.next();
            sb.append("<");
            sb.append(lrfVar);
            sb.append("> ");
        }
        return sb.toString();
    }
}
