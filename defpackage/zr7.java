package defpackage;

import kotlinx.coroutines.internal.LimitedDispatcherKt;
import kotlinx.coroutines.internal.MainDispatcherLoader;

/* loaded from: classes.dex */
public abstract class zr7 extends ju3 {
    public abstract zr7 getImmediate();

    @Override // defpackage.ju3
    public ju3 limitedParallelism(int i, String str) {
        LimitedDispatcherKt.checkParallelism(i);
        return LimitedDispatcherKt.namedOrThis(this, str);
    }

    @Override // defpackage.ju3
    public String toString() {
        String stringInternalImpl = toStringInternalImpl();
        if (stringInternalImpl != null) {
            return stringInternalImpl;
        }
        return getClass().getSimpleName() + '@' + a24.F(this);
    }

    public final String toStringInternalImpl() {
        zr7 immediate;
        ha4 ha4Var = oi4.a;
        zr7 zr7Var = MainDispatcherLoader.dispatcher;
        if (this == zr7Var) {
            return "Dispatchers.Main";
        }
        try {
            immediate = zr7Var.getImmediate();
        } catch (UnsupportedOperationException unused) {
            immediate = null;
        }
        if (this == immediate) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }
}
