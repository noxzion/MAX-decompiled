package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class tf0 extends l5e implements k26 {
    public /* synthetic */ boolean X;

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        tf0 tf0Var = new tf0(3, (Continuation) obj3);
        tf0Var.X = zBooleanValue;
        return tf0Var.o(jue.a);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return Boolean.valueOf(this.X);
    }
}
