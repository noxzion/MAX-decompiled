package ru.ok.android.externcalls.sdk;

import defpackage.gx0;
import defpackage.of3;
import defpackage.pf3;

/* loaded from: classes2.dex */
public final /* synthetic */ class b implements of3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ pf3 c;

    public /* synthetic */ b(Object obj, pf3 pf3Var, int i) {
        this.a = i;
        this.b = obj;
        this.c = pf3Var;
    }

    public void a(gx0 gx0Var) {
        ((ConversationImpl) this.b).lambda$performConnect$22(this.c, gx0Var);
    }

    @Override // defpackage.of3
    public void accept(Object obj) throws Throwable {
        switch (this.a) {
            case 0:
                ((ConversationImpl) this.b).lambda$runStartConversation$18(this.c, (Throwable) obj);
                break;
            default:
                ConversationImpl.lambda$removeJoinLink$37((Runnable) this.b, this.c, (Boolean) obj);
                break;
        }
    }
}
