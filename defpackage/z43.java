package defpackage;

import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class z43 extends er3 {
    public zb9 X;
    public LinkedHashSet Y;
    public Iterator Z;
    public a53 o;
    public /* synthetic */ Object w0;
    public final /* synthetic */ a53 x0;
    public int y0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z43(a53 a53Var, Continuation continuation) {
        super(continuation);
        this.x0 = a53Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.w0 = obj;
        this.y0 |= Integer.MIN_VALUE;
        return this.x0.c(null, this);
    }
}
