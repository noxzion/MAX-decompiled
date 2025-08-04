package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class iy6 extends er3 {
    public int X;
    public rj5 Y;
    public final /* synthetic */ t02 Z;
    public /* synthetic */ Object o;
    public Object w0;
    public v3a x0;
    public int y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy6(t02 t02Var, Continuation continuation) {
        super(continuation);
        this.Z = t02Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
