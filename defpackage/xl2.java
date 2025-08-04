package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xl2 extends er3 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ ns7 Z;
    public boolean o;
    public int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xl2(ns7 ns7Var, Continuation continuation) {
        super(continuation);
        this.Z = ns7Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Y = obj;
        this.w0 |= Integer.MIN_VALUE;
        return this.Z.a(0L, 0, null, null, false, this);
    }
}
