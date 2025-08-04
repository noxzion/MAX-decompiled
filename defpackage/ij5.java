package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class ij5 extends l6c {
    public final int Y;
    public final int Z;
    public final Context a;
    public final u16 b;
    public boolean w0;
    public RecyclerView x0;
    public final yb9 c = new yb9(3);
    public final Rect o = new Rect();
    public final int X = a24.X(32 * dh4.c().getDisplayMetrics().density);
    public final t97 y0 = ez3.O(3, new gz3(11, this));

    public ij5(Application application, b09 b09Var) {
        this.a = application;
        this.b = b09Var;
        float f = 6;
        this.Y = a24.X(dh4.c().getDisplayMetrics().density * f);
        this.Z = a24.X(f * dh4.c().getDisplayMetrics().density);
    }

    @Override // defpackage.l6c
    public final void g(Canvas canvas, RecyclerView recyclerView, x6c x6cVar) {
        yb9 yb9Var = this.c;
        if (yb9Var.e == 0) {
            return;
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt.getAlpha() != 0.0f) {
                b7c b7cVarT = recyclerView.T(childAt);
                ao8 ao8Var = b7cVarT instanceof ao8 ? (ao8) b7cVarT : null;
                if (ao8Var == null) {
                    continue;
                } else {
                    int i2 = ao8Var.Y;
                    View view = ao8Var.a;
                    sn8 sn8Var = view instanceof sn8 ? (sn8) view : null;
                    if (sn8Var != null) {
                        boolean z = (67108864 & i2) == 0;
                        RectF rectF = sn8Var.C0;
                        if (z || ht8.a(i2, 0)) {
                            rectF.setEmpty();
                            sn8Var.setOnAvatarClickListener$message_list_release(null);
                        } else {
                            az9 az9Var = (az9) yb9Var.c(sn8Var.getAvatarId());
                            if (az9Var == null) {
                                continue;
                            } else {
                                Rect rect = this.o;
                                sn8Var.getDrawingRect(rect);
                                recyclerView.offsetDescendantRectToMyCoords(sn8Var, rect);
                                az9Var.setAlpha(a24.X(childAt.getAlpha() * 255));
                                float translationX = view.getTranslationX() + this.Z;
                                float contentViewTopMargin = sn8Var.getContentViewTopMargin() + this.Y;
                                int iSave = canvas.save();
                                canvas.translate(rect.left + translationX, rect.top + contentViewTopMargin);
                                try {
                                    az9Var.draw(canvas);
                                    rectF.left = translationX;
                                    rectF.top = contentViewTopMargin;
                                    float f = sn8Var.b;
                                    rectF.right = translationX + f;
                                    rectF.bottom = contentViewTopMargin + f;
                                    sn8Var.setOnAvatarClickListener$message_list_release(this.b);
                                } finally {
                                    canvas.restoreToCount(iSave);
                                }
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }
}
