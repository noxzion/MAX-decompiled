package defpackage;

import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ny0 extends er3 {
    public long A0;
    public /* synthetic */ Object B0;
    public final /* synthetic */ py0 C0;
    public int D0;
    public bs X;
    public mc9 Y;
    public Object Z;
    public py0 o;
    public Object w0;
    public Object x0;
    public Iterator y0;
    public yr z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny0(py0 py0Var, Continuation continuation) {
        super(continuation);
        this.C0 = py0Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.B0 = obj;
        this.D0 |= Integer.MIN_VALUE;
        return py0.b(this.C0, null, this);
    }
}
