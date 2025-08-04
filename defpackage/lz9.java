package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public final class lz9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ mz9 b;
    public final /* synthetic */ Drawable c;
    public final /* synthetic */ Runnable o;

    public /* synthetic */ lz9(mz9 mz9Var, Drawable drawable, Runnable runnable, int i) {
        this.a = i;
        this.b = mz9Var;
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
