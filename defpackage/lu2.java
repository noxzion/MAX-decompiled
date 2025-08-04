package defpackage;

import android.view.View;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.chats.list.ChatsListWidget;

/* loaded from: classes.dex */
public final class lu2 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ChatsListWidget Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ View w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu2(ChatsListWidget chatsListWidget, long j, View view, Continuation continuation) {
        super(2, continuation);
        this.Y = chatsListWidget;
        this.Z = j;
        this.w0 = view;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((lu2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new lu2(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        long j = this.Z;
        ChatsListWidget chatsListWidget = this.Y;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = ChatsListWidget.O0;
            kl3 kl3Var = (kl3) chatsListWidget.Y.getValue();
            this.X = 1;
            obj = xs7.U(((n3a) kl3Var.c).a(), new dl3(kl3Var, j, null), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        List list = (List) (((List) obj).isEmpty() ? null : obj);
        if (list != null) {
            Long l = new Long(j);
            k77[] k77VarArr2 = ChatsListWidget.O0;
            chatsListWidget.getClass();
            k77 k77Var = ChatsListWidget.O0[1];
            chatsListWidget.o.b(chatsListWidget, l);
            mq3 mq3VarJ = pfa.a(2).e(list).j(this.w0);
            ChatsListWidget.l0(chatsListWidget, mq3VarJ);
            mq3VarJ.build().q(chatsListWidget);
        }
        return jue.a;
    }
}
