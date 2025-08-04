package defpackage;

import android.view.View;
import java.util.concurrent.CancellationException;

/* loaded from: classes2.dex */
public final class vge implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;
    public final /* synthetic */ yge c;

    public /* synthetic */ vge(View view, yge ygeVar, int i) {
        this.a = i;
        this.b = view;
        this.c = ygeVar;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [kcc] */
    /* JADX WARN: Type inference failed for: r4v10, types: [ac7] */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        yge kccVar;
        switch (this.a) {
            case 0:
                this.b.removeOnAttachStateChangeListener(this);
                yge ygeVar = this.c;
                ck5 ck5Var = new ck5(new w09(ygeVar.c.a, ygeVar, 13), new wge(ygeVar, null), 5);
                try {
                    kccVar = paf.b(ygeVar.b);
                } catch (Throwable th) {
                    kccVar = new kcc(th);
                }
                if (!(kccVar instanceof kcc)) {
                    ygeVar = kccVar;
                }
                ez3.N(ck5Var, ygeVar);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                this.b.removeOnAttachStateChangeListener(this);
                yge ygeVar = this.c;
                try {
                    CancellationException cancellationException = new CancellationException("onDetach");
                    cancellationException.initCause(null);
                    n1g.c(ygeVar, cancellationException);
                    break;
                } catch (Throwable unused) {
                    return;
                }
        }
    }
}
