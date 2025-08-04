package defpackage;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* loaded from: classes2.dex */
public final class ji9 extends zcd {
    public static final /* synthetic */ k77[] j;
    public final Path g = new Path();
    public final RectF h = new RectF();
    public final yj i = new yj(this);

    static {
        hc9 hc9Var = new hc9(ji9.class, "cornerRadius", "getCornerRadius()F");
        m7c.a.getClass();
        j = new k77[]{hc9Var};
    }

    @Override // defpackage.zcd, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        RectF rectF = this.h;
        rectF.set(getBounds());
        Path path = this.g;
        path.reset();
        k77[] k77VarArr = j;
        k77 k77Var = k77VarArr[0];
        yj yjVar = this.i;
        float fFloatValue = ((Number) yjVar.b).floatValue();
        k77 k77Var2 = k77VarArr[0];
        path.addRoundRect(rectF, fFloatValue, ((Number) yjVar.b).floatValue(), Path.Direction.CW);
        canvas.clipPath(path);
        super.draw(canvas);
    }
}
