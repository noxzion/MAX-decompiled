package defpackage;

import android.content.ActivityNotFoundException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.login.neuroavatars.NeuroAvatarsScreen;

/* loaded from: classes2.dex */
public final class dj9 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ NeuroAvatarsScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dj9(Continuation continuation, NeuroAvatarsScreen neuroAvatarsScreen) {
        super(2, continuation);
        this.Y = neuroAvatarsScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        dj9 dj9Var = (dj9) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        dj9Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        dj9 dj9Var = new dj9(continuation, this.Y);
        dj9Var.X = obj;
        return dj9Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        ec0 ec0Var = (ec0) this.X;
        boolean zF = hhd.f(ec0Var, bc0.a);
        NeuroAvatarsScreen neuroAvatarsScreen = this.Y;
        if (zF) {
            k77[] k77VarArr = NeuroAvatarsScreen.Q0;
            ((qna) neuroAvatarsScreen.D0.getValue()).g(new jrf(neuroAvatarsScreen, 1));
        } else if (ec0Var instanceof cc0) {
            try {
                neuroAvatarsScreen.startActivityForResult(((cc0) ec0Var).a, 555);
                xg9.g((xg9) neuroAvatarsScreen.E0.getValue(), mnc.AVATAR_PICKER_CAMERA);
            } catch (ActivityNotFoundException unused) {
                udd.s(neuroAvatarsScreen.getClass().getName(), "failed open camera", null);
                neuroAvatarsScreen.q0().b.a();
            }
        } else {
            if (!(ec0Var instanceof dc0)) {
                throw new NoWhenBranchMatchedException();
            }
            neuroAvatarsScreen.startActivityForResult(((dc0) ec0Var).a, 666);
        }
        return jue.a;
    }
}
