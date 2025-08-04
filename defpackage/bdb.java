package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class bdb extends l5e implements i26 {
    public int X;
    public final /* synthetic */ jdb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bdb(jdb jdbVar, Continuation continuation) {
        super(2, continuation);
        this.Y = jdbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((bdb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new bdb(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            jdb jdbVar = this.Y;
            vcb vcbVar = (vcb) jdbVar.D0.getValue();
            this.X = 1;
            if (jdb.q(jdbVar, vcbVar, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
