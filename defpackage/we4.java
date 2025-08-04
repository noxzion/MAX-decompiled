package defpackage;

import android.text.InputFilter;

/* loaded from: classes2.dex */
public final class we4 extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ xe4 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ we4(Integer num, xe4 xe4Var, int i) {
        super(9, num);
        this.c = i;
        this.o = xe4Var;
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (!hhd.f(obj, obj2)) {
                    xe4 xe4Var = this.o;
                    xe4Var.x0.setFilters(xe4Var.getMaxCount() != Integer.MAX_VALUE ? new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(xe4Var.getMaxCount())} : new InputFilter[0]);
                    break;
                }
                break;
            case 1:
                if (!hhd.f(obj, obj2)) {
                    s59 s59Var = km4.y0;
                    xe4 xe4Var2 = this.o;
                    xe4Var2.onThemeChanged(s59Var.r(xe4Var2));
                    break;
                }
                break;
            case 2:
                if (!hhd.f(obj, obj2)) {
                    s59 s59Var2 = km4.y0;
                    xe4 xe4Var3 = this.o;
                    xe4Var3.onThemeChanged(s59Var2.r(xe4Var3));
                    break;
                }
                break;
            case 3:
                if (!hhd.f(obj, obj2)) {
                    s59 s59Var3 = km4.y0;
                    xe4 xe4Var4 = this.o;
                    xe4Var4.onThemeChanged(s59Var3.r(xe4Var4));
                    break;
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    s59 s59Var4 = km4.y0;
                    xe4 xe4Var5 = this.o;
                    xe4Var5.onThemeChanged(s59Var4.r(xe4Var5));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we4(xe4 xe4Var, int i) {
        super(9, (Object) Integer.MAX_VALUE);
        this.c = i;
        switch (i) {
            case 1:
                this.o = xe4Var;
                super(9, (Object) null);
                break;
            default:
                this.o = xe4Var;
                break;
        }
    }
}
