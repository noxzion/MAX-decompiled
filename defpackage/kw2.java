package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chats.tab.ChatsTabWidget;

/* loaded from: classes.dex */
public final class kw2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatsTabWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw2(Continuation continuation, ChatsTabWidget chatsTabWidget) {
        super(2, continuation);
        this.Y = chatsTabWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kw2 kw2Var = (kw2) n((we6) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kw2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kw2 kw2Var = new kw2(continuation, this.Y);
        kw2Var.X = obj;
        return kw2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        we6 we6Var = (we6) this.X;
        ChatsTabWidget chatsTabWidget = this.Y;
        k77[] k77VarArr = ChatsTabWidget.F0;
        String name = ChatsTabWidget.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null) {
            chatsTabWidget.getClass();
            if (fn6Var.c()) {
                fn6Var.d(tn7.X, name, "handleHeaderStateUpdate: state=" + we6Var, null);
            }
        }
        ire.b(chatsTabWidget.n0());
        i80 i80Var = new i80();
        i80Var.W(0);
        ire.a(chatsTabWidget.n0(), i80Var);
        nea neaVarN0 = chatsTabWidget.n0();
        CharSequence charSequenceA = we6Var.a.a(chatsTabWidget.getContext());
        if (charSequenceA == null) {
            charSequenceA = "";
        }
        neaVarN0.setTitle(charSequenceA);
        nea neaVarN02 = chatsTabWidget.n0();
        mge mgeVar = we6Var.b;
        neaVarN02.setSubtitle(mgeVar != null ? mgeVar.a(chatsTabWidget.getContext()) : null);
        chatsTabWidget.n0().setTextShimmerEnabled(we6Var.b != null);
        return jue.a;
    }
}
