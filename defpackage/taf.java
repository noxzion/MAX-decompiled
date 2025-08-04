package defpackage;

import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;

/* loaded from: classes2.dex */
public abstract class taf {
    public final ContextScope a;

    public taf() {
        n3e n3eVarC = x87.c();
        ha4 ha4Var = oi4.a;
        this.a = n1g.a(n3eVarC.plus(MainDispatcherLoader.dispatcher.getImmediate()));
    }

    public static qod n(taf tafVar, hu3 hu3Var, ru3 ru3Var, i26 i26Var, int i) {
        if ((i & 1) != 0) {
            hu3Var = bw4.a;
        }
        if ((i & 2) != 0) {
            ru3Var = ru3.a;
        }
        return xs7.D(tafVar.a, hu3Var, ru3Var, i26Var);
    }

    public static void o(l05 l05Var, Object obj) {
        l05Var.b.g(obj);
    }

    public void p() {
    }
}
