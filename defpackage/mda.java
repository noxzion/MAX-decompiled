package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.InputFilter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class mda extends LinearLayout implements mhe {
    public static final /* synthetic */ k77[] B0 = {new hc9(mda.class, "backgroundColorAttr", "getBackgroundColorAttr()Ljava/lang/Integer;"), c3d.g(m7c.a, mda.class, "hint", "getHint()Ljava/lang/String;"), new hc9(mda.class, "filters", "getFilters()[Landroid/text/InputFilter;"), new hc9(mda.class, "textColorAttr", "getTextColorAttr()I"), new hc9(mda.class, "hintColorAttr", "getHintColorAttr()I"), new hc9(mda.class, "currentPlaceholderType", "getCurrentPlaceholderType()Lone/me/sdk/uikit/common/views/OneMeTextInput$PlaceholderType;")};
    public final t97 A0;
    public final EditText a;
    public final lda b;
    public final lda c;
    public final lda o;
    public final lda w0;
    public final lda x0;
    public final lda y0;
    public final t97 z0;

    public mda(Context context) {
        super(context, null);
        EditText editText = new EditText(context);
        editText.setMinimumHeight(a24.X(52 * dh4.c().getDisplayMetrics().density));
        editText.setBackground(null);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setSize(a24.X(2 * dh4.c().getDisplayMetrics().density), editText.getLineHeight());
        editText.setTextCursorDrawable(gradientDrawable);
        nte.k.b(editText, yq4.b);
        float f = 12;
        editText.setPadding(a24.X(dh4.c().getDisplayMetrics().density * f), editText.getPaddingTop(), a24.X(dh4.c().getDisplayMetrics().density * f), editText.getPaddingBottom());
        editText.setClipToOutline(true);
        editText.setOutlineProvider(new eu3(a24.X(16 * dh4.c().getDisplayMetrics().density)));
        editText.setCompoundDrawablePadding(a24.X(f * dh4.c().getDisplayMetrics().density));
        editText.setImportantForAutofill(1);
        editText.setSingleLine(true);
        editText.setInputType(editText.getInputType() | 16384);
        setOnClearIconClick(editText);
        editText.addTextChangedListener(new ae1(editText, 8, this));
        this.a = editText;
        this.b = new lda(this, 0);
        this.c = new lda(this);
        this.o = new lda(new InputFilter[0], this, 2);
        this.w0 = new lda(Integer.valueOf(j9a.L), this, 3);
        this.x0 = new lda(Integer.valueOf(j9a.M), this, 4);
        this.y0 = new lda(this, 5);
        this.z0 = ez3.O(3, new zu4(context, 27, this));
        this.A0 = ez3.O(3, new qk8(17, this));
        setOrientation(1);
        addView(editText);
    }

    private final kda getCurrentPlaceholderType() {
        k77 k77Var = B0[5];
        return (kda) this.y0.b;
    }

    private final TextView getPlaceholderView() {
        return (TextView) this.z0.getValue();
    }

    private final void setCurrentPlaceholderType(kda kdaVar) {
        this.y0.o1(this, B0[5], kdaVar);
    }

    private final void setOnClearIconClick(EditText editText) {
        editText.setOnTouchListener(new jg1(4, editText));
    }

    public final void a() {
        getPlaceholderView().setText((CharSequence) null);
        getPlaceholderView().setVisibility(8);
        setCurrentPlaceholderType(null);
    }

    public final void b(u16 u16Var) {
        this.a.addTextChangedListener(new z2(7, u16Var));
    }

    public final boolean c() {
        return getCurrentPlaceholderType() == kda.a && ek8.L(this.z0);
    }

    public final void d(String str, kda kdaVar) {
        if (hhd.f(getPlaceholderView().getText(), str) && kdaVar == getCurrentPlaceholderType()) {
            return;
        }
        getPlaceholderView().setText(str);
        getPlaceholderView().setVisibility(0);
        setCurrentPlaceholderType(kdaVar);
    }

    public final void e(pda pdaVar, kda kdaVar) {
        int i;
        int iOrdinal = kdaVar.ordinal();
        if (iOrdinal == 0) {
            i = pdaVar.getText().b;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i = pdaVar.getText().e;
        }
        t97 t97Var = this.z0;
        if (t97Var.a()) {
            ((TextView) t97Var.getValue()).setTextColor(i);
        }
    }

    public final Integer getBackgroundColorAttr() {
        k77 k77Var = B0[0];
        return (Integer) this.b.b;
    }

    public final InputFilter[] getFilters() {
        k77 k77Var = B0[2];
        return (InputFilter[]) this.o.b;
    }

    public final String getHint() {
        k77 k77Var = B0[1];
        return (String) this.c.b;
    }

    public final int getHintColorAttr() {
        k77 k77Var = B0[4];
        return ((Number) this.x0.b).intValue();
    }

    public final CharSequence getText() {
        Editable text = this.a.getText();
        return text.subSequence(0, text.length());
    }

    public final int getTextColorAttr() {
        k77 k77Var = B0[3];
        return ((Number) this.w0.b).intValue();
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        EditText editText = this.a;
        Drawable textCursorDrawable = editText.getTextCursorDrawable();
        GradientDrawable gradientDrawable = textCursorDrawable instanceof GradientDrawable ? (GradientDrawable) textCursorDrawable : null;
        if (gradientDrawable != null) {
            pdaVar.getText();
            gradientDrawable.setColor(ColorStateList.valueOf(-16745729));
        }
        Integer backgroundColorAttr = getBackgroundColorAttr();
        s59 s59Var = km4.y0;
        if (backgroundColorAttr != null) {
            editText.setBackgroundColor(s59Var.r(this).i(backgroundColorAttr.intValue()));
        }
        editText.setTextColor(s59Var.r(this).i(getTextColorAttr()));
        editText.setHintTextColor(s59Var.r(this).i(getHintColorAttr()));
        t97 t97Var = this.A0;
        if (t97Var.a()) {
            ((Drawable) t97Var.getValue()).setTint(s59Var.r(this).getIcon().i);
        }
        kda currentPlaceholderType = getCurrentPlaceholderType();
        if (currentPlaceholderType != null) {
            e(pdaVar, currentPlaceholderType);
        }
    }

    public final void setBackgroundColorAttr(Integer num) {
        this.b.o1(this, B0[0], num);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.a.setEnabled(z);
    }

    public final void setFilters(InputFilter[] inputFilterArr) {
        this.o.o1(this, B0[2], inputFilterArr);
    }

    public final void setHint(String str) {
        this.c.o1(this, B0[1], str);
    }

    public final void setHintColorAttr(int i) {
        this.x0.o1(this, B0[4], Integer.valueOf(i));
    }

    public final void setInputType(int i) {
        this.a.setInputType(i);
    }

    public final void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public final void setTextColorAttr(int i) {
        this.w0.o1(this, B0[3], Integer.valueOf(i));
    }
}
