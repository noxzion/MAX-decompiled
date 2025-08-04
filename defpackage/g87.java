package defpackage;

import kotlin.coroutines.Continuation;
import one.me.keyboardmedia.stickers.KeyboardStickersWidget;

/* loaded from: classes2.dex */
public final class g87 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ KeyboardStickersWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g87(KeyboardStickersWidget keyboardStickersWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = keyboardStickersWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        g87 g87Var = (g87) n((vxd) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        g87Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        g87 g87Var = new g87(this.Y, continuation);
        g87Var.X = obj;
        return g87Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        vxd vxdVar = (vxd) this.X;
        KeyboardStickersWidget keyboardStickersWidget = this.Y;
        keyboardStickersWidget.Y.E(vxdVar.a);
        keyboardStickersWidget.Z.E(vxdVar.b);
        return jue.a;
    }
}
