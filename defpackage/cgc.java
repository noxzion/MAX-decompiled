package defpackage;

import android.view.ViewGroup;
import android.widget.ImageView;

/* loaded from: classes.dex */
public final class cgc extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ dgc o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgc(zfc zfcVar, dgc dgcVar) {
        super(9, zfcVar);
        this.c = 2;
        this.o = dgcVar;
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (((yfc) obj) != ((yfc) obj2)) {
                    this.o.C();
                    return;
                }
                return;
            case 1:
                if (((xfc) obj) != ((xfc) obj2)) {
                    this.o.C();
                    return;
                }
                return;
            default:
                zfc zfcVar = (zfc) obj2;
                if (hhd.f((zfc) obj, zfcVar)) {
                    return;
                }
                ImageView iconView = this.o.getIconView();
                ViewGroup.LayoutParams layoutParams = iconView.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                re3 re3Var = (re3) layoutParams;
                ((ViewGroup.MarginLayoutParams) re3Var).height = zfcVar.b;
                ((ViewGroup.MarginLayoutParams) re3Var).width = zfcVar.a;
                iconView.setLayoutParams(re3Var);
                return;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public cgc(dgc dgcVar, int i) {
        this.c = i;
        switch (i) {
            case 1:
                xfc xfcVar = xfc.a;
                this.o = dgcVar;
                super(9, xfcVar);
                break;
            default:
                yfc yfcVar = yfc.w0;
                this.o = dgcVar;
                super(9, yfcVar);
                break;
        }
    }
}
