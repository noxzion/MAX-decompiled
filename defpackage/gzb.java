package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public final class gzb extends chd implements mhe {
    public final hzb J0;
    public final GradientDrawable K0;
    public final RippleDrawable L0;
    public final RippleDrawable M0;

    public gzb(Context context, hzb hzbVar) {
        int iX = a24.X(hzbVar.a() * dh4.c().getDisplayMetrics().density);
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new n6c(iX, iX));
        imageView.setClipToOutline(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        imageView.addOnAttachStateChangeListener(new ck(7, imageView));
        super(imageView);
        this.J0 = hzbVar;
        s59 s59Var = km4.y0;
        GradientDrawable gradientDrawableH = swb.H(Integer.valueOf(s59Var.r(imageView).b().a.h), null, null);
        this.K0 = gradientDrawableH;
        this.L0 = new RippleDrawable(ColorStateList.valueOf(n1g.c0(s59Var.r(imageView).getText().e, 0.3f)), gradientDrawableH, swb.H(-65536, null, null));
        this.M0 = new RippleDrawable(ColorStateList.valueOf(n1g.c0(s59Var.r(imageView).getText().e, 0.3f)), null, null);
    }

    @Override // defpackage.chd
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final void A(fzb fzbVar) {
        int iX;
        boolean z = fzbVar.o;
        if (z) {
            iX = a24.X(((r1.a() - (pfa.w(this.J0.a) >= 360 ? 22 : 20)) / 2) * dh4.c().getDisplayMetrics().density);
        } else {
            iX = 0;
        }
        View view = this.a;
        view.setPadding(iX, iX, iX, iX);
        view.setBackground(z ? this.L0 : this.M0);
        ((ImageView) view).setImageDrawable(fzbVar.c);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        this.L0.setColor(ColorStateList.valueOf(n1g.c0(pdaVar.getText().e, 0.3f)));
        this.K0.setColor(pdaVar.b().a.h);
        this.M0.setColor(ColorStateList.valueOf(n1g.c0(pdaVar.getText().e, 0.3f)));
    }
}
