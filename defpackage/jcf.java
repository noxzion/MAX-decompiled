package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* loaded from: classes2.dex */
public final class jcf implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View X;
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;
    public final /* synthetic */ lcf c;
    public final /* synthetic */ ViewTreeObserver o;

    public /* synthetic */ jcf(View view, lcf lcfVar, ViewTreeObserver viewTreeObserver, ViewGroup viewGroup, int i) {
        this.a = i;
        this.b = view;
        this.c = lcfVar;
        this.o = viewTreeObserver;
        this.X = viewGroup;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.a) {
            case 0:
                this.b.removeOnAttachStateChangeListener(this);
                boolean zIsAttachedToWindow = view.isAttachedToWindow();
                View view2 = this.X;
                ViewTreeObserver viewTreeObserver = this.o;
                lcf lcfVar = this.c;
                if (!zIsAttachedToWindow) {
                    mcf.a(lcfVar, viewTreeObserver, (ViewGroup) view2);
                    break;
                } else {
                    view.addOnAttachStateChangeListener(new jcf(view, lcfVar, viewTreeObserver, (ViewGroup) view2, 2));
                    break;
                }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                this.b.removeOnAttachStateChangeListener(this);
                mcf.a(this.c, this.o, (ViewGroup) this.X);
                break;
            default:
                this.b.removeOnAttachStateChangeListener(this);
                mcf.a(this.c, this.o, (ViewGroup) this.X);
                break;
        }
    }
}
