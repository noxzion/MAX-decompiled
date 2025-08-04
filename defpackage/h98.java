package defpackage;

import kotlin.coroutines.Continuation;
import one.me.mediapicker.MediaPickerScreen;

/* loaded from: classes2.dex */
public final class h98 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaPickerScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h98(Continuation continuation, MediaPickerScreen mediaPickerScreen) {
        super(2, continuation);
        this.Y = mediaPickerScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        h98 h98Var = (h98) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        h98Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        h98 h98Var = new h98(continuation, this.Y);
        h98Var.X = obj;
        return h98Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        e56 e56Var = (e56) this.X;
        if (e56Var instanceof a56) {
            k77[] k77VarArr = MediaPickerScreen.F0;
            n98 n98Var = (n98) this.Y.w0.getValue();
            taf.n(n98Var, ((n3a) ((pae) n98Var.X.getValue())).b(), null, new l98(n98Var, ((a56) e56Var).c, null), 2);
        }
        return jue.a;
    }
}
