package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.MediaBarWidget;

/* loaded from: classes.dex */
public final class s08 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MediaBarWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s08(Continuation continuation, MediaBarWidget mediaBarWidget) {
        super(2, continuation);
        this.Y = mediaBarWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        s08 s08Var = (s08) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        s08Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        s08 s08Var = new s08(continuation, this.Y);
        s08Var.X = obj;
        return s08Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        pkb pkbVar = (pkb) this.X;
        boolean z = pkbVar instanceof mkb;
        MediaBarWidget mediaBarWidget = this.Y;
        if (z) {
            mkb mkbVar = (mkb) pkbVar;
            tk7 tk7Var = mkbVar.a;
            k77[] k77VarArr = MediaBarWidget.h1;
            mediaBarWidget.B0(tk7Var, mkbVar.b, "SELECTED_MEDIA_ALBUM");
        } else if (pkbVar instanceof okb) {
            k77[] k77VarArr2 = MediaBarWidget.h1;
            ((qna) mediaBarWidget.c.getValue()).h(new jrf(mediaBarWidget, 1));
        } else {
            if (!(pkbVar instanceof nkb)) {
                throw new NoWhenBranchMatchedException();
            }
            k77[] k77VarArr3 = MediaBarWidget.h1;
            qna qnaVar = (qna) mediaBarWidget.c.getValue();
            jrf jrfVar = new jrf(mediaBarWidget, 1);
            qnaVar.getClass();
            String[] strArr = qna.h;
            int i = iub.permissions_audio_for_video_request;
            int i2 = baa.a;
            int i3 = baa.g;
            if (qna.i(jrfVar, strArr)) {
                jrfVar.c(strArr, 171, i2, i, i3);
            } else {
                qnaVar.f(jrfVar, strArr, 171);
            }
        }
        return jue.a;
    }
}
