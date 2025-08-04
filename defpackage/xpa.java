package defpackage;

import kotlin.coroutines.Continuation;
import one.me.startconversation.chat.PickChatMembers;

/* loaded from: classes2.dex */
public final class xpa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ PickChatMembers Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xpa(Continuation continuation, PickChatMembers pickChatMembers) {
        super(2, continuation);
        this.Y = pickChatMembers;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        xpa xpaVar = (xpa) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xpaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xpa xpaVar = new xpa(continuation, this.Y);
        xpaVar.X = obj;
        return xpaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        if (((Boolean) this.X).booleanValue()) {
            k77[] k77VarArr = PickChatMembers.B0;
            PickChatMembers pickChatMembers = this.Y;
            ((qna) pickChatMembers.y0.getValue()).e(new jrf(pickChatMembers, 1));
        }
        return jue.a;
    }
}
