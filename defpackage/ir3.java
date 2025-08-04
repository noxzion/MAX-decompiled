package defpackage;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Spannable;
import android.view.View;
import android.widget.TextView;
import java.util.List;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes2.dex */
public final class ir3 extends gt8 {
    public lv1 M0;

    @Override // defpackage.gt8
    public final void F(MessageModel messageModel, List list) {
        this.L0 = new ht8(messageModel.L0);
        View view = this.a;
        fr8 fr8Var = messageModel.C0;
        if (fr8Var == null || fr8Var.a <= 0) {
            ((TextView) view).setOnClickListener(null);
        } else {
            a24.Z(view, 300L, new ub(this, 24, fr8Var));
        }
        CharSequence charSequence = messageModel.o;
        Spannable spannable = charSequence instanceof Spannable ? (Spannable) charSequence : null;
        if (spannable != null) {
            zh3[] zh3VarArr = (zh3[]) spannable.getSpans(0, spannable.length(), zh3.class);
            if (zh3VarArr != null) {
                for (zh3 zh3Var : zh3VarArr) {
                    zh3Var.b = new zx1(25, this);
                }
            }
        }
        ((TextView) view).setText(charSequence);
        G(messageModel, view);
    }

    @Override // defpackage.io2
    public final void e(j53 j53Var) {
        TextView textView = (TextView) this.a;
        textView.setTextColor(j53Var.b.a);
        Drawable background = textView.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            gradientDrawable.setColors(j53Var.a.j);
        }
    }
}
