package defpackage;

import android.graphics.Rect;
import android.util.Size;

/* loaded from: classes.dex */
public final class c4d extends qw5 {
    public final pq6 X;
    public final int Y;
    public final int Z;
    public final Object o;

    public c4d(lr6 lr6Var, Size size, pq6 pq6Var) {
        super(lr6Var);
        this.o = new Object();
        if (size == null) {
            this.Y = this.b.getWidth();
            this.Z = this.b.getHeight();
        } else {
            this.Y = size.getWidth();
            this.Z = size.getHeight();
        }
        this.X = pq6Var;
    }

    public final void d(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, this.Y, this.Z)) {
                rect2.setEmpty();
            }
        }
        synchronized (this.o) {
        }
    }

    @Override // defpackage.qw5, defpackage.lr6
    public final int getHeight() {
        return this.Z;
    }

    @Override // defpackage.qw5, defpackage.lr6
    public final pq6 getImageInfo() {
        return this.X;
    }

    @Override // defpackage.qw5, defpackage.lr6
    public final int getWidth() {
        return this.Y;
    }
}
