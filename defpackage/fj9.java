package defpackage;

import kotlin.coroutines.Continuation;
import one.me.login.neuroavatars.NeuroAvatarsScreen;
import one.me.sdk.uikit.common.button.OneMeButton;

/* loaded from: classes2.dex */
public final class fj9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ NeuroAvatarsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fj9(Continuation continuation, NeuroAvatarsScreen neuroAvatarsScreen) {
        super(2, continuation);
        this.Y = neuroAvatarsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        fj9 fj9Var = (fj9) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        fj9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        fj9 fj9Var = new fj9(continuation, this.Y);
        fj9Var.X = obj;
        return fj9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        Object obj2 = this.X;
        boolean z = obj2 instanceof qo7;
        NeuroAvatarsScreen neuroAvatarsScreen = this.Y;
        if (z) {
            mge mgeVar = ((qo7) obj2).c;
            neuroAvatarsScreen.a.getClass();
            CharSequence charSequenceA = mgeVar.a(neuroAvatarsScreen.getContext());
            if (charSequenceA != null) {
                hba hbaVar = new hba(neuroAvatarsScreen);
                hbaVar.i(charSequenceA);
                hbaVar.b(null);
                hbaVar.e(1);
                hbaVar.j();
            }
        } else if (obj2 instanceof ro7) {
            ro7 ro7Var = (ro7) obj2;
            int i = ro7Var.e;
            k77[] k77VarArr = NeuroAvatarsScreen.Q0;
            if (neuroAvatarsScreen.n0() != null) {
                ((c70) neuroAvatarsScreen.o.getValue()).a(new b70(i));
            }
            neuroAvatarsScreen.a.getClass();
            CharSequence charSequenceA2 = ro7Var.c.a(neuroAvatarsScreen.getContext());
            if (charSequenceA2 != null) {
                mge mgeVar2 = ro7Var.d;
                CharSequence charSequenceA3 = mgeVar2 != null ? mgeVar2.a(neuroAvatarsScreen.getContext()) : null;
                hba hbaVar2 = new hba(neuroAvatarsScreen);
                hbaVar2.i(charSequenceA2);
                hbaVar2.b(charSequenceA3);
                hbaVar2.e(1);
                hbaVar2.j();
            }
        }
        k77[] k77VarArr2 = NeuroAvatarsScreen.Q0;
        neuroAvatarsScreen.getClass();
        OneMeButton oneMeButton = (OneMeButton) neuroAvatarsScreen.A0.T0(neuroAvatarsScreen, NeuroAvatarsScreen.Q0[7]);
        oneMeButton.setProgressEnabled(false);
        oneMeButton.setClickable(true);
        return jue.a;
    }
}
