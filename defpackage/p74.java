package defpackage;

import kotlinx.coroutines.internal.MainDispatcherLoader;
import kotlinx.coroutines.internal.MainDispatchersKt;
import kotlinx.coroutines.internal.SystemPropsKt;

/* loaded from: classes.dex */
public abstract class p74 {
    public static final hd4 a;

    /* JADX WARN: Multi-variable type inference failed */
    static {
        hd4 hd4Var;
        if (SystemPropsKt.systemProp("kotlinx.coroutines.main.delay", false)) {
            ha4 ha4Var = oi4.a;
            zr7 zr7Var = MainDispatcherLoader.dispatcher;
            hd4Var = (MainDispatchersKt.isMissing(zr7Var) || !(zr7Var instanceof hd4)) ? o74.w0 : (hd4) zr7Var;
        } else {
            hd4Var = o74.w0;
        }
        a = hd4Var;
    }
}
