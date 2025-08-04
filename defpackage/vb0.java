package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;

/* loaded from: classes2.dex */
public final class vb0 extends ii0 {
    public final tb9 c = new tb9(1);
    public final Paint d;
    public final Matrix e;

    public vb0() {
        Paint paint = new Paint(1);
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.d = paint;
        this.e = new Matrix();
    }

    @Override // defpackage.ii0, defpackage.k1b
    public final e13 a(Bitmap bitmap, mxa mxaVar) {
        int width = bitmap.getWidth() / 2;
        tb9 tb9Var = this.c;
        Object objC = tb9Var.c(width);
        Object obj = objC;
        if (objC == null) {
            Path path = new Path();
            path.addCircle(bitmap.getWidth() / 2.0f, bitmap.getHeight() / 2.0f, width, Path.Direction.CW);
            path.setFillType(Path.FillType.INVERSE_WINDING);
            int iA = tb9Var.a(width);
            tb9Var.b[iA] = width;
            tb9Var.c[iA] = path;
            obj = path;
        }
        Path path2 = (Path) obj;
        e13 e13VarC = mxaVar.c(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        try {
            Canvas canvas = new Canvas((Bitmap) e13VarC.e0());
            canvas.drawBitmap(bitmap, this.e, null);
            canvas.drawPath(path2, this.d);
            e13 e13VarN = e13VarC.n();
            urd.l(e13VarC, null);
            return e13VarN;
        } finally {
        }
    }

    @Override // defpackage.k1b
    public final ov0 b() {
        return new ngd("AvatarAsCirclePostProcessor");
    }
}
