package defpackage;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class rr0 extends er3 {
    public ArrayList X;
    public long Y;
    public /* synthetic */ Object Z;
    public mw o;
    public final /* synthetic */ mw w0;
    public int x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr0(mw mwVar, Continuation continuation) {
        super(continuation);
        this.w0 = mwVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.Z = obj;
        this.x0 |= Integer.MIN_VALUE;
        return this.w0.f(null, this);
    }
}
