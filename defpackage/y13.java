package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public final class y13 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ b23 b;
    public final /* synthetic */ Drawable c;

    public /* synthetic */ y13(b23 b23Var, Drawable drawable, int i) {
        this.a = i;
        this.b = b23Var;
        this.c = drawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                super/*android.view.View*/.invalidateDrawable(this.c);
                break;
            default:
                super/*android.view.View*/.unscheduleDrawable(this.c);
                break;
        }
    }
}
