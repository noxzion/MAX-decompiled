package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes2.dex */
public final class scf implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View X;
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewTreeObserver c;
    public final /* synthetic */ ucf o;

    public /* synthetic */ scf(View view, ViewTreeObserver viewTreeObserver, ucf ucfVar, View view2, int i) {
        this.a = i;
        this.b = view;
        this.c = viewTreeObserver;
        this.o = ucfVar;
        this.X = view2;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.a) {
            case 0:
                this.b.removeOnAttachStateChangeListener(this);
                boolean zIsAttachedToWindow = view.isAttachedToWindow();
                View view2 = this.X;
                ucf ucfVar = this.o;
                ViewTreeObserver viewTreeObserver = this.c;
                if (!zIsAttachedToWindow) {
                    k96.a(ucfVar, view2, viewTreeObserver);
                    break;
                } else {
                    view.addOnAttachStateChangeListener(new scf(view, viewTreeObserver, ucfVar, view2, 1));
                    break;
                }
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        switch (this.a) {
            case 0:
                break;
            default:
                this.b.removeOnAttachStateChangeListener(this);
                k96.a(this.o, this.X, this.c);
                break;
        }
    }
}
