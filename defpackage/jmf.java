package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class jmf extends l5e implements m26 {
    public /* synthetic */ String X;
    public /* synthetic */ boolean Y;
    public /* synthetic */ lmf Z;

    @Override // defpackage.m26
    public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        jmf jmfVar = new jmf(4, (Continuation) obj4);
        jmfVar.X = (String) obj;
        jmfVar.Y = zBooleanValue;
        jmfVar.Z = (lmf) obj3;
        return jmfVar.o(jue.a);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        return new pmf(this.X, this.Y, this.Z);
    }
}
