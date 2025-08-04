package defpackage;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.widget.ImageView;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ey6 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ int Y;
    public /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ey6(int i, Continuation continuation, int i2) {
        super(i, continuation);
        this.X = i2;
        switch (i2) {
            case 1:
                this.Y = i;
                super(3, continuation);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.X) {
            case 0:
                int iIntValue = ((Number) obj2).intValue();
                ey6 ey6Var = new ey6(3, (Continuation) obj3, 0);
                ey6Var.Z = (String) obj;
                ey6Var.Y = iIntValue;
                return ey6Var.o(jue.a);
            default:
                ey6 ey6Var2 = new ey6(this.Y, (Continuation) obj3, 1);
                ey6Var2.Z = (ImageView) obj;
                jue jueVar = jue.a;
                ey6Var2.o(jueVar);
                return jueVar;
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        boolean z = true;
        switch (this.X) {
            case 0:
                wx3.H(obj);
                String str = (String) this.Z;
                int i = this.Y;
                if (str.length() != i && i != -1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                wx3.H(obj);
                ImageView imageView = (ImageView) this.Z;
                int i2 = phc.F;
                s59 s59Var = km4.y0;
                yn6 icon = s59Var.r(imageView).getIcon();
                Drawable drawableB = gq3.b(imageView.getContext(), i2);
                js.D(drawableB, icon.i);
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                int i3 = this.Y;
                shapeDrawable.setIntrinsicWidth(i3);
                shapeDrawable.setIntrinsicHeight(i3);
                shapeDrawable.setTint(s59Var.r(imageView).b().a.g);
                int iX = (i3 - a24.X(16 * dh4.c().getDisplayMetrics().density)) / 2;
                int iX2 = (i3 - a24.X(12 * dh4.c().getDisplayMetrics().density)) / 2;
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, drawableB});
                layerDrawable.setLayerInset(1, iX, iX2, iX, iX2);
                imageView.setImageDrawable(layerDrawable);
                return jue.a;
        }
    }
}
