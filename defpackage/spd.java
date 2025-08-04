package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.startconversation.StartConversationScreen;

/* loaded from: classes2.dex */
public final class spd extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ StartConversationScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public spd(StartConversationScreen startConversationScreen, Continuation continuation) {
        super(2, continuation);
        this.Y = startConversationScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((spd) n((List) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        spd spdVar = new spd(this.Y, continuation);
        spdVar.X = obj;
        return spdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = (List) this.X;
        k77[] k77VarArr = StartConversationScreen.L0;
        StartConversationScreen startConversationScreen = this.Y;
        CharSequence charSequenceL0 = startConversationScreen.l0();
        boolean z = !(charSequenceL0 == null || charSequenceL0.length() == 0);
        jue jueVar = jue.a;
        if (z) {
            return jueVar;
        }
        startConversationScreen.B0.E(list);
        return jueVar;
    }
}
