package defpackage;

import android.content.Context;
import android.graphics.drawable.DrawableWrapper;
import one.me.sdk.richvector.EnhancedVectorDrawable;
import one.me.sdk.richvector.VectorPath;

/* loaded from: classes2.dex */
public final class yd5 extends DrawableWrapper {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public yd5(Context context) {
        super(new EnhancedVectorDrawable(context, snb.ic_file_extension));
        final int i = 0;
        this.a = ez3.O(3, new s16(this) { // from class: xd5
            public final /* synthetic */ yd5 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return ((EnhancedVectorDrawable) this.b.getDrawable()).findPath("background");
                    case 1:
                        return ((EnhancedVectorDrawable) this.b.getDrawable()).findPath("foreground");
                    default:
                        return ((EnhancedVectorDrawable) this.b.getDrawable()).findPath("corner");
                }
            }
        });
        final int i2 = 1;
        this.b = ez3.O(3, new s16(this) { // from class: xd5
            public final /* synthetic */ yd5 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return ((EnhancedVectorDrawable) this.b.getDrawable()).findPath("background");
                    case 1:
                        return ((EnhancedVectorDrawable) this.b.getDrawable()).findPath("foreground");
                    default:
                        return ((EnhancedVectorDrawable) this.b.getDrawable()).findPath("corner");
                }
            }
        });
        final int i3 = 2;
        this.c = ez3.O(3, new s16(this) { // from class: xd5
            public final /* synthetic */ yd5 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return ((EnhancedVectorDrawable) this.b.getDrawable()).findPath("background");
                    case 1:
                        return ((EnhancedVectorDrawable) this.b.getDrawable()).findPath("foreground");
                    default:
                        return ((EnhancedVectorDrawable) this.b.getDrawable()).findPath("corner");
                }
            }
        });
    }

    public final void a(int i, int i2, int i3) {
        VectorPath vectorPath = (VectorPath) this.a.getValue();
        if (vectorPath != null) {
            vectorPath.setFillColor(i);
        }
        VectorPath vectorPath2 = (VectorPath) this.b.getValue();
        if (vectorPath2 != null) {
            vectorPath2.setFillColor(i2);
        }
        VectorPath vectorPath3 = (VectorPath) this.c.getValue();
        if (vectorPath3 != null) {
            vectorPath3.setFillColor(i3);
        }
    }
}
