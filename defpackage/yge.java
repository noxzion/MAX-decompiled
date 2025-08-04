package defpackage;

import android.util.TypedValue;
import android.widget.TextView;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.internal.MainDispatcherLoader;

/* loaded from: classes2.dex */
public final class yge implements ou3 {
    public final /* synthetic */ ContextScope a;
    public final TextView b;
    public final yte c;
    public final float o;

    public yge(TextView textView, yte yteVar) {
        n3e n3eVarC = x87.c();
        ha4 ha4Var = oi4.a;
        this.a = new ContextScope(n3eVarC.plus(MainDispatcherLoader.dispatcher));
        this.b = textView;
        this.c = yteVar;
        this.o = textView.getTextSize();
        if (textView.isAttachedToWindow()) {
            textView.addOnAttachStateChangeListener(new vge(textView, this, 1));
            return;
        }
        try {
            CancellationException cancellationException = new CancellationException("onDetach");
            cancellationException.initCause(null);
            n1g.c(this, cancellationException);
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [ac7] */
    /* JADX WARN: Type inference failed for: r1v9, types: [kcc] */
    public final void a() {
        yge kccVar;
        yte yteVar = this.c;
        float fFloatValue = ((Number) yteVar.a.getValue()).floatValue();
        TextView textView = this.b;
        textView.getContext();
        textView.setTextSize(0, TypedValue.applyDimension(2, fFloatValue, dh4.c().getDisplayMetrics()) + this.o);
        if (!textView.isAttachedToWindow()) {
            textView.addOnAttachStateChangeListener(new vge(textView, this, 0));
            return;
        }
        ck5 ck5Var = new ck5(new w09(yteVar.a, this, 13), new wge(this, null), 5);
        try {
            kccVar = paf.b(textView);
        } catch (Throwable th) {
            kccVar = new kcc(th);
        }
        if (!(kccVar instanceof kcc)) {
            this = kccVar;
        }
        ez3.N(ck5Var, this);
    }

    @Override // defpackage.ou3
    public final hu3 getCoroutineContext() {
        return this.a.getCoroutineContext();
    }
}
