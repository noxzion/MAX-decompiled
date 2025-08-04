package defpackage;

import kotlin.coroutines.Continuation;
import one.me.keyboardmedia.emoji.KeyboardEmojiWidget;

/* loaded from: classes.dex */
public final class u77 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ KeyboardEmojiWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u77(KeyboardEmojiWidget keyboardEmojiWidget, Continuation continuation) {
        super(2, continuation);
        this.Y = keyboardEmojiWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        u77 u77Var = (u77) n((rv4) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        u77Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        u77 u77Var = new u77(this.Y, continuation);
        u77Var.X = obj;
        return u77Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        rv4 rv4Var = (rv4) this.X;
        KeyboardEmojiWidget keyboardEmojiWidget = this.Y;
        keyboardEmojiWidget.Y.E(rv4Var.a);
        keyboardEmojiWidget.X.E(rv4Var.b);
        return jue.a;
    }
}
