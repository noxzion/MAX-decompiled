package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class f4a extends View {
    public static final /* synthetic */ k77[] o;
    public final int a;
    public final yj b;
    public final Paint c;

    static {
        hc9 hc9Var = new hc9(f4a.class, "appearance", "getAppearance()Lone/me/common/dot/OneMeDot$Appearance;");
        m7c.a.getClass();
        o = new k77[]{hc9Var};
    }

    public f4a(Context context) {
        int i;
        super(context, null);
        this.a = a24.X(6 * dh4.c().getDisplayMetrics().density);
        this.b = new yj(this);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        e4a appearance = getAppearance();
        pda pdaVarR = km4.y0.r(this);
        int iOrdinal = appearance.ordinal();
        if (iOrdinal == 0) {
            pdaVarR.b().a.getClass();
            i = -16745729;
        } else if (iOrdinal == 1) {
            i = pdaVarR.b().a.c;
        } else if (iOrdinal == 2) {
            i = pdaVarR.b().a.g;
        } else {
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            i = pdaVarR.b().a.e;
        }
        paint.setColor(i);
        this.c = paint;
    }

    public final e4a getAppearance() {
        k77 k77Var = o[0];
        return (e4a) this.b.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        int i = this.a;
        canvas.drawRoundRect(0.0f, 0.0f, measuredWidth, measuredHeight, i / 2.0f, i / 2.0f, this.c);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.a;
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
    }

    public final void setAppearance(e4a e4aVar) {
        this.b.o1(this, o[0], e4aVar);
    }
}
