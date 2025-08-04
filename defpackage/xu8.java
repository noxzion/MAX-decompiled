package defpackage;

import android.view.View;
import kotlin.coroutines.Continuation;
import one.me.sdk.messagewrite.MessageWriteWidget;

/* loaded from: classes2.dex */
public final class xu8 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessageWriteWidget Y;
    public final /* synthetic */ View Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu8(Continuation continuation, MessageWriteWidget messageWriteWidget, View view) {
        super(2, continuation);
        this.Y = messageWriteWidget;
        this.Z = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        xu8 xu8Var = (xu8) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xu8Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xu8 xu8Var = new xu8(continuation, this.Y, this.Z);
        xu8Var.X = obj;
        return xu8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        mge mgeVar = (mge) this.X;
        k77[] k77VarArr = MessageWriteWidget.J0;
        this.Y.p0().setInputHint(mgeVar.a(this.Z.getContext()));
        return jue.a;
    }
}
