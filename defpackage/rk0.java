package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rk0 extends er3 {
    public final /* synthetic */ vk0 X;
    public int Y;
    public /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk0(vk0 vk0Var, Continuation continuation) {
        super(continuation);
        this.X = vk0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.Y |= Integer.MIN_VALUE;
        return this.X.g(null, this);
    }
}
