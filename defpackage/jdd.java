package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* loaded from: classes2.dex */
public final class jdd extends LayerDrawable implements Animatable, mhe {
    public int X;
    public final boolean Y;
    public final int a;
    public final idd b;
    public final int c;
    public int o;

    public jdd(Context context) {
        super(new Drawable[0]);
        idd iddVar = new idd(context);
        this.b = iddVar;
        this.o = a24.X(80 * dh4.c().getDisplayMetrics().density);
        this.X = -1;
        this.Y = swb.D(context).compareTo(vf4.o) >= 0;
        Drawable colorDrawable = new ColorDrawable();
        colorDrawable.setCallback(this);
        int iAddLayer = addLayer(colorDrawable);
        this.a = iAddLayer;
        setLayerGravity(iAddLayer, 119);
        int iAddLayer2 = addLayer(iddVar);
        this.c = iAddLayer2;
        iddVar.setCallback(this);
        setLayerGravity(iAddLayer2, 17);
        onThemeChanged(km4.y0.n(context).g());
    }

    public final void a(int i) {
        this.X = i;
        if (getBounds().isEmpty()) {
            return;
        }
        setLayerInsetBottom(this.c, getBounds().centerY() - i);
    }

    public final boolean b(Drawable drawable) {
        if (drawable == this) {
            return true;
        }
        int numberOfLayers = getNumberOfLayers();
        for (int i = 0; i < numberOfLayers; i++) {
            if (getDrawable(i) == drawable) {
                return true;
            }
        }
        return false;
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(drawable);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.Y && this.b.isRunning();
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        int iMin = Math.min(rect.width() - (this.o * 2), rect.height() - (this.o * 2));
        int i = this.c;
        setLayerSize(i, iMin, iMin);
        int i2 = this.X;
        if (i2 > 0) {
            setLayerInsetBottom(i, rect.centerY() - i2);
        }
        super.onBoundsChange(rect);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.b.a(pdaVar);
        ((ColorDrawable) getDrawable(this.a)).setColor(pdaVar.b().i);
    }

    @Override // android.graphics.drawable.LayerDrawable, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        if (z) {
            start();
        } else {
            stop();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        if (this.Y) {
            this.b.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (this.Y) {
            this.b.stop();
        }
    }
}
