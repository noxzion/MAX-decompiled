package defpackage;

import android.opengl.GLES20;

/* loaded from: classes.dex */
public final class x36 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ float b;
    public final /* synthetic */ z36 c;

    public x36(z36 z36Var, int i, float f) {
        this.c = z36Var;
        this.a = i;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z36 z36Var = this.c;
        if (!z36Var.h) {
            z36Var.a();
        }
        GLES20.glUniform1f(this.a, this.b);
    }
}
