package one.me.sdk.uikit.common.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.a24;
import defpackage.au0;
import defpackage.dh4;
import defpackage.eu3;
import defpackage.kjd;
import defpackage.km4;
import defpackage.mhe;
import defpackage.n9a;
import defpackage.pda;
import defpackage.s0a;
import defpackage.s59;
import defpackage.u0a;
import defpackage.v0a;
import java.io.IOException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lone/me/sdk/uikit/common/button/OneMeTitleSubtitleButton;", "Landroidx/appcompat/widget/AppCompatTextView;", "Lmhe;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "title", "Ljue;", "setTitle", "(Ljava/lang/CharSequence;)V", "subtitle", "setSubtitle", "common_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class OneMeTitleSubtitleButton extends AppCompatTextView implements mhe {
    public final TextAppearanceSpan A0;
    public final TextAppearanceSpan B0;
    public final u0a C0;
    public final s0a D0;
    public final ShapeDrawable E0;
    public final RippleDrawable F0;
    public SpannableString y0;
    public SpannableString z0;

    public OneMeTitleSubtitleButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.A0 = new TextAppearanceSpan(context, n9a.b);
        this.B0 = new TextAppearanceSpan(context, n9a.a);
        v0a v0aVar = v0a.c;
        this.C0 = u0a.a;
        this.D0 = s0a.a;
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        this.E0 = shapeDrawable;
        s59 s59Var = km4.y0;
        this.F0 = new RippleDrawable(ColorStateList.valueOf(s59Var.r(this).c().a.c), shapeDrawable, new ColorDrawable(-65536));
        setGravity(17);
        setMinimumHeight(kjd.E(v0aVar));
        setOutlineProvider(new eu3(kjd.i(v0aVar)));
        float f = 20;
        float f2 = 4;
        setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density));
        onThemeChanged(s59Var.r(this));
    }

    public final void j(CharSequence charSequence, CharSequence charSequence2) throws IOException {
        SpannableString spannableStringValueOf;
        SpannableString spannableStringValueOf2;
        SpannableString spannableString = null;
        if (charSequence != this.y0) {
            if (charSequence == null || (spannableStringValueOf2 = SpannableString.valueOf(charSequence)) == null) {
                spannableStringValueOf2 = null;
            } else {
                spannableStringValueOf2.setSpan(this.A0, 0, charSequence.length(), 17);
            }
            this.y0 = spannableStringValueOf2;
        }
        if (charSequence2 != this.z0) {
            if (charSequence2 != null && (spannableStringValueOf = SpannableString.valueOf(charSequence2)) != null) {
                spannableStringValueOf.setSpan(this.B0, 0, charSequence2.length(), 17);
                spannableString = spannableStringValueOf;
            }
            this.z0 = spannableString;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence3 = this.y0;
        if (charSequence3 == null) {
            charSequence3 = "";
        }
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append(charSequence3);
        SpannableString spannableString2 = this.z0;
        if (spannableString2 != null) {
            spannableStringBuilderAppend.append('\n');
            spannableStringBuilderAppend.append((CharSequence) spannableString2);
        }
        setText(spannableStringBuilderAppend);
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        s59 s59Var = km4.y0;
        pda pdaVarR = s59Var.r(this);
        boolean zIsEnabled = isEnabled();
        u0a u0aVar = this.C0;
        s0a s0aVar = this.D0;
        setTextColor(kjd.L(pdaVarR, u0aVar, s0aVar, zIsEnabled));
        au0 au0VarG = kjd.g(s59Var.r(this), u0aVar, s0aVar, isEnabled());
        Paint paint = this.E0.getPaint();
        Integer num = au0VarG.a;
        paint.setColor(num != null ? num.intValue() : 0);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(au0VarG.b);
        RippleDrawable rippleDrawable = this.F0;
        rippleDrawable.setColor(colorStateListValueOf);
        setBackground(rippleDrawable);
        invalidate();
    }

    public final void setSubtitle(CharSequence subtitle) throws IOException {
        j(this.y0, subtitle);
    }

    public final void setTitle(CharSequence title) throws IOException {
        j(title, this.z0);
    }
}
