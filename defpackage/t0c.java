package defpackage;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.Symbol;

/* loaded from: classes.dex */
public final class t0c implements zqd, cw1, g36 {
    public final /* synthetic */ zqd a;

    public t0c(zqd zqdVar) {
        this.a = zqdVar;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        return this.a.c(rj5Var, continuation);
    }

    @Override // defpackage.g36
    public final pj5 d(hu3 hu3Var, int i, int i2) {
        Symbol symbol = hrd.a;
        return (((i < 0 || i >= 2) && i != -2) || i2 != 2) ? icd.e(this, hu3Var, i, i2) : this;
    }

    @Override // defpackage.zqd
    public final Object getValue() {
        return this.a.getValue();
    }
}
