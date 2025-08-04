package defpackage;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class ax1 extends l6c {
    public final Paint a;
    public final List b;

    public ax1() {
        Paint paint = new Paint();
        this.a = paint;
        this.b = Collections.unmodifiableList(new ArrayList());
        paint.setStrokeWidth(5.0f);
        paint.setColor(-65281);
    }

    @Override // defpackage.l6c
    public final void h(Canvas canvas, RecyclerView recyclerView) {
        Paint paint = this.a;
        paint.setStrokeWidth(recyclerView.getResources().getDimension(vmb.m3_carousel_debug_keyline_width));
        for (u87 u87Var : this.b) {
            u87Var.getClass();
            ThreadLocal threadLocal = j33.a;
            float f = 1.0f - 0.0f;
            paint.setColor(Color.argb((int) ((Color.alpha(-16776961) * 0.0f) + (Color.alpha(-65281) * f)), (int) ((Color.red(-16776961) * 0.0f) + (Color.red(-65281) * f)), (int) ((Color.green(-16776961) * 0.0f) + (Color.green(-65281) * f)), (int) ((Color.blue(-16776961) * 0.0f) + (Color.blue(-65281) * f))));
            if (((CarouselLayoutManager) recyclerView.getLayoutManager()).O0()) {
                float fM = ((CarouselLayoutManager) recyclerView.getLayoutManager()).q.m();
                float fG = ((CarouselLayoutManager) recyclerView.getLayoutManager()).q.g();
                u87Var.getClass();
                canvas.drawLine(0.0f, fM, 0.0f, fG, paint);
            } else {
                float fI = ((CarouselLayoutManager) recyclerView.getLayoutManager()).q.i();
                float fJ = ((CarouselLayoutManager) recyclerView.getLayoutManager()).q.j();
                u87Var.getClass();
                canvas.drawLine(fI, 0.0f, fJ, 0.0f, paint);
            }
        }
    }
}
