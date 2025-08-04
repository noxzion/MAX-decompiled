package defpackage;

import android.os.Parcelable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.login.inputname.InputNameScreen;
import one.me.login.neuroavatars.NeuroAvatarsScreen;

/* loaded from: classes2.dex */
public final class px6 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ InputNameScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public px6(Continuation continuation, InputNameScreen inputNameScreen) {
        super(2, continuation);
        this.Y = inputNameScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        px6 px6Var = (px6) n((kx6) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        px6Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        px6 px6Var = new px6(continuation, this.Y);
        px6Var.X = obj;
        return px6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        kx6 kx6Var = (kx6) this.X;
        if (!(kx6Var instanceof kx6)) {
            throw new NoWhenBranchMatchedException();
        }
        InputNameScreen inputNameScreen = this.Y;
        bm3.p(inputNameScreen);
        k77[] k77VarArr = InputNameScreen.F0;
        sz6 sz6Var = (sz6) inputNameScreen.w0.getValue();
        z7c z7cVar = kx6Var.b;
        Object objE = ek8.E(inputNameScreen.getArgs(), "screen:input_name:avatars", y2b.class);
        if (objE == null) {
            throw new IllegalArgumentException(wn6.i("No value passed for key screen:input_name:avatars of type ", y2b.class.getSimpleName(), " in bundle").toString());
        }
        sz6Var.getClass();
        sz6Var.a(n06.f(new NeuroAvatarsScreen(z7cVar, (y2b) ((Parcelable) objE)), null, null), "InputNameScreen");
        return jue.a;
    }
}
