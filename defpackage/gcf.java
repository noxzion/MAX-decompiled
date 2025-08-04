package defpackage;

import android.view.View;
import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public final class gcf implements View.OnAttachStateChangeListener {
    public qod a;
    public final /* synthetic */ k26 b;
    public final /* synthetic */ View c;

    public gcf(k26 k26Var, View view) {
        this.b = k26Var;
        this.c = view;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        qod qodVar = this.a;
        if (qodVar == null || !qodVar.isActive()) {
            this.a = ez3.N(new ck5((t0c) km4.y0.n(view.getContext()).x0, new fcf(this.b, this.c, null), 5), paf.b(view));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        qod qodVar = this.a;
        if (qodVar != null) {
            qodVar.cancel((CancellationException) null);
        }
        this.a = null;
    }
}
