package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class eb4 implements tb4, tn1, le8, nf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ eb4(Object obj, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
    }

    @Override // defpackage.nf3, defpackage.of3
    public void accept(Object obj) {
        ((qza) obj).m0((k20) this.c, this.b);
    }

    @Override // defpackage.le8
    public Object h(cd8 cd8Var, ic8 ic8Var, int i) {
        switch (this.a) {
            case 2:
                e8c e8cVarN = ws6.n((l68) this.c);
                boolean z = this.b;
                return cd8Var.q(ic8Var, e8cVarN, z ? -1 : cd8Var.s.p0(), z ? -9223372036854775807L : cd8Var.s.k());
            default:
                boolean z2 = this.b;
                return cd8Var.q(ic8Var, (e8c) ((List) this.c), z2 ? -1 : cd8Var.s.p0(), z2 ? -9223372036854775807L : cd8Var.s.k());
        }
    }

    @Override // defpackage.tb4
    public e8c i(int i, toe toeVar, int[] iArr) {
        ts6 ts6VarI = ws6.i();
        for (int i2 = 0; i2 < toeVar.a; i2++) {
            int i3 = i2;
            ts6VarI.a(new gb4(i, toeVar, i3, (mb4) this.c, iArr[i2], this.b));
        }
        return ts6VarI.j();
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        switch (this.a) {
            case 1:
                bp5 bp5Var = (bp5) this.c;
                bp5Var.getClass();
                bp5Var.b.execute(new vr2(bp5Var, this.b, sn1Var, 1));
                return "enableExternalFlashAeMode";
            default:
                ene eneVar = (ene) this.c;
                eneVar.getClass();
                boolean z = this.b;
                eneVar.d.execute(new vr2(eneVar, sn1Var, z, 5));
                return "enableTorch: " + z;
        }
    }
}
