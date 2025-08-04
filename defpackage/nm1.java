package defpackage;

import android.graphics.Point;
import android.view.View;

/* loaded from: classes.dex */
public final /* synthetic */ class nm1 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ sm1 b;

    public /* synthetic */ nm1(sm1 sm1Var, int i) {
        this.a = i;
        this.b = sm1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.a) {
            case 0:
                sm1 sm1Var = this.b;
                pm1 pm1Var = sm1Var.f1;
                if (pm1Var != null) {
                    le1 le1Var = sm1Var.l1;
                    int[] iArr = new int[2];
                    sm1Var.S0.getLocationOnScreen(iArr);
                    pm1Var.v(le1Var, new Point(iArr[0], iArr[1]));
                    break;
                }
                break;
            case 1:
                sm1 sm1Var2 = this.b;
                pm1 pm1Var2 = sm1Var2.f1;
                if (pm1Var2 != null) {
                    pm1Var2.y(sm1Var2.l1);
                    break;
                }
                break;
            case 2:
                pm1 pm1Var3 = this.b.f1;
                if (pm1Var3 != null) {
                    pm1Var3.P();
                    break;
                }
                break;
            default:
                sm1 sm1Var3 = this.b;
                pm1 pm1Var4 = sm1Var3.f1;
                if (pm1Var4 != null) {
                    pm1Var4.S(sm1Var3.l1);
                    break;
                }
                break;
        }
    }
}
