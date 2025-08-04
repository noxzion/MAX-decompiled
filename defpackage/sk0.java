package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class sk0 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ vk0 Y;
    public int Z;
    public Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sk0(vk0 vk0Var, Continuation continuation) {
        super(continuation);
        this.Y = vk0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return vk0.f(this.Y, null, 0L, this);
    }
}
