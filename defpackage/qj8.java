package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qj8 extends er3 {
    public /* synthetic */ Object X;
    public final /* synthetic */ uj8 Y;
    public int Z;
    public List o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qj8(uj8 uj8Var, Continuation continuation) {
        super(continuation);
        this.Y = uj8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.X = obj;
        this.Z |= Integer.MIN_VALUE;
        return uj8.q(null, this.Y, null, this);
    }
}
