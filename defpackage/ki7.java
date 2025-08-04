package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.widget.ImageView;
import ru.ok.messages.views.widgets.EllipsizingEndTextView;
import ru.ok.messages.views.widgets.ImageSpanEllipsizedTextView;

/* loaded from: classes2.dex */
public final class ki7 extends b7c implements xhe {
    public final ImageView J0;
    public final ImageSpanEllipsizedTextView K0;
    public final EllipsizingEndTextView L0;

    public ki7(li7 li7Var, View view) {
        super(view);
        ImageView imageView = (ImageView) view.findViewById(yqb.row_chat_location__stop);
        this.J0 = imageView;
        ImageSpanEllipsizedTextView imageSpanEllipsizedTextView = (ImageSpanEllipsizedTextView) view.findViewById(yqb.row_chat_location__tv_title);
        this.K0 = imageSpanEllipsizedTextView;
        new yge(imageSpanEllipsizedTextView, e07.a(imageSpanEllipsizedTextView.getContext())).a();
        this.L0 = (EllipsizingEndTextView) view.findViewById(yqb.row_chat_location__tv_subtitle);
        at7.i(view, new f5(10, this));
        at7.i(imageView, new f5(10, this));
        c();
    }

    @Override // defpackage.xhe
    public final void c() {
        View view = this.a;
        Context context = view.getContext();
        r7e r7eVar = wce.a0;
        wce wceVarE = fja.E(context);
        view.setBackground(swb.C(0, wceVarE.i));
        RippleDrawable rippleDrawableA = wceVarE.a();
        ImageView imageView = this.J0;
        imageView.setBackground(rippleDrawableA);
        imageView.setColorFilter(wceVarE.M, PorterDuff.Mode.SRC_IN);
        this.K0.setTextColor(wceVarE.F);
        this.L0.setTextColor(wceVarE.J);
    }
}
