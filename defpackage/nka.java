package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class nka extends er3 {
    public Object A0;
    public Object B0;
    public Iterator C0;
    public yr D0;
    public long E0;
    public int X;
    public fka Y;
    public final /* synthetic */ fka Z;
    public /* synthetic */ Object o;
    public rj5 w0;
    public ne1 x0;
    public List y0;
    public bka z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nka(fka fkaVar, Continuation continuation) {
        super(continuation);
        this.Z = fkaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
