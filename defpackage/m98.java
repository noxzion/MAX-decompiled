package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m98 extends er3 {
    public int X;
    public rj5 Y;
    public final /* synthetic */ ac Z;
    public /* synthetic */ Object o;
    public boolean w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m98(ac acVar, Continuation continuation) {
        super(continuation);
        this.Z = acVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        this.o = obj;
        this.X |= Integer.MIN_VALUE;
        return this.Z.a(null, this);
    }
}
