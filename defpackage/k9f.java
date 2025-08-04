package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.chatmedia.viewer.video.VideoViewerWidget;

/* loaded from: classes.dex */
public final class k9f extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ VideoViewerWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k9f(Continuation continuation, VideoViewerWidget videoViewerWidget) {
        super(2, continuation);
        this.Y = videoViewerWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        k9f k9fVar = (k9f) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        k9fVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        k9f k9fVar = new k9f(continuation, this.Y);
        k9fVar.X = obj;
        return k9fVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        k7f k7fVarZ0;
        wx3.H(obj);
        j05 j05Var = (j05) this.X;
        k77[] k77VarArr = VideoViewerWidget.y0;
        VideoViewerWidget videoViewerWidget = this.Y;
        videoViewerWidget.getClass();
        if (j05Var instanceof e05) {
            e05 e05Var = (e05) j05Var;
            if (e05Var.a.j() == videoViewerWidget.m0() && hhd.f(e05Var.a.x(), videoViewerWidget.l0())) {
                udd.q(videoViewerWidget.a, "Media viewer. Clear prev page");
                v2f v2fVar = videoViewerWidget.w0;
                boolean z = v2fVar != null && v2fVar.c0();
                videoViewerWidget.w0 = null;
                i9f i9fVarN0 = videoViewerWidget.n0();
                if (i9fVarN0 != null && (k7fVarZ0 = ((ChatMediaViewerScreen) i9fVarN0).z0()) != null) {
                    ah2 ah2Var = (ah2) videoViewerWidget.o.getValue();
                    long jM0 = videoViewerWidget.m0();
                    String strL0 = videoViewerWidget.l0();
                    long jF0 = k7fVarZ0.F0();
                    long jG0 = k7fVarZ0.G0();
                    ah2Var.getClass();
                    xs7.D(ah2Var.a, sk9.a, ru3.c, new rg2(ah2Var, jM0, strL0, jF0, jG0, z, null));
                    k7fVarZ0.pause();
                    k7fVarZ0.L0(null);
                    k7fVarZ0.M0();
                }
                videoViewerWidget.o0().b();
            }
        }
        return jue.a;
    }
}
