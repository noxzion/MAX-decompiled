package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import androidx.core.widget.a;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class lm extends CheckedTextView implements qt4 {
    public final mm a;
    public final b9 b;
    public final jo c;
    public in o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lm(Context context, AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, i);
        eke.a(context);
        vhe.a(getContext(), this);
        jo joVar = new jo(this);
        this.c = joVar;
        joVar.f(attributeSet, i);
        joVar.b();
        b9 b9Var = new b9(this);
        this.b = b9Var;
        b9Var.F(attributeSet, i);
        this.a = new mm(this);
        ydc ydcVarD = ydc.D(getContext(), attributeSet, nwb.CheckedTextView, i, 0);
        TypedArray typedArray = (TypedArray) ydcVarD.c;
        Context context2 = getContext();
        int[] iArr = nwb.CheckedTextView;
        WeakHashMap weakHashMap = eaf.a;
        z9f.d(this, context2, iArr, attributeSet, (TypedArray) ydcVarD.c, i, 0);
        try {
            if (typedArray.hasValue(nwb.CheckedTextView_checkMarkCompat) && (resourceId2 = typedArray.getResourceId(nwb.CheckedTextView_checkMarkCompat, 0)) != 0) {
                try {
                    setCheckMarkDrawable(am7.n(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                }
            } else if (typedArray.hasValue(nwb.CheckedTextView_android_checkMark) && (resourceId = typedArray.getResourceId(nwb.CheckedTextView_android_checkMark, 0)) != 0) {
                setCheckMarkDrawable(am7.n(getContext(), resourceId));
            }
            if (typedArray.hasValue(nwb.CheckedTextView_checkMarkTint)) {
                setCheckMarkTintList(ydcVarD.w(nwb.CheckedTextView_checkMarkTint));
            }
            if (typedArray.hasValue(nwb.CheckedTextView_checkMarkTintMode)) {
                setCheckMarkTintMode(bn4.c(typedArray.getInt(nwb.CheckedTextView_checkMarkTintMode, -1), null));
            }
            ydcVarD.E();
            getEmojiTextViewHelper().c(attributeSet, i);
        } catch (Throwable th) {
            ydcVarD.E();
            throw th;
        }
    }

    private in getEmojiTextViewHelper() {
        if (this.o == null) {
            this.o = new in(this);
        }
        return this.o;
    }

    @Override // defpackage.qt4
    public final boolean a() {
        return getEmojiTextViewHelper().b();
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        jo joVar = this.c;
        if (joVar != null) {
            joVar.b();
        }
        b9 b9Var = this.b;
        if (b9Var != null) {
            b9Var.i();
        }
        mm mmVar = this.a;
        if (mmVar != null) {
            mmVar.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return a.b(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        b9 b9Var = this.b;
        if (b9Var != null) {
            return b9Var.B();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        b9 b9Var = this.b;
        if (b9Var != null) {
            return b9Var.C();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        mm mmVar = this.a;
        if (mmVar != null) {
            return (ColorStateList) mmVar.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        mm mmVar = this.a;
        if (mmVar != null) {
            return (PorterDuff.Mode) mmVar.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        x87.r0(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        b9 b9Var = this.b;
        if (b9Var != null) {
            b9Var.I();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        b9 b9Var = this.b;
        if (b9Var != null) {
            b9Var.J(i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        mm mmVar = this.a;
        if (mmVar != null) {
            if (mmVar.e) {
                mmVar.e = false;
            } else {
                mmVar.e = true;
                mmVar.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        jo joVar = this.c;
        if (joVar != null) {
            joVar.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        jo joVar = this.c;
        if (joVar != null) {
            joVar.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // defpackage.qt4
    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().e(z);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        b9 b9Var = this.b;
        if (b9Var != null) {
            b9Var.P(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        b9 b9Var = this.b;
        if (b9Var != null) {
            b9Var.Q(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        mm mmVar = this.a;
        if (mmVar != null) {
            mmVar.a = colorStateList;
            mmVar.c = true;
            mmVar.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        mm mmVar = this.a;
        if (mmVar != null) {
            mmVar.b = mode;
            mmVar.d = true;
            mmVar.b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        jo joVar = this.c;
        joVar.i(colorStateList);
        joVar.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        jo joVar = this.c;
        joVar.j(mode);
        joVar.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        jo joVar = this.c;
        if (joVar != null) {
            joVar.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(am7.n(getContext(), i));
    }
}
