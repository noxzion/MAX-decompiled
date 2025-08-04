package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.ChatScreen;

/* loaded from: classes.dex */
public final class bl2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bl2(Continuation continuation, ChatScreen chatScreen) {
        super(2, continuation);
        this.Y = chatScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        bl2 bl2Var = (bl2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        bl2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        bl2 bl2Var = new bl2(continuation, this.Y);
        bl2Var.X = obj;
        return bl2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        Drawable drawable = (Drawable) this.X;
        k77[] k77VarArr = ChatScreen.n1;
        ChatScreen chatScreen = this.Y;
        chatScreen.getClass();
        ((View) chatScreen.g1.T0(chatScreen, ChatScreen.n1[20])).setBackground(drawable);
        return jue.a;
    }
}
