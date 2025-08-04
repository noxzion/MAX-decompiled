package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class pe7 extends l5e implements i26 {
    public final /* synthetic */ long X;
    public final /* synthetic */ ef7 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe7(long j, ef7 ef7Var, long j2, long j3, Continuation continuation) {
        super(2, continuation);
        this.X = j;
        this.Y = ef7Var;
        this.Z = j2;
        this.w0 = j3;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((pe7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new pe7(this.X, this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        long j = this.X;
        ef7 ef7Var = this.Y;
        long j2 = this.Z;
        if (j > 0) {
            return ((to8) ef7Var.c.getValue()).q(j2);
        }
        if (j2 > 0) {
            return ((to8) ef7Var.c.getValue()).j(this.w0, j2);
        }
        return null;
    }
}
