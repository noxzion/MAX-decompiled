package defpackage;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.coroutines.Continuation;
import one.me.chats.list.ChatsListWidget;

/* loaded from: classes.dex */
public final class mu2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatsListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu2(Continuation continuation, ChatsListWidget chatsListWidget) {
        super(2, continuation);
        this.Y = chatsListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        mu2 mu2Var = (mu2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        mu2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        mu2 mu2Var = new mu2(continuation, this.Y);
        mu2Var.X = obj;
        return mu2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        if (sg9Var instanceof gfa) {
            zu2 zu2Var = zu2.c;
            long jLongValue = ((Number) ((gfa) sg9Var).a).longValue();
            zu2Var.P1().b(":settings/folder/by-chat?id=" + jLongValue, null);
        } else if (sg9Var instanceof s69) {
            zu2.c.P1().b(us8.j(((Number) ((s69) sg9Var).a).longValue(), ":profile/change-owner?chat_id=", "&leave_chat=true"), null);
        } else if (sg9Var instanceof a34) {
            zu2.c.R1((a34) sg9Var);
        } else {
            boolean z = sg9Var instanceof efa;
            ChatsListWidget chatsListWidget = this.Y;
            if (z) {
                Context context = chatsListWidget.getContext();
                Uri uri = (Uri) ((efa) sg9Var).a;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.addCategory("android.intent.category.BROWSABLE");
                intent.setData(uri);
                try {
                    context.startActivity(intent);
                } catch (ActivityNotFoundException e) {
                    e.getMessage();
                    uri.toString();
                }
            } else if (sg9Var instanceof vz6) {
                zu2.c.P1().c(((k34) ((vz6) sg9Var).a).a, null);
            } else if (sg9Var instanceof x17) {
                k77[] k77VarArr = ChatsListWidget.O0;
                ((ak3) chatsListWidget.B0.getValue()).a(chatsListWidget.requireActivity());
            }
        }
        return jue.a;
    }
}
