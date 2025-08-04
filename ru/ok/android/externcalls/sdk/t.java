package ru.ok.android.externcalls.sdk;

import defpackage.of3;
import defpackage.pf3;
import ru.ok.android.externcalls.sdk.api.CallInfo;
import ru.ok.android.externcalls.sdk.api.ConversationParams;
import ru.ok.android.externcalls.sdk.api.JoinByIdResponse;

/* loaded from: classes2.dex */
public final /* synthetic */ class t implements of3 {
    public final /* synthetic */ pf3 X;
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ ConversationImpl b;
    public final /* synthetic */ pf3 c;
    public final /* synthetic */ ConversationParams o;

    public /* synthetic */ t(ConversationImpl conversationImpl, pf3 pf3Var, ConversationParams conversationParams, pf3 pf3Var2) {
        this.b = conversationImpl;
        this.c = pf3Var;
        this.o = conversationParams;
        this.X = pf3Var2;
    }

    @Override // defpackage.of3
    public final void accept(Object obj) throws Throwable {
        switch (this.a) {
            case 0:
                this.b.lambda$performConfroomJoin$11(this.o, this.c, this.X, (JoinByIdResponse) obj);
                break;
            default:
                this.b.lambda$runStartConversation$17(this.c, this.o, this.X, (CallInfo) obj);
                break;
        }
    }

    public /* synthetic */ t(ConversationImpl conversationImpl, ConversationParams conversationParams, pf3 pf3Var, pf3 pf3Var2) {
        this.b = conversationImpl;
        this.o = conversationParams;
        this.c = pf3Var;
        this.X = pf3Var2;
    }
}
