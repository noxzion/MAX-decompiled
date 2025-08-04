package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class h29 {
    public final t97 a;
    public final t97 b;
    public final t97 c;
    public final t97 d;
    public final t97 e;

    public h29(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = t97Var3;
        this.d = t97Var4;
        this.e = t97Var5;
    }

    public static /* synthetic */ Object b(h29 h29Var, long j, CharSequence charSequence, Long l, jv5 jv5Var, Continuation continuation, int i) {
        if ((i & 8) != 0) {
            jv5Var = null;
        }
        return h29Var.a(j, charSequence, l, jv5Var, false, continuation);
    }

    public final Object a(long j, CharSequence charSequence, Long l, jv5 jv5Var, boolean z, Continuation continuation) throws Throwable {
        Object objU = xs7.U(((n3a) ((pae) this.a.getValue())).b(), new g29(this, j, charSequence, l, z, jv5Var, null), continuation);
        return objU == pu3.a ? objU : jue.a;
    }
}
