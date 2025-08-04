package defpackage;

import kotlin.coroutines.Continuation;
import one.me.stickerssettings.stickersscreen.StickersScreen;

/* loaded from: classes2.dex */
public final class ovd extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ StickersScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ovd(Continuation continuation, StickersScreen stickersScreen) {
        super(2, continuation);
        this.Y = stickersScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ovd ovdVar = (ovd) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ovdVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ovd ovdVar = new ovd(continuation, this.Y);
        ovdVar.X = obj;
        return ovdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        wxd wxdVar = (wxd) this.X;
        k77[] k77VarArr = StickersScreen.z0;
        StickersScreen stickersScreen = this.Y;
        nea neaVarM0 = stickersScreen.m0();
        CharSequence charSequenceA = wxdVar.a.a(stickersScreen.getContext());
        if (charSequenceA == null) {
            charSequenceA = "";
        }
        neaVarM0.setTitle(charSequenceA);
        String str = wxdVar.b;
        if (str != null) {
            stickersScreen.m0().setSubtitle(str);
        }
        return jue.a;
    }
}
