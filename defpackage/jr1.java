package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class jr1 implements Runnable {
    public final /* synthetic */ int a;
    public boolean b;
    public final Object c;
    public final Object o;

    public /* synthetic */ jr1(Object obj, int i, Object obj2) {
        this.a = i;
        this.o = obj;
        this.b = false;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((Executor) this.c).execute(new b(28, this));
                break;
            case 1:
                Bitmap bitmap = (Bitmap) this.c;
                int width = bitmap.getWidth() % 2;
                b46 b46Var = (b46) this.o;
                Bitmap bitmap2 = null;
                if (width == 1) {
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth() + 1, bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                    bitmapCreateBitmap.setDensity(bitmap.getDensity());
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    canvas.drawARGB(0, 0, 0, 0);
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    b46Var.getClass();
                    bitmap2 = bitmapCreateBitmap;
                } else {
                    b46Var.getClass();
                }
                Bitmap bitmap3 = bitmap2 != null ? bitmap2 : bitmap;
                int i = b46Var.c;
                int[] iArr = new int[1];
                if (i == -1) {
                    GLES20.glGenTextures(1, iArr, 0);
                    GLES20.glBindTexture(3553, iArr[0]);
                    GLES20.glTexParameterf(3553, 10240, 9729.0f);
                    GLES20.glTexParameterf(3553, 10241, 9729.0f);
                    GLES20.glTexParameterf(3553, 10242, 33071.0f);
                    GLES20.glTexParameterf(3553, 10243, 33071.0f);
                    GLUtils.texImage2D(3553, 0, bitmap3, 0);
                } else {
                    GLES20.glBindTexture(3553, i);
                    GLUtils.texSubImage2D(3553, 0, 0, 0, bitmap3);
                    iArr[0] = i;
                }
                if (this.b) {
                    bitmap3.recycle();
                }
                b46Var.c = iArr[0];
                if (bitmap2 != null) {
                    bitmap2.recycle();
                }
                b46Var.x0 = bitmap.getWidth();
                b46Var.y0 = bitmap.getHeight();
                b46Var.b();
                break;
            default:
                if (!this.b) {
                    ((pc7) this.c).d((nb7) this.o);
                    this.b = true;
                    break;
                }
                break;
        }
    }

    public jr1(pc7 pc7Var, nb7 nb7Var) {
        this.a = 2;
        this.c = pc7Var;
        this.o = nb7Var;
    }
}
