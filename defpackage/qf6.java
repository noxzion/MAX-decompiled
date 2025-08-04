package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class qf6 extends ff3 {
    public ff3[] q0 = new ff3[4];
    public int r0 = 0;

    public final void R(int i, krf krfVar, ArrayList arrayList) {
        for (int i2 = 0; i2 < this.r0; i2++) {
            ff3 ff3Var = this.q0[i2];
            ArrayList arrayList2 = krfVar.a;
            if (!arrayList2.contains(ff3Var)) {
                arrayList2.add(ff3Var);
            }
        }
        for (int i3 = 0; i3 < this.r0; i3++) {
            r1g.i(this.q0[i3], i, arrayList, krfVar);
        }
    }

    public void S() {
    }
}
