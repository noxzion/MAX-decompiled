package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import ru.ok.utils.widgets.BadgeCountView;

/* loaded from: classes2.dex */
public final class sb0 extends u2 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int c = 1;
    public final /* synthetic */ Object o;

    /* JADX WARN: Illegal instructions before constructor call */
    public sb0(tb0 tb0Var, pda pdaVar) {
        Boolean bool = Boolean.TRUE;
        this.o = tb0Var;
        this.X = pdaVar;
        super(9, bool);
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        int i;
        switch (this.c) {
            case 0:
                if (!hhd.f(obj, obj2)) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    ((Boolean) obj).getClass();
                    tb0 tb0Var = (tb0) this.o;
                    Paint paintB = tb0Var.b();
                    pda pdaVar = (pda) this.X;
                    if (zBooleanValue) {
                        pdaVar.getText();
                        i = -1;
                    } else {
                        i = pdaVar.getText().e;
                    }
                    paintB.setColor(i);
                    tb0Var.c();
                    tb0Var.invalidateSelf();
                    break;
                }
                break;
            default:
                int iIntValue = ((Number) obj2).intValue();
                ((Number) obj).intValue();
                BadgeCountView badgeCountView = (BadgeCountView) this.o;
                if (badgeCountView.getManageVisibility()) {
                    badgeCountView.setVisibility(iIntValue > 0 ? 0 : 8);
                }
                ve0 ve0Var = null;
                if (badgeCountView.getVisibility() != 0) {
                    badgeCountView.setText((CharSequence) null);
                    break;
                } else if (iIntValue >= 0) {
                    badgeCountView.setText(badgeCountView.getNeedPlusIndicator() ? ((Context) this.X).getString(bvb.folder_new_messages_max_exceeded, Integer.valueOf(iIntValue)) : String.valueOf(iIntValue));
                    int i2 = badgeCountView.C0;
                    GradientDrawable gradientDrawableH = iIntValue < 10 ? swb.H(Integer.valueOf(i2), null, null) : swb.L(Integer.valueOf(i2), null, null, a24.X(20 * dh4.c().getDisplayMetrics().density));
                    if (1 <= iIntValue && iIntValue < 10) {
                        ve0Var = new ve0(gradientDrawableH, 20, 0.0f, 12);
                    } else if (10 <= iIntValue && iIntValue < 100) {
                        ve0Var = new ve0(gradientDrawableH, 22, 0.0f, 12);
                    } else if (100 <= iIntValue && iIntValue < 1000) {
                        ve0Var = new ve0(gradientDrawableH, 26, 0.0f, 12);
                    } else if (1000 <= iIntValue && iIntValue < 10000) {
                        ve0Var = new ve0(gradientDrawableH, 31, 10.0f, 4);
                    }
                    badgeCountView.setStyle(ve0Var);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb0(BadgeCountView badgeCountView, Context context) {
        super(9, (Object) 0);
        this.o = badgeCountView;
        this.X = context;
    }
}
