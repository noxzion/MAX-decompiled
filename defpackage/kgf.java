package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kgf extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ zgf Y;
    public int Z;
    public fm0 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kgf(zgf zgfVar, Continuation continuation) {
        super(continuation);
        this.Y = zgfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return this.Y.h(null, null, this);
    }
}
