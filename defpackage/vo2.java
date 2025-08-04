package defpackage;

import android.content.ActivityNotFoundException;
import kotlin.coroutines.Continuation;
import one.me.startconversation.chattitleicon.ChatTitleIconScreen;

/* loaded from: classes2.dex */
public final class vo2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ChatTitleIconScreen Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo2(Continuation continuation, ChatTitleIconScreen chatTitleIconScreen) {
        super(2, continuation);
        this.Y = chatTitleIconScreen;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        vo2 vo2Var = (vo2) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        vo2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vo2 vo2Var = new vo2(continuation, this.Y);
        vo2Var.X = obj;
        return vo2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int i = 1;
        int i2 = 0;
        wx3.H(obj);
        sg9 sg9Var = (sg9) this.X;
        boolean z = sg9Var instanceof ko2;
        ChatTitleIconScreen chatTitleIconScreen = this.Y;
        if (z) {
            bm3.p(chatTitleIconScreen);
            chatTitleIconScreen.startActivityForResult(((ko2) sg9Var).b, 666);
        } else if (sg9Var instanceof oo2) {
            bm3.p(chatTitleIconScreen);
            try {
                chatTitleIconScreen.startActivityForResult(((oo2) sg9Var).b, 777);
                xg9.g((xg9) chatTitleIconScreen.w0.getValue(), mnc.AVATAR_PICKER_CAMERA);
            } catch (ActivityNotFoundException unused) {
                k77[] k77VarArr = ChatTitleIconScreen.D0;
                chatTitleIconScreen.q0().t();
                udd.s(ChatTitleIconScreen.class.getName(), "failed open camera", null);
            }
        } else if (sg9Var instanceof no2) {
            k77[] k77VarArr2 = ChatTitleIconScreen.D0;
            chatTitleIconScreen.o0().setProgressEnabled(false);
            mpd.c.b2(new wo2(chatTitleIconScreen, sg9Var, i2));
        } else if (sg9Var instanceof mo2) {
            k77[] k77VarArr3 = ChatTitleIconScreen.D0;
            chatTitleIconScreen.o0().setProgressEnabled(false);
            mpd.c.b2(new wo2(chatTitleIconScreen, sg9Var, i));
        } else if (sg9Var instanceof lo2) {
            k77[] k77VarArr4 = ChatTitleIconScreen.D0;
            chatTitleIconScreen.o0().setProgressEnabled(false);
            mpd.c.b2(new wo2(chatTitleIconScreen, sg9Var, 2));
        } else if (hhd.f(sg9Var, po2.b)) {
            k77[] k77VarArr5 = ChatTitleIconScreen.D0;
            ((qna) chatTitleIconScreen.Z.getValue()).g(new jrf(chatTitleIconScreen, 1));
        }
        return jue.a;
    }
}
