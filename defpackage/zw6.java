package defpackage;

import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public final class zw6 extends u2 {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ ax6 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw6(ax6 ax6Var) {
        super(9, (Object) null);
        this.o = ax6Var;
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (!hhd.f(obj, obj2)) {
                    Drawable drawable = (Drawable) obj2;
                    if (drawable != null) {
                        drawable.setBounds(this.o.getBounds());
                        break;
                    }
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    int iIntValue = ((Number) obj2).intValue();
                    ((Number) obj).intValue();
                    ax6 ax6Var = this.o;
                    ax6Var.d.setColor(iIntValue);
                    ax6Var.invalidateSelf();
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw6(Integer num, ax6 ax6Var) {
        super(9, num);
        this.o = ax6Var;
    }
}
