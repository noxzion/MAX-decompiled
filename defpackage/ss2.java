package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ss2 extends er3 {
    public Iterator A0;
    public Collection B0;
    public int X;
    public qs2 Y;
    public final /* synthetic */ qs2 Z;
    public /* synthetic */ Object o;
    public rj5 w0;
    public List x0;
    public List y0;
    public Collection z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ss2(qs2 qs2Var, Continuation continuation) {
        super(continuation);
        this.Z = qs2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
