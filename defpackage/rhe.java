package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class rhe extends Drawable {
    public final qhe a;
    public final t97 b = ez3.O(3, new q6e(4, this));

    public rhe(qhe qheVar) {
        this.a = qheVar;
    }

    public final rhe a(float f) {
        p6e p6eVarMutate;
        p6e p6eVar;
        qhe qheVar = this.a;
        phe pheVar = qheVar.a;
        phe pheVar2 = null;
        if (pheVar == null || (p6eVar = pheVar.a) == null) {
            p6eVarMutate = null;
        } else {
            p6eVarMutate = p6eVar.mutate();
            p6eVarMutate.a.f = f;
        }
        if (p6eVarMutate != null) {
            pheVar.getClass();
            pheVar2 = new phe(p6eVarMutate);
        }
        return new rhe(new qhe(pheVar2, qheVar.b, qheVar.c));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        b0f b0fVar = (b0f) this.b.getValue();
        canvas.drawRect(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight(), (Paint) b0fVar.b.getValue());
        ArrayList arrayList = b0fVar.c;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                hr1.r(it.next());
                throw null;
            }
        }
        phe pheVar = b0fVar.a.a;
        if (pheVar != null) {
            pheVar.a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        return a(1.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        b0f b0fVar = (b0f) this.b.getValue();
        b0fVar.getClass();
        int iWidth = rect.width();
        int iHeight = rect.height();
        qhe qheVar = b0fVar.a;
        ohe oheVar = qheVar.b;
        if (oheVar != null) {
            RectF rectF = new RectF(0.0f, 0.0f, iWidth, iHeight);
            float[] fArr = new float[2];
            float f = oheVar.b;
            b0f.a(iWidth, iHeight, f, fArr);
            rectF.left = fArr[0];
            rectF.top = fArr[1];
            b0f.a(iWidth, iHeight, (f + 180.0f) % 360, fArr);
            rectF.right = fArr[0];
            rectF.bottom = fArr[1];
            ((Paint) b0fVar.b.getValue()).setShader(new LinearGradient(rectF.left, rectF.top, rectF.right, rectF.bottom, oheVar.a, (float[]) null, Shader.TileMode.CLAMP));
        }
        b0fVar.c.clear();
        Iterator it = qheVar.c.iterator();
        if (it.hasNext()) {
            hr1.r(it.next());
            throw null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
