package defpackage;

import android.animation.AnimatorSet;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;

/* loaded from: classes2.dex */
public final class n4c extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ RecordControlsWidget Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4c(Continuation continuation, RecordControlsWidget recordControlsWidget) {
        super(2, continuation);
        this.Z = recordControlsWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((n4c) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        n4c n4cVar = new n4c(continuation, this.Z);
        n4cVar.Y = obj;
        return n4cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            ou3Var = (ou3) this.Y;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ou3Var = (ou3) this.Y;
            wx3.H(obj);
        }
        while (n1g.A(ou3Var)) {
            k77[] k77VarArr = RecordControlsWidget.m1;
            RecordControlsWidget recordControlsWidget = this.Z;
            int iA = recordControlsWidget.L0().v().a();
            recordControlsWidget.r0().clearAnimation();
            float f = ((iA * 1.45f) / 32768) + 1;
            float f2 = f <= 1.45f ? f : 1.45f;
            lg7 lg7VarM = z3d.M(recordControlsWidget.r0(), recordControlsWidget.c1, f2, 100L, 0L);
            AnimatorSet animatorSet = new AnimatorSet();
            recordControlsWidget.g1 = animatorSet;
            animatorSet.setInterpolator((p85) recordControlsWidget.X0.getValue());
            AnimatorSet animatorSet2 = recordControlsWidget.g1;
            if (animatorSet2 != null) {
                animatorSet2.playTogether(lg7VarM);
            }
            AnimatorSet animatorSet3 = recordControlsWidget.g1;
            if (animatorSet3 != null) {
                animatorSet3.start();
            }
            recordControlsWidget.c1 = f2;
            this.Y = ou3Var;
            this.X = 1;
            if (ek8.q(100L, this) == pu3Var) {
                return pu3Var;
            }
        }
        return jue.a;
    }
}
