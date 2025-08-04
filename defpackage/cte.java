package defpackage;

import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class cte implements g1e {
    public static final cte b = new cte();
    public final List a;

    public cte(tw3 tw3Var) {
        this.a = Collections.singletonList(tw3Var);
    }

    @Override // defpackage.g1e
    public final int h(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // defpackage.g1e
    public final long k(int i) {
        swb.e(i == 0);
        return 0L;
    }

    @Override // defpackage.g1e
    public final List q(long j) {
        return j >= 0 ? this.a : Collections.emptyList();
    }

    @Override // defpackage.g1e
    public final int u() {
        return 1;
    }

    public cte() {
        this.a = Collections.emptyList();
    }
}
