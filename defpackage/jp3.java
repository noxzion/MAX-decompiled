package defpackage;

import java.util.LinkedHashSet;
import java.util.List;

/* loaded from: classes2.dex */
public final class jp3 implements h3e {
    public final di3 a;
    public final pae b;
    public final k2e c;
    public final r7e d;
    public final pb5 e;

    public jp3(n62 n62Var, di3 di3Var, pae paeVar, gsc gscVar, w6a w6aVar, g2b g2bVar, o2b o2bVar) {
        t97 t97Var = mqc.z;
        this.a = di3Var;
        this.b = paeVar;
        this.c = new k2e(n62Var);
        this.d = new r7e(new x2(this));
        this.e = new pb5(gscVar, new f2b(gscVar, w6aVar, false, 9), g2bVar, o2bVar, t97Var, new zx1(24, this));
    }

    @Override // defpackage.h3e
    public final mv9 a(int i, String str) {
        return new mv9(1, new nic(bw4.a, new ip3(this, str, i, null)));
    }

    @Override // defpackage.h3e
    public final List b(LinkedHashSet linkedHashSet) {
        this.c.getClass();
        return this.e.m(linkedHashSet);
    }

    @Override // defpackage.h3e
    public final void clear() {
    }
}
