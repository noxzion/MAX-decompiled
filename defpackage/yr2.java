package defpackage;

import java.util.Collections;
import java.util.List;
import kotlin.coroutines.Continuation;
import one.me.chats.search.ChatsListSearchScreen;

/* loaded from: classes.dex */
public final class yr2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatsListSearchScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yr2(Continuation continuation, ChatsListSearchScreen chatsListSearchScreen) {
        super(2, continuation);
        this.Y = chatsListSearchScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        yr2 yr2Var = (yr2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        yr2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        yr2 yr2Var = new yr2(continuation, this.Y);
        yr2Var.X = obj;
        return yr2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        js2 js2Var = (js2) this.X;
        ChatsListSearchScreen chatsListSearchScreen = this.Y;
        k77[] k77VarArr = ChatsListSearchScreen.N0;
        chatsListSearchScreen.getClass();
        String name = ChatsListSearchScreen.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, "updateState " + js2Var, null);
        }
        int iOrdinal = js2Var.a.ordinal();
        hw4 hw4Var = hw4.a;
        if (iOrdinal == 0) {
            chatsListSearchScreen.l0();
            chatsListSearchScreen.E0.E(hw4Var);
            chatsListSearchScreen.G0.E(hw4Var);
            chatsListSearchScreen.F0.E(Collections.singletonList(rj7.a));
        } else if (iOrdinal != 2) {
            mnc mncVar = mnc.CHATS_LIST_SEARCH_RESULT;
            if (iOrdinal == 3) {
                List list = js2Var.d;
                boolean z = js2Var.e;
                chatsListSearchScreen.F0.E(hw4Var);
                chatsListSearchScreen.l0();
                chatsListSearchScreen.G0.E(hw4Var);
                chatsListSearchScreen.E0.F(list, new t50(z, chatsListSearchScreen, 8));
                xg9.g((xg9) chatsListSearchScreen.b.getValue(), mncVar);
            } else if (iOrdinal == 4) {
                chatsListSearchScreen.F0.E(hw4Var);
                chatsListSearchScreen.l0();
                chatsListSearchScreen.E0.E(hw4Var);
                chatsListSearchScreen.G0.F(Collections.singletonList(ow4.a), new ds1(10, chatsListSearchScreen));
                xg9.g((xg9) chatsListSearchScreen.b.getValue(), mncVar);
            }
        } else {
            dp6 dp6Var = js2Var.c;
            boolean z2 = js2Var.e;
            chatsListSearchScreen.F0.E(hw4Var);
            chatsListSearchScreen.E0.E(hw4Var);
            chatsListSearchScreen.G0.E(hw4Var);
            String name2 = ChatsListSearchScreen.class.getName();
            fn6 fn6Var2 = udd.e;
            if (fn6Var2 != null && fn6Var2.c()) {
                fn6Var2.d(tn7.X, name2, "idleSearchData.recentContacts = ".concat(o23.c0(dp6Var.a, null, null, null, null, 63)), null);
            }
            chatsListSearchScreen.z0.F(Collections.singletonList(dp6Var.a), new vr2(z2, chatsListSearchScreen, dp6Var));
            xg9.g((xg9) chatsListSearchScreen.b.getValue(), mnc.CHATS_LIST_SEARCH_INITIAL);
        }
        return jue.a;
    }
}
