package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class uk4 extends er3 {
    public float X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ vk4 Z;
    public Object o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uk4(vk4 vk4Var, Continuation continuation) {
        super(continuation);
        this.Z = vk4Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.c(0.0f, 0L, 0L, this);
    }
}
