package defpackage;

import kotlin.coroutines.Continuation;
import one.me.android.LibraryUpgradeHelper$FailToClearStatException;

/* loaded from: classes.dex */
public final class jb7 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ga0 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb7(ga0 ga0Var, Continuation continuation) {
        super(2, continuation);
        this.Y = ga0Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((jb7) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jb7(this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        ga0 ga0Var = this.Y;
        try {
            if (i == 0) {
                wx3.H(obj);
                zec zecVar = (zec) ((t97) ga0Var.e).getValue();
                this.X = 1;
                Object objU = xs7.U(((n3a) zecVar.a).b(), new tec(zecVar, null), this);
                if (objU != pu3Var) {
                    objU = jueVar;
                }
                if (objU == pu3Var) {
                    return pu3Var;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
            }
        } catch (Throwable th) {
            udd.s("LibraryUpgradeHelper", "fail to migrate 4", th);
            ((pv3) ((t97) ga0Var.f).getValue()).a("ONEME-14182", new LibraryUpgradeHelper$FailToClearStatException("fail to clear stats", th));
        }
        return jueVar;
    }
}
