package defpackage;

import kotlin.coroutines.Continuation;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;
import one.me.chatmedia.viewer.video.VideoViewerWidget;

/* loaded from: classes.dex */
public final class j9f extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ VideoViewerWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j9f(Continuation continuation, VideoViewerWidget videoViewerWidget) {
        super(2, continuation);
        this.Y = videoViewerWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        j9f j9fVar = (j9f) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        j9fVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        j9f j9fVar = new j9f(continuation, this.Y);
        j9fVar.X = obj;
        return j9fVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        v2f v2fVar;
        k7f k7fVarZ0;
        wx3.H(obj);
        cg2 cg2Var = (cg2) this.X;
        VideoViewerWidget videoViewerWidget = this.Y;
        String str = videoViewerWidget.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            tn7 tn7Var = tn7.X;
            boolean z = cg2Var.b != null;
            fn6Var.d(tn7Var, str, i0e.E("Media viewer. Video page state changed, \n                        |hasContent:" + z + ", \n                        |item:" + cg2Var.a + ", curMsgId:" + videoViewerWidget.m0() + ", \n                        |curAttachId:" + videoViewerWidget.l0() + "\n                        |"), null);
        }
        k68 k68Var = cg2Var.a;
        if (k68Var != null && k68Var.j() == videoViewerWidget.m0() && hhd.f(cg2Var.a.x(), videoViewerWidget.l0()) && (v2fVar = cg2Var.b) != null) {
            videoViewerWidget.w0 = v2fVar;
            i9f i9fVarN0 = videoViewerWidget.n0();
            if (i9fVarN0 != null && (k7fVarZ0 = ((ChatMediaViewerScreen) i9fVarN0).z0()) != null) {
                k7fVarZ0.H0(cg2Var.b);
            }
            ydc ydcVar = videoViewerWidget.Z;
            if (ydcVar != null) {
                ydcVar.p();
            }
            videoViewerWidget.o0().a(videoViewerWidget.x0);
        }
        return jue.a;
    }
}
