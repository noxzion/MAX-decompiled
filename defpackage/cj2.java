package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cj2 extends er3 {
    public /* synthetic */ Object A0;
    public final /* synthetic */ fj2 B0;
    public int C0;
    public ui2 X;
    public ui2 Y;
    public pj5 Z;
    public fj2 o;
    public LinkedHashMap w0;
    public Iterator x0;
    public si2 y0;
    public long z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj2(fj2 fj2Var, Continuation continuation) {
        super(continuation);
        this.B0 = fj2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.A0 = obj;
        this.C0 |= Integer.MIN_VALUE;
        return this.B0.f(null, null, null, null, this);
    }
}
