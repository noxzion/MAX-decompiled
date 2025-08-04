package defpackage;

import kotlin.coroutines.Continuation;
import one.me.startconversation.chattitleicon.ChatTitleIconScreen;

/* loaded from: classes2.dex */
public final class uo2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatTitleIconScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uo2(Continuation continuation, ChatTitleIconScreen chatTitleIconScreen) {
        super(2, continuation);
        this.Y = chatTitleIconScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        uo2 uo2Var = (uo2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        uo2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        uo2 uo2Var = new uo2(continuation, this.Y);
        uo2Var.X = obj;
        return uo2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String str;
        wx3.H(obj);
        zo2 zo2Var = (zo2) this.X;
        String str2 = zo2Var.b;
        if (str2 == null || h0e.c0(str2)) {
            str = zo2Var.a;
            if (str == null || h0e.c0(str)) {
                str = null;
            }
        } else {
            str = zo2Var.b;
        }
        mz9 mz9VarM0 = ChatTitleIconScreen.m0(this.Y);
        mz9VarM0.setAvatarUrl(str);
        mz9VarM0.setCloseBadgeVisibility(!(str == null || str.length() == 0));
        return jue.a;
    }
}
