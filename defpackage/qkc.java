package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qkc implements zqd {
    public final /* synthetic */ zqd a;

    public qkc(bv2 bv2Var) {
        kv2 kv2Var = ((aw2) bv2Var).b;
        this.a = (zqd) ((ConcurrentHashMap) kv2Var.Z).computeIfAbsent(0L, new di(4, new l(27, kv2Var)));
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        return this.a.c(rj5Var, continuation);
    }

    @Override // defpackage.zqd
    public final Object getValue() {
        return (i22) this.a.getValue();
    }
}
