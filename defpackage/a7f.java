package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.videomsg.VideoMessageWidget;

/* loaded from: classes.dex */
public final class a7f extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ VideoMessageWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7f(Continuation continuation, VideoMessageWidget videoMessageWidget) {
        super(2, continuation);
        this.Y = videoMessageWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        a7f a7fVar = (a7f) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        a7fVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        a7f a7fVar = new a7f(continuation, this.Y);
        a7fVar.X = obj;
        return a7fVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        i5f i5fVar = (i5f) this.X;
        boolean z = i5fVar.b;
        VideoMessageWidget videoMessageWidget = this.Y;
        Drawable drawable = z ? (Drawable) videoMessageWidget.Y.getValue() : (Drawable) videoMessageWidget.Z.getValue();
        k77[] k77VarArr = VideoMessageWidget.y0;
        videoMessageWidget.getClass();
        k77[] k77VarArr2 = VideoMessageWidget.y0;
        k77 k77Var = k77VarArr2[1];
        n0c n0cVar = videoMessageWidget.o;
        ((ImageView) n0cVar.T0(videoMessageWidget, k77Var)).setImageDrawable(drawable);
        ViewPropertyAnimator viewPropertyAnimator = videoMessageWidget.w0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        ViewPropertyAnimator viewPropertyAnimatorWithEndAction = ((ImageView) n0cVar.T0(videoMessageWidget, k77VarArr2[1])).animate().alpha(i5fVar.a ? 1.0f : 0.0f).setDuration(200L).withEndAction(new p36(videoMessageWidget, 27, i5fVar));
        videoMessageWidget.w0 = viewPropertyAnimatorWithEndAction;
        if (viewPropertyAnimatorWithEndAction != null) {
            viewPropertyAnimatorWithEndAction.start();
        }
        return jue.a;
    }
}
