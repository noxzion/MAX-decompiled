package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public final class jz9 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ mz9 b;
    public final /* synthetic */ Drawable c;

    public /* synthetic */ jz9(mz9 mz9Var, Drawable drawable, int i) {
        this.a = i;
        this.b = mz9Var;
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
