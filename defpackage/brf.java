package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class brf extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ acc Y;
    public int Z;
    public acc o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public brf(acc accVar, Continuation continuation) {
        super(continuation);
        this.Y = accVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.a(this);
    }
}
