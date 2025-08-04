package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatscreen.videomsg.VideoMessageWidget;

/* loaded from: classes.dex */
public final class b7f extends l5e implements i26 {
    public int X;
    public final /* synthetic */ VideoMessageWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7f(Continuation continuation, VideoMessageWidget videoMessageWidget) {
        super(2, continuation);
        this.Y = videoMessageWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((b7f) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new b7f(continuation, this.Y);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = VideoMessageWidget.y0;
            VideoMessageWidget videoMessageWidget = this.Y;
            j5f j5fVarM0 = videoMessageWidget.m0();
            k3b k3bVar = (k3b) videoMessageWidget.c.T0(videoMessageWidget, VideoMessageWidget.y0[0]);
            this.X = 1;
            if (((r6f) j5fVarM0).l(k3bVar, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
