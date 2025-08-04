package one.me.sdk.uikit.common.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.a24;
import defpackage.a9a;
import defpackage.au0;
import defpackage.bu0;
import defpackage.c3d;
import defpackage.cc3;
import defpackage.cu0;
import defpackage.dh4;
import defpackage.ek8;
import defpackage.es;
import defpackage.eu3;
import defpackage.ez3;
import defpackage.hc9;
import defpackage.k77;
import defpackage.kjd;
import defpackage.km4;
import defpackage.m7c;
import defpackage.m8a;
import defpackage.mhe;
import defpackage.myc;
import defpackage.n8a;
import defpackage.nge;
import defpackage.nte;
import defpackage.o3a;
import defpackage.o8a;
import defpackage.p23;
import defpackage.p8a;
import defpackage.pda;
import defpackage.pfa;
import defpackage.q8a;
import defpackage.qhc;
import defpackage.rg5;
import defpackage.s0a;
import defpackage.s16;
import defpackage.s8a;
import defpackage.su6;
import defpackage.t0a;
import defpackage.t3a;
import defpackage.t8a;
import defpackage.t97;
import defpackage.u0a;
import defpackage.u1;
import defpackage.v0a;
import defpackage.v8a;
import defpackage.w0a;
import defpackage.w8a;
import defpackage.y8a;
import defpackage.yq4;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import one.me.sdk.uikit.common.button.OneMeButton;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0004 )0\u001dB\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0010\u001a\u00020\u000b2\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0017\u001a\u00020\u000b2\b\b\u0001\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0019J\u0013\u0010\u001b\u001a\u00020\u000b*\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR+\u0010(\u001a\u00020 2\u0006\u0010!\u001a\u00020 8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R+\u0010/\u001a\u00020)2\u0006\u0010!\u001a\u00020)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b*\u0010#\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R+\u00106\u001a\u0002002\u0006\u0010!\u001a\u0002008F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010#\u001a\u0004\b2\u00103\"\u0004\b4\u00105R/\u0010=\u001a\u0004\u0018\u0001072\b\u0010!\u001a\u0004\u0018\u0001078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b8\u0010#\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R+\u0010?\u001a\u00020\t2\u0006\u0010!\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b>\u0010#\u001a\u0004\b?\u0010@\"\u0004\bA\u0010\rR\u0011\u0010\u0016\u001a\u00020B8F¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010F\u001a\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010:¨\u0006G"}, d2 = {"Lone/me/sdk/uikit/common/button/OneMeButton;", "Landroid/widget/LinearLayout;", "Lmhe;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "enabled", "Ljue;", "setEnabled", "(Z)V", "Landroid/graphics/drawable/Drawable;", "icon", "setEndIcon", "(Landroid/graphics/drawable/Drawable;)V", "", "resId", "(Ljava/lang/Integer;)V", "", "text", "setText", "(Ljava/lang/CharSequence;)V", "(I)V", "Landroid/widget/TextView;", "setupTextViewParams", "(Landroid/widget/TextView;)V", "Lt0a;", "getInternalType", "()Lt0a;", "Lv0a;", "<set-?>", "a", "Lp0c;", "getSize", "()Lv0a;", "setSize", "(Lv0a;)V", "size", "Lu0a;", "b", "getMode", "()Lu0a;", "setMode", "(Lu0a;)V", "mode", "Ls0a;", "c", "getAppearance", "()Ls0a;", "setAppearance", "(Ls0a;)V", "appearance", "Lpda;", "o", "getCustomTheme", "()Lpda;", "setCustomTheme", "(Lpda;)V", "customTheme", "w0", "isProgressEnabled", "()Z", "setProgressEnabled", "", "getText", "()Ljava/lang/String;", "getCurrentTheme", "currentTheme", "common_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class OneMeButton extends LinearLayout implements mhe {
    public static final /* synthetic */ k77[] F0 = {new hc9(OneMeButton.class, "size", "getSize()Lone/me/sdk/uikit/common/button/OneMeButton$Size;"), c3d.g(m7c.a, OneMeButton.class, "mode", "getMode()Lone/me/sdk/uikit/common/button/OneMeButton$Mode;"), new hc9(OneMeButton.class, "appearance", "getAppearance()Lone/me/sdk/uikit/common/button/OneMeButton$Appearance;"), new hc9(OneMeButton.class, "customTheme", "getCustomTheme()Lone/me/sdk/design/OneMeTheme;"), new hc9(OneMeButton.class, "isProgressEnabled", "isProgressEnabled()Z")};
    public final t97 A0;
    public final t97 B0;
    public final ShapeDrawable C0;
    public final RippleDrawable D0;
    public boolean E0;
    public final w0a a;
    public final w0a b;
    public final w0a c;
    public final w0a o;
    public final w0a w0;
    public final t97 x0;
    public final t97 y0;
    public final t97 z0;

    public OneMeButton(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new w0a(this, 0);
        this.b = new w0a(this, 1);
        this.c = new w0a(this, 2);
        this.o = new w0a(this, 3);
        this.w0 = new w0a(this, 4);
        final int i = 0;
        this.x0 = ez3.O(3, new s16() { // from class: r0a
            @Override // defpackage.s16
            public final Object invoke() {
                OneMeButton oneMeButton = this;
                Context context2 = context;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = OneMeButton.F0;
                        a9a a9aVar = new a9a(context2);
                        a9aVar.setId(qhc.h);
                        oneMeButton.setGravity(17);
                        afa.a(a9aVar, new vp6(18, a9aVar, oneMeButton));
                        ek8.d(oneMeButton, a9aVar, Integer.valueOf(oneMeButton.getChildCount()));
                        return a9aVar;
                    default:
                        k77[] k77VarArr2 = OneMeButton.F0;
                        t3a t3aVar = new t3a(context2);
                        int i2 = qhc.f;
                        t3aVar.setId(i2);
                        oneMeButton.addView(t3aVar, oneMeButton.b(i2));
                        return t3aVar;
                }
            }
        });
        this.y0 = ez3.O(3, new cc3(context, 22));
        this.z0 = ez3.O(3, new cc3(context, 23));
        this.A0 = ez3.O(3, new cc3(context, 24));
        final int i2 = 1;
        this.B0 = ez3.O(3, new s16() { // from class: r0a
            @Override // defpackage.s16
            public final Object invoke() {
                OneMeButton oneMeButton = this;
                Context context2 = context;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = OneMeButton.F0;
                        a9a a9aVar = new a9a(context2);
                        a9aVar.setId(qhc.h);
                        oneMeButton.setGravity(17);
                        afa.a(a9aVar, new vp6(18, a9aVar, oneMeButton));
                        ek8.d(oneMeButton, a9aVar, Integer.valueOf(oneMeButton.getChildCount()));
                        return a9aVar;
                    default:
                        k77[] k77VarArr2 = OneMeButton.F0;
                        t3a t3aVar = new t3a(context2);
                        int i22 = qhc.f;
                        t3aVar.setId(i22);
                        oneMeButton.addView(t3aVar, oneMeButton.b(i22));
                        return t3aVar;
                }
            }
        });
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        this.C0 = shapeDrawable;
        int i3 = km4.y0.r(this).c().a.c;
        this.D0 = new RippleDrawable(ColorStateList.valueOf(i3), shapeDrawable, new ColorDrawable(-65536));
        this.E0 = true;
        setOrientation(0);
        setGravity(17);
        setClipToOutline(true);
        e();
        k();
    }

    public static final void a(OneMeButton oneMeButton, int i, boolean z) {
        oneMeButton.getClass();
        rg5 rg5Var = new rg5(myc.L(new es(8, oneMeButton), new su6(i, 2)));
        while (rg5Var.hasNext()) {
            ((View) rg5Var.next()).setVisibility(z ? 0 : 8);
        }
    }

    private final pda getCurrentTheme() {
        pda customTheme = getCustomTheme();
        return customTheme == null ? km4.y0.r(this) : customTheme;
    }

    private final t0a getInternalType() {
        k77 k77Var = F0[4];
        return ((Boolean) this.w0.b).booleanValue() ? t0a.c : (ek8.L(this.y0) == ek8.L(this.z0) || ek8.L(this.A0)) ? t0a.a : t0a.b;
    }

    private final void setupTextViewParams(TextView textView) {
        CharSequence text = textView.getText();
        textView.setVisibility(text == null || text.length() == 0 ? 8 : 0);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(a24.X(0 * dh4.c().getDisplayMetrics().density), -2);
        layoutParams.weight = 1.0f;
        textView.setLayoutParams(layoutParams);
        textView.setGravity(17);
    }

    public final int b(int i) {
        int iJ;
        if (i == qhc.i) {
            return 0;
        }
        if (i == qhc.j) {
            iJ = myc.J(pfa.o(this)) / 2;
        } else {
            if (i == qhc.f) {
                return myc.J(pfa.o(this)) / 2;
            }
            if (i != qhc.g) {
                return -1;
            }
            iJ = myc.J(pfa.o(this));
        }
        return iJ - 1;
    }

    public final void c(Integer num, boolean z) {
        t97 t97Var = this.B0;
        if (t97Var.a() || num != null) {
            t3a t3aVar = (t3a) t97Var.getValue();
            t3aVar.setVisibility(num != null ? 0 : 8);
            t3aVar.g(num != null ? num.intValue() : 0, z);
            g();
            i();
        }
    }

    public final void d(Integer num, boolean z) {
        ImageView imageView = (ImageView) this.y0.getValue();
        imageView.setId(qhc.i);
        if (num != null) {
            imageView.setImageResource(num.intValue());
        }
        imageView.setVisibility(num == null ? 8 : 0);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.E0 = z;
        ek8.d(this, imageView, Integer.valueOf(b(imageView.getId())));
        h();
        k();
        i();
    }

    public final void e() {
        h();
        l();
        g();
        j();
        f();
        invalidate();
    }

    public final void f() {
        au0 au0VarG = kjd.g(getCurrentTheme(), getMode(), getAppearance(), isEnabled());
        Paint paint = this.C0.getPaint();
        Integer num = au0VarG.a;
        paint.setColor(num != null ? num.intValue() : 0);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(au0VarG.b);
        RippleDrawable rippleDrawable = this.D0;
        rippleDrawable.setColor(colorStateListValueOf);
        setBackground(rippleDrawable);
    }

    public final void g() {
        t97 t97Var = this.B0;
        if (t97Var.a()) {
            t3a t3aVar = (t3a) t97Var.getValue();
            u0a mode = getMode();
            s0a appearance = getAppearance();
            int i = cu0.$EnumSwitchMapping$3[mode.ordinal()];
            o3a o3aVar = o3a.b;
            if (i != 1) {
                int iOrdinal = appearance.ordinal();
                if (iOrdinal == 0) {
                    o3aVar = o3a.a;
                } else if (iOrdinal == 1) {
                    o3aVar = o3a.o;
                } else if (iOrdinal != 2) {
                    o3aVar = o3a.X;
                    if (iOrdinal != 3 && iOrdinal != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
            }
            t3aVar.setAppearance(o3aVar);
        }
    }

    public final s0a getAppearance() {
        k77 k77Var = F0[2];
        return (s0a) this.c.b;
    }

    public final pda getCustomTheme() {
        k77 k77Var = F0[3];
        return (pda) this.o.b;
    }

    public final u0a getMode() {
        k77 k77Var = F0[1];
        return (u0a) this.b.b;
    }

    public final v0a getSize() {
        k77 k77Var = F0[0];
        return (v0a) this.a.b;
    }

    public final String getText() {
        t97 t97Var = this.A0;
        return t97Var.a() ? ((TextView) t97Var.getValue()).getText().toString() : "";
    }

    public final void h() {
        pda currentTheme = getCurrentTheme();
        u0a mode = getMode();
        s0a appearance = getAppearance();
        int iOrdinal = mode.ordinal();
        int i = -1;
        if (iOrdinal == 0) {
            int iOrdinal2 = appearance.ordinal();
            if (iOrdinal2 == 0 || iOrdinal2 == 1) {
                currentTheme.getIcon();
            } else if (iOrdinal2 == 2) {
                i = currentTheme.getIcon().b;
            } else if (iOrdinal2 == 3) {
                currentTheme.getIcon();
            } else {
                if (iOrdinal2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                currentTheme.getIcon();
                i = -15987442;
            }
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int iOrdinal3 = appearance.ordinal();
            if (iOrdinal3 == 0) {
                currentTheme.getIcon();
                i = -16745729;
            } else if (iOrdinal3 == 1) {
                i = currentTheme.getIcon().c;
            } else if (iOrdinal3 == 2) {
                i = currentTheme.getIcon().f;
            } else if (iOrdinal3 == 3) {
                i = currentTheme.getIcon().d;
            } else {
                if (iOrdinal3 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                currentTheme.getIcon();
            }
        }
        if (this.E0) {
            t97 t97Var = this.y0;
            if (t97Var.a()) {
                ((ImageView) t97Var.getValue()).setImageTintList(ColorStateList.valueOf(i));
            }
        }
        t97 t97Var2 = this.z0;
        if (t97Var2.a()) {
            ((ImageView) t97Var2.getValue()).setImageTintList(ColorStateList.valueOf(i));
        }
    }

    public final void i() {
        int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
        u1 u1Var = new u1(4, this);
        int i = 0;
        while (u1Var.hasNext()) {
            Object next = u1Var.next();
            int i2 = i + 1;
            if (i < 0) {
                p23.G();
                throw null;
            }
            View view = (View) next;
            if (i != getChildCount() - 1) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginEnd(iX);
                view.setLayoutParams(marginLayoutParams);
            }
            i = i2;
        }
        requestLayout();
    }

    public final void j() {
        y8a y8aVar;
        t97 t97Var = this.x0;
        if (t97Var.a()) {
            a9a a9aVar = (a9a) t97Var.getValue();
            u0a mode = getMode();
            s0a appearance = getAppearance();
            int i = cu0.$EnumSwitchMapping$3[mode.ordinal()];
            t8a t8aVar = n8a.a;
            if (i == 1) {
                int i2 = cu0.$EnumSwitchMapping$2[appearance.ordinal()];
                if (i2 != 1 && i2 != 2) {
                    if (i2 == 3) {
                        t8aVar = m8a.a;
                    } else if (i2 != 4) {
                        if (i2 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        t8aVar = q8a.a;
                    }
                }
            } else {
                if (i != 2 && i != 3 && i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                int i3 = cu0.$EnumSwitchMapping$2[appearance.ordinal()];
                if (i3 == 1) {
                    t8aVar = s8a.a;
                } else if (i3 != 2) {
                    p8a p8aVar = p8a.a;
                    if (i3 == 3 || i3 == 4) {
                        t8aVar = p8aVar;
                    } else if (i3 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    t8aVar = o8a.a;
                }
            }
            a9aVar.setAppearance(t8aVar);
            int i4 = cu0.$EnumSwitchMapping$0[getSize().ordinal()];
            if (i4 == 1) {
                y8aVar = w8a.a;
            } else {
                if (i4 != 2 && i4 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                y8aVar = v8a.a;
            }
            a9aVar.setSize(y8aVar);
        }
    }

    public final void k() {
        bu0 bu0Var;
        nge ngeVar;
        int iX;
        y8a y8aVar;
        setMinimumHeight(kjd.E(getSize()));
        setOutlineProvider(new eu3(kjd.i(getSize())));
        v0a size = getSize();
        int iOrdinal = getInternalType().ordinal();
        if (iOrdinal == 0) {
            int iOrdinal2 = size.ordinal();
            if (iOrdinal2 == 0) {
                bu0Var = new bu0(a24.X(12 * dh4.c().getDisplayMetrics().density), a24.X(5 * dh4.c().getDisplayMetrics().density));
            } else if (iOrdinal2 == 1) {
                bu0Var = new bu0(a24.X(16 * dh4.c().getDisplayMetrics().density), a24.X(10 * dh4.c().getDisplayMetrics().density));
            } else {
                if (iOrdinal2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                bu0Var = new bu0(a24.X(20 * dh4.c().getDisplayMetrics().density), a24.X(15 * dh4.c().getDisplayMetrics().density));
            }
        } else if (iOrdinal == 1) {
            int iOrdinal3 = size.ordinal();
            if (iOrdinal3 == 0) {
                float f = 6;
                bu0Var = new bu0(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
            } else if (iOrdinal3 == 1) {
                float f2 = 8;
                bu0Var = new bu0(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
            } else {
                if (iOrdinal3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                float f3 = 14;
                bu0Var = new bu0(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density));
            }
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int iOrdinal4 = size.ordinal();
            if (iOrdinal4 == 0) {
                bu0Var = new bu0(a24.X(12 * dh4.c().getDisplayMetrics().density), a24.X(4 * dh4.c().getDisplayMetrics().density));
            } else if (iOrdinal4 == 1) {
                bu0Var = new bu0(a24.X(16 * dh4.c().getDisplayMetrics().density), a24.X(8 * dh4.c().getDisplayMetrics().density));
            } else {
                if (iOrdinal4 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                bu0Var = new bu0(a24.X(20 * dh4.c().getDisplayMetrics().density), a24.X(14 * dh4.c().getDisplayMetrics().density));
            }
        }
        int i = bu0Var.a;
        setPadding(i, 0, i, 0);
        int iOrdinal5 = getSize().ordinal();
        if (iOrdinal5 == 0) {
            ngeVar = nte.C;
        } else if (iOrdinal5 == 1) {
            ngeVar = nte.B;
        } else {
            if (iOrdinal5 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            ngeVar = nte.A;
        }
        t97 t97Var = this.A0;
        if (t97Var.a()) {
            ngeVar.b((TextView) t97Var.getValue(), yq4.b);
        }
        int iOrdinal6 = getSize().ordinal();
        if (iOrdinal6 == 0) {
            iX = a24.X(16 * dh4.c().getDisplayMetrics().density);
        } else {
            if (iOrdinal6 != 1 && iOrdinal6 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iX = a24.X(24 * dh4.c().getDisplayMetrics().density);
        }
        t97 t97Var2 = this.y0;
        if (t97Var2.a()) {
            ImageView imageView = (ImageView) t97Var2.getValue();
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams.width = iX;
            layoutParams.height = iX;
            imageView.setLayoutParams(layoutParams);
        }
        t97 t97Var3 = this.z0;
        if (t97Var3.a()) {
            ImageView imageView2 = (ImageView) t97Var3.getValue();
            ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
            if (layoutParams2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams2.width = iX;
            layoutParams2.height = iX;
            imageView2.setLayoutParams(layoutParams2);
        }
        t97 t97Var4 = this.x0;
        if (t97Var4.a()) {
            a9a a9aVar = (a9a) t97Var4.getValue();
            int i2 = cu0.$EnumSwitchMapping$0[getSize().ordinal()];
            if (i2 == 1) {
                y8aVar = w8a.a;
            } else {
                if (i2 != 2 && i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                y8aVar = v8a.a;
            }
            a9aVar.setSize(y8aVar);
        }
        requestLayout();
        requestLayout();
        invalidate();
    }

    public final void l() {
        t97 t97Var = this.A0;
        if (t97Var.a()) {
            TextView textView = (TextView) t97Var.getValue();
            textView.setTextColor(kjd.L(getCurrentTheme(), getMode(), getAppearance(), textView.isEnabled()));
        }
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        e();
    }

    public final void setAppearance(s0a s0aVar) {
        this.c.o1(this, F0[2], s0aVar);
    }

    public final void setCustomTheme(pda pdaVar) {
        this.o.o1(this, F0[3], pdaVar);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        f();
        l();
        invalidate();
    }

    public final void setEndIcon(Drawable icon) {
        ImageView imageView = (ImageView) this.z0.getValue();
        imageView.setId(qhc.g);
        if (icon != null) {
            imageView.setImageDrawable(icon);
        }
        imageView.setVisibility(icon == null ? 8 : 0);
        ek8.d(this, imageView, Integer.valueOf(b(imageView.getId())));
        h();
        k();
        i();
    }

    public final void setMode(u0a u0aVar) {
        this.b.o1(this, F0[1], u0aVar);
    }

    public final void setProgressEnabled(boolean z) {
        this.w0.o1(this, F0[4], Boolean.valueOf(z));
    }

    public final void setSize(v0a v0aVar) {
        this.a.o1(this, F0[0], v0aVar);
    }

    public final void setText(CharSequence text) {
        TextView textView = (TextView) this.A0.getValue();
        textView.setId(qhc.j);
        textView.setText(text);
        setupTextViewParams(textView);
        ek8.d(this, textView, Integer.valueOf(b(textView.getId())));
        l();
        k();
        i();
    }

    public final void setEndIcon(Integer resId) {
        ImageView imageView = (ImageView) this.z0.getValue();
        imageView.setId(qhc.g);
        if (resId != null) {
            imageView.setImageResource(resId.intValue());
        }
        imageView.setVisibility(resId == null ? 8 : 0);
        ek8.d(this, imageView, Integer.valueOf(b(imageView.getId())));
        h();
        k();
        i();
    }

    public final void setText(int resId) {
        TextView textView = (TextView) this.A0.getValue();
        textView.setId(qhc.j);
        textView.setText(resId);
        setupTextViewParams(textView);
        ek8.d(this, textView, Integer.valueOf(b(textView.getId())));
        l();
        k();
        i();
    }
}
