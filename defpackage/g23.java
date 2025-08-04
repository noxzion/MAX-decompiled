package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public final class g23 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ h23 b;
    public final /* synthetic */ Drawable c;
    public final /* synthetic */ Runnable o;

    public /* synthetic */ g23(h23 h23Var, Drawable drawable, Runnable runnable, int i) {
        this.a = i;
        this.b = h23Var;
        this.c = drawable;
        this.o = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                super/*android.view.View*/.unscheduleDrawable(this.c, this.o);
                break;
            default:
                super/*android.view.View*/.unscheduleDrawable(this.c, this.o);
                break;
        }
    }
}
