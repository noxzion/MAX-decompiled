package defpackage;

import android.opengl.GLES20;
import java.nio.FloatBuffer;

/* loaded from: classes.dex */
public final class y36 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ float[] c;
    public final /* synthetic */ z36 o;

    public /* synthetic */ y36(z36 z36Var, int i, float[] fArr, int i2) {
        this.a = i2;
        this.o = z36Var;
        this.b = i;
        this.c = fArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                z36 z36Var = this.o;
                if (!z36Var.h) {
                    z36Var.a();
                }
                GLES20.glUniform2fv(this.b, 1, FloatBuffer.wrap(this.c));
                break;
            default:
                z36 z36Var2 = this.o;
                if (!z36Var2.h) {
                    z36Var2.a();
                }
                GLES20.glUniform4fv(this.b, 1, FloatBuffer.wrap(this.c));
                break;
        }
    }
}
