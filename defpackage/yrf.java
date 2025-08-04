package defpackage;

import android.view.WindowInsetsAnimation;

/* loaded from: classes.dex */
public final class yrf extends zrf {
    public final WindowInsetsAnimation e;

    public yrf(WindowInsetsAnimation windowInsetsAnimation) {
        super(0, null, 0L);
        this.e = windowInsetsAnimation;
    }

    @Override // defpackage.zrf
    public final long a() {
        return this.e.getDurationMillis();
    }

    @Override // defpackage.zrf
    public final float b() {
        return this.e.getInterpolatedFraction();
    }

    @Override // defpackage.zrf
    public final int c() {
        return this.e.getTypeMask();
    }

    @Override // defpackage.zrf
    public final void d(float f) {
        this.e.setFraction(f);
    }
}
