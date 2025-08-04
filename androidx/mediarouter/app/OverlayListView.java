package androidx.mediarouter.app;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import android.widget.ListView;
import defpackage.afc;
import defpackage.oha;
import defpackage.us8;
import defpackage.xb8;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class OverlayListView extends ListView {
    public final ArrayList a;

    public OverlayListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new ArrayList();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        super.onDraw(canvas);
        ArrayList arrayList = this.a;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                oha ohaVar = (oha) it.next();
                BitmapDrawable bitmapDrawable = ohaVar.a;
                if (bitmapDrawable != null) {
                    bitmapDrawable.draw(canvas);
                }
                long drawingTime = getDrawingTime();
                if (ohaVar.l) {
                    z = false;
                } else {
                    float fMax = ohaVar.k ? Math.max(0.0f, Math.min(1.0f, (drawingTime - ohaVar.j) / ohaVar.e)) : 0.0f;
                    Interpolator interpolator = ohaVar.d;
                    float interpolation = interpolator == null ? fMax : interpolator.getInterpolation(fMax);
                    int i = (int) (ohaVar.g * interpolation);
                    Rect rect = ohaVar.f;
                    int i2 = rect.top + i;
                    Rect rect2 = ohaVar.c;
                    rect2.top = i2;
                    rect2.bottom = rect.bottom + i;
                    float f = ohaVar.h;
                    float fG = us8.g(ohaVar.i, f, interpolation, f);
                    ohaVar.b = fG;
                    BitmapDrawable bitmapDrawable2 = ohaVar.a;
                    if (bitmapDrawable2 != null) {
                        bitmapDrawable2.setAlpha((int) (fG * 255.0f));
                        bitmapDrawable2.setBounds(rect2);
                    }
                    if (ohaVar.k && fMax >= 1.0f) {
                        ohaVar.l = true;
                        afc afcVar = ohaVar.m;
                        if (afcVar != null) {
                            d dVar = (d) afcVar.b;
                            dVar.X0.remove((xb8) afcVar.a);
                            dVar.T0.notifyDataSetChanged();
                        }
                    }
                    z = !ohaVar.l;
                }
                if (!z) {
                    it.remove();
                }
            }
        }
    }
}
