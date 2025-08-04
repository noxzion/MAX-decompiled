package defpackage;

import java.util.ArrayList;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class si extends er3 {
    public ArrayList X;
    public ArrayList Y;
    public Map Z;
    public gj o;
    public /* synthetic */ Object w0;
    public final /* synthetic */ gj x0;
    public int y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si(gj gjVar, Continuation continuation) {
        super(continuation);
        this.x0 = gjVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.w0 = obj;
        this.y0 |= Integer.MIN_VALUE;
        return gj.b(this.x0, null, this);
    }
}
