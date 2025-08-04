package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import androidx.core.widget.a;
import defpackage.am7;
import defpackage.bn4;
import defpackage.d8;
import defpackage.e07;
import defpackage.eaf;
import defpackage.gvb;
import defpackage.in;
import defpackage.iv4;
import defpackage.jo;
import defpackage.nwb;
import defpackage.p9f;
import defpackage.pt4;
import defpackage.py1;
import defpackage.qt4;
import defpackage.um4;
import defpackage.vc;
import defpackage.vhe;
import defpackage.wpb;
import defpackage.ydc;
import defpackage.ylb;
import defpackage.z9f;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class SwitchCompat extends CompoundButton implements qt4 {
    public static final py1 j1 = new py1(10, Float.class, "thumbPos");
    public static final int[] k1 = {R.attr.state_checked};
    public boolean A0;
    public boolean B0;
    public int C0;
    public int D0;
    public int E0;
    public boolean F0;
    public CharSequence G0;
    public CharSequence H0;
    public CharSequence I0;
    public CharSequence J0;
    public boolean K0;
    public int L0;
    public final int M0;
    public float N0;
    public float O0;
    public final VelocityTracker P0;
    public final int Q0;
    public float R0;
    public int S0;
    public int T0;
    public int U0;
    public int V0;
    public int W0;
    public int X0;
    public int Y0;
    public boolean Z0;
    public Drawable a;
    public final TextPaint a1;
    public ColorStateList b;
    public final ColorStateList b1;
    public PorterDuff.Mode c;
    public StaticLayout c1;
    public StaticLayout d1;
    public final vc e1;
    public ObjectAnimator f1;
    public in g1;
    public iv4 h1;
    public final Rect i1;
    public boolean o;
    public boolean w0;
    public Drawable x0;
    public ColorStateList y0;
    public PorterDuff.Mode z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchCompat(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        int resourceId;
        int i = ylb.switchStyle;
        super(context, attributeSet, i);
        this.b = null;
        this.c = null;
        this.o = false;
        this.w0 = false;
        this.y0 = null;
        this.z0 = null;
        this.A0 = false;
        this.B0 = false;
        this.P0 = VelocityTracker.obtain();
        this.Z0 = true;
        this.i1 = new Rect();
        vhe.a(getContext(), this);
        TextPaint textPaint = new TextPaint(1);
        this.a1 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        ydc ydcVarD = ydc.D(context, attributeSet, nwb.SwitchCompat, i, 0);
        int[] iArr = nwb.SwitchCompat;
        WeakHashMap weakHashMap = eaf.a;
        z9f.d(this, context, iArr, attributeSet, (TypedArray) ydcVarD.c, i, 0);
        Drawable drawableY = ydcVarD.y(nwb.SwitchCompat_android_thumb);
        this.a = drawableY;
        if (drawableY != null) {
            drawableY.setCallback(this);
        }
        Drawable drawableY2 = ydcVarD.y(nwb.SwitchCompat_track);
        this.x0 = drawableY2;
        if (drawableY2 != null) {
            drawableY2.setCallback(this);
        }
        int i2 = nwb.SwitchCompat_android_textOn;
        TypedArray typedArray = (TypedArray) ydcVarD.c;
        setTextOnInternal(typedArray.getText(i2));
        setTextOffInternal(typedArray.getText(nwb.SwitchCompat_android_textOff));
        this.K0 = typedArray.getBoolean(nwb.SwitchCompat_showText, true);
        this.C0 = typedArray.getDimensionPixelSize(nwb.SwitchCompat_thumbTextPadding, 0);
        this.D0 = typedArray.getDimensionPixelSize(nwb.SwitchCompat_switchMinWidth, 0);
        this.E0 = typedArray.getDimensionPixelSize(nwb.SwitchCompat_switchPadding, 0);
        this.F0 = typedArray.getBoolean(nwb.SwitchCompat_splitTrack, false);
        ColorStateList colorStateListW = ydcVarD.w(nwb.SwitchCompat_thumbTint);
        if (colorStateListW != null) {
            this.b = colorStateListW;
            this.o = true;
        }
        PorterDuff.Mode modeC = bn4.c(typedArray.getInt(nwb.SwitchCompat_thumbTintMode, -1), null);
        if (this.c != modeC) {
            this.c = modeC;
            this.w0 = true;
        }
        if (this.o || this.w0) {
            b();
        }
        ColorStateList colorStateListW2 = ydcVarD.w(nwb.SwitchCompat_trackTint);
        if (colorStateListW2 != null) {
            this.y0 = colorStateListW2;
            this.A0 = true;
        }
        PorterDuff.Mode modeC2 = bn4.c(typedArray.getInt(nwb.SwitchCompat_trackTintMode, -1), null);
        if (this.z0 != modeC2) {
            this.z0 = modeC2;
            this.B0 = true;
        }
        if (this.A0 || this.B0) {
            c();
        }
        int resourceId2 = typedArray.getResourceId(nwb.SwitchCompat_switchTextAppearance, 0);
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, nwb.TextAppearance);
            int i3 = nwb.TextAppearance_android_textColor;
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes.hasValue(i3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(i3, 0)) == 0 || (colorStateList = d8.r(context, resourceId)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(i3) : colorStateList;
            if (colorStateList != null) {
                this.b1 = colorStateList;
            } else {
                this.b1 = getTextColors();
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(nwb.TextAppearance_android_textSize, 0);
            if (dimensionPixelSize != 0) {
                float f = dimensionPixelSize;
                if (f != textPaint.getTextSize()) {
                    textPaint.setTextSize(f);
                    requestLayout();
                }
            }
            int i4 = typedArrayObtainStyledAttributes.getInt(nwb.TextAppearance_android_typeface, -1);
            int i5 = typedArrayObtainStyledAttributes.getInt(nwb.TextAppearance_android_textStyle, -1);
            Typeface typeface = i4 != 1 ? i4 != 2 ? i4 != 3 ? null : Typeface.MONOSPACE : Typeface.SERIF : Typeface.SANS_SERIF;
            if (i5 > 0) {
                Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i5) : Typeface.create(typeface, i5);
                setSwitchTypeface(typefaceDefaultFromStyle);
                int i6 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i5;
                textPaint.setFakeBoldText((i6 & 1) != 0);
                textPaint.setTextSkewX((i6 & 2) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(nwb.TextAppearance_textAllCaps, false)) {
                Context context2 = getContext();
                vc vcVar = new vc();
                vcVar.a = context2.getResources().getConfiguration().locale;
                this.e1 = vcVar;
            } else {
                this.e1 = null;
            }
            setTextOnInternal(this.G0);
            setTextOffInternal(this.I0);
            typedArrayObtainStyledAttributes.recycle();
        }
        new jo(this).f(attributeSet, i);
        ydcVarD.E();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.M0 = viewConfiguration.getScaledTouchSlop();
        this.Q0 = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().c(attributeSet, i);
        refreshDrawableState();
        setChecked(isChecked());
    }

    private in getEmojiTextViewHelper() {
        if (this.g1 == null) {
            this.g1 = new in(this);
        }
        return this.g1;
    }

    private boolean getTargetCheckedState() {
        return this.R0 > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((getLayoutDirection() == 1 ? 1.0f - this.R0 : this.R0) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.x0;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.i1;
        drawable.getPadding(rect);
        Drawable drawable2 = this.a;
        Rect rectB = drawable2 != null ? bn4.b(drawable2) : bn4.c;
        return ((((this.S0 - this.U0) - rect.left) - rect.right) - rectB.left) - rectB.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.I0 = charSequence;
        in emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodN = ((e07) emojiTextViewHelper.b.b).N(this.e1);
        if (transformationMethodN != null) {
            charSequence = transformationMethodN.getTransformation(charSequence, this);
        }
        this.J0 = charSequence;
        this.d1 = null;
        if (this.K0) {
            e();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.G0 = charSequence;
        in emojiTextViewHelper = getEmojiTextViewHelper();
        TransformationMethod transformationMethodN = ((e07) emojiTextViewHelper.b.b).N(this.e1);
        if (transformationMethodN != null) {
            charSequence = transformationMethodN.getTransformation(charSequence, this);
        }
        this.H0 = charSequence;
        this.c1 = null;
        if (this.K0) {
            e();
        }
    }

    @Override // defpackage.qt4
    public final boolean a() {
        return getEmojiTextViewHelper().b();
    }

    public final void b() {
        Drawable drawable = this.a;
        if (drawable != null) {
            if (this.o || this.w0) {
                Drawable drawableMutate = drawable.mutate();
                this.a = drawableMutate;
                if (this.o) {
                    um4.h(drawableMutate, this.b);
                }
                if (this.w0) {
                    um4.i(this.a, this.c);
                }
                if (this.a.isStateful()) {
                    this.a.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        Drawable drawable = this.x0;
        if (drawable != null) {
            if (this.A0 || this.B0) {
                Drawable drawableMutate = drawable.mutate();
                this.x0 = drawableMutate;
                if (this.A0) {
                    um4.h(drawableMutate, this.y0);
                }
                if (this.B0) {
                    um4.i(this.x0, this.z0);
                }
                if (this.x0.isStateful()) {
                    this.x0.setState(getDrawableState());
                }
            }
        }
    }

    public final void d() {
        setTextOnInternal(this.G0);
        setTextOffInternal(this.I0);
        requestLayout();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        int i3 = this.V0;
        int i4 = this.W0;
        int i5 = this.X0;
        int i6 = this.Y0;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.a;
        Rect rectB = drawable != null ? bn4.b(drawable) : bn4.c;
        Drawable drawable2 = this.x0;
        Rect rect = this.i1;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i7 = rect.left;
            thumbOffset += i7;
            if (rectB != null) {
                int i8 = rectB.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = rectB.top;
                int i10 = rect.top;
                i = i9 > i10 ? (i9 - i10) + i4 : i4;
                int i11 = rectB.right;
                int i12 = rect.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = rectB.bottom;
                int i14 = rect.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                }
                this.x0.setBounds(i3, i, i5, i2);
            } else {
                i = i4;
            }
            i2 = i6;
            this.x0.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i15 = thumbOffset - rect.left;
            int i16 = thumbOffset + this.U0 + rect.right;
            this.a.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                um4.f(background, i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.a;
        if (drawable != null) {
            um4.e(drawable, f, f2);
        }
        Drawable drawable2 = this.x0;
        if (drawable2 != null) {
            um4.e(drawable2, f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.x0;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public final void e() {
        if (this.h1 == null && this.g1.b() && pt4.p != null) {
            pt4 pt4VarA = pt4.a();
            int iB = pt4VarA.b();
            if (iB == 3 || iB == 0) {
                iv4 iv4Var = new iv4(this);
                this.h1 = iv4Var;
                pt4VarA.i(iv4Var);
            }
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.S0;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.E0 : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.S0;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.E0 : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return a.b(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.K0;
    }

    public boolean getSplitTrack() {
        return this.F0;
    }

    public int getSwitchMinWidth() {
        return this.D0;
    }

    public int getSwitchPadding() {
        return this.E0;
    }

    public CharSequence getTextOff() {
        return this.I0;
    }

    public CharSequence getTextOn() {
        return this.G0;
    }

    public Drawable getThumbDrawable() {
        return this.a;
    }

    public final float getThumbPosition() {
        return this.R0;
    }

    public int getThumbTextPadding() {
        return this.C0;
    }

    public ColorStateList getThumbTintList() {
        return this.b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.c;
    }

    public Drawable getTrackDrawable() {
        return this.x0;
    }

    public ColorStateList getTrackTintList() {
        return this.y0;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.z0;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.x0;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.f1;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.f1.end();
        this.f1 = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, k1);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.x0;
        Rect rect = this.i1;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.W0;
        int i2 = this.Y0;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.a;
        if (drawable != null) {
            if (!this.F0 || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectB = bn4.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectB.left;
                rect.right -= rectB.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.c1 : this.d1;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            ColorStateList colorStateList = this.b1;
            TextPaint textPaint = this.a1;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i3 + i4) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.G0 : this.I0;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z, i, i2, i3, i4);
        int iMax2 = 0;
        if (this.a != null) {
            Drawable drawable = this.x0;
            Rect rect = this.i1;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectB = bn4.b(this.a);
            iMax = Math.max(0, rectB.left - rect.left);
            iMax2 = Math.max(0, rectB.right - rect.right);
        } else {
            iMax = 0;
        }
        if (getLayoutDirection() == 1) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.S0 + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.S0) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i5 = this.T0;
            int i6 = height2 - (i5 / 2);
            height = i5 + i6;
            paddingTop = i6;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.T0 + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.T0;
        }
        this.V0 = paddingLeft;
        this.W0 = paddingTop;
        this.Y0 = height;
        this.X0 = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int intrinsicWidth;
        int intrinsicHeight;
        int intrinsicHeight2 = 0;
        if (this.K0) {
            StaticLayout staticLayout = this.c1;
            TextPaint textPaint = this.a1;
            if (staticLayout == null) {
                CharSequence charSequence = this.H0;
                this.c1 = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.d1 == null) {
                CharSequence charSequence2 = this.J0;
                this.d1 = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.a;
        Rect rect = this.i1;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        this.U0 = Math.max(this.K0 ? (this.C0 * 2) + Math.max(this.c1.getWidth(), this.d1.getWidth()) : 0, intrinsicWidth);
        Drawable drawable2 = this.x0;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.x0.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax = rect.left;
        int iMax2 = rect.right;
        Drawable drawable3 = this.a;
        if (drawable3 != null) {
            Rect rectB = bn4.b(drawable3);
            iMax = Math.max(iMax, rectB.left);
            iMax2 = Math.max(iMax2, rectB.right);
        }
        int iMax3 = this.Z0 ? Math.max(this.D0, (this.U0 * 2) + iMax + iMax2) : this.D0;
        int iMax4 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.S0 = iMax3;
        this.T0 = iMax4;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < iMax4) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax4);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.G0 : this.I0;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x008d  */
    @Override // android.widget.TextView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SwitchCompat.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) throws Resources.NotFoundException {
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object string = this.G0;
                if (string == null) {
                    string = getResources().getString(gvb.abc_capital_on);
                }
                Object obj = string;
                WeakHashMap weakHashMap = eaf.a;
                new p9f(wpb.tag_state_description, CharSequence.class, 64, 30, 1).g(this, obj);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object string2 = this.I0;
            if (string2 == null) {
                string2 = getResources().getString(gvb.abc_capital_off);
            }
            Object obj2 = string2;
            WeakHashMap weakHashMap2 = eaf.a;
            new p9f(wpb.tag_state_description, CharSequence.class, 64, 30, 1).g(this, obj2);
        }
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.f1;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, j1, zIsChecked ? 1.0f : 0.0f);
        this.f1 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.f1.setAutoCancel(true);
        this.f1.start();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    @Override // defpackage.qt4
    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().e(z);
        setTextOnInternal(this.G0);
        setTextOffInternal(this.I0);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z) {
        this.Z0 = z;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z) {
        if (this.K0 != z) {
            this.K0 = z;
            requestLayout();
            if (z) {
                e();
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.F0 = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.D0 = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.E0 = i;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.a1;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) throws Resources.NotFoundException {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.I0;
        if (string == null) {
            string = getResources().getString(gvb.abc_capital_off);
        }
        WeakHashMap weakHashMap = eaf.a;
        new p9f(wpb.tag_state_description, CharSequence.class, 64, 30, 1).g(this, string);
    }

    public void setTextOn(CharSequence charSequence) throws Resources.NotFoundException {
        setTextOnInternal(charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.G0;
        if (string == null) {
            string = getResources().getString(gvb.abc_capital_on);
        }
        WeakHashMap weakHashMap = eaf.a;
        new p9f(wpb.tag_state_description, CharSequence.class, 64, 30, 1).g(this, string);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f) {
        this.R0 = f;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(am7.n(getContext(), i));
    }

    public void setThumbTextPadding(int i) {
        this.C0 = i;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.b = colorStateList;
        this.o = true;
        b();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.c = mode;
        this.w0 = true;
        b();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.x0;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.x0 = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(am7.n(getContext(), i));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.y0 = colorStateList;
        this.A0 = true;
        c();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.z0 = mode;
        this.B0 = true;
        c();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() throws Resources.NotFoundException {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a || drawable == this.x0;
    }
}
