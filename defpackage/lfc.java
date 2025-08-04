package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* loaded from: classes.dex */
public final class lfc extends ow5 implements gdf {
    public Drawable X;
    public hdf Y;

    @Override // defpackage.ow5, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (isVisible()) {
            hdf hdfVar = this.Y;
            if (hdfVar != null) {
                hdfVar.onDraw();
            }
            super.draw(canvas);
            Drawable drawable = this.X;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.X.draw(canvas);
            }
        }
    }

    @Override // defpackage.ow5, android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return -1;
    }

    @Override // defpackage.ow5, android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return -1;
    }

    @Override // defpackage.ow5, android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        hdf hdfVar = this.Y;
        if (hdfVar != null) {
            hdfVar.a(z);
        }
        return super.setVisible(z, z2);
    }
}
