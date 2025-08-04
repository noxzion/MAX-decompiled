package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import kotlin.coroutines.Continuation;
import one.me.messages.list.ui.MessagesListWidget;

/* loaded from: classes2.dex */
public final class r09 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessagesListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r09(Continuation continuation, MessagesListWidget messagesListWidget) {
        super(2, continuation);
        this.Y = messagesListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        r09 r09Var = (r09) n(obj, (Continuation) obj2);
        jue jueVar = jue.a;
        r09Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        r09 r09Var = new r09(continuation, this.Y);
        r09Var.X = obj;
        return r09Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        yq4 yq4Var = (yq4) this.X;
        MessagesListWidget messagesListWidget = this.Y;
        wue wueVar = messagesListWidget.J0;
        if (wueVar != null) {
            wueVar.Z = yq4Var;
            FrameLayout frameLayout = wueVar.Y;
            View childAt = frameLayout != null ? frameLayout.getChildAt(0) : null;
            TextView textView = childAt instanceof TextView ? (TextView) childAt : null;
            if (textView != null) {
                jp2.f.b(textView, wueVar.Z);
            }
        }
        d04 d04Var = messagesListWidget.K0;
        if (d04Var != null) {
            d04Var.b = yq4Var;
        }
        ryd rydVar = messagesListWidget.L0;
        if (rydVar != null) {
            rydVar.j();
        }
        messagesListWidget.q0().Y();
        messagesListWidget.q0().invalidate();
        return jue.a;
    }
}
