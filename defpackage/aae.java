package defpackage;

import android.graphics.Bitmap;

/* loaded from: classes.dex */
public final /* synthetic */ class aae implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ fb0 b;

    public /* synthetic */ aae(fb0 fb0Var) {
        this.b = fb0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                lv1 lv1Var = this.b.c;
                break;
            default:
                lv1 lv1Var2 = this.b.c;
                break;
        }
    }

    public /* synthetic */ aae(fb0 fb0Var, Bitmap bitmap) {
        this.b = fb0Var;
    }
}
