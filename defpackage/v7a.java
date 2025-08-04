package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.widget.FrameLayout;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class v7a extends FrameLayout implements mhe {
    public static final /* synthetic */ k77[] x0 = {new hc9(v7a.class, "size", "getSize()Lone/me/sdk/uikit/common/overlaybutton/OneMeOverlayButton$Size;"), c3d.g(m7c.a, v7a.class, "mode", "getMode()Lone/me/sdk/uikit/common/overlaybutton/OneMeOverlayButton$Mode;")};
    public final u7a a;
    public final u7a b;
    public final aba c;
    public final ShapeDrawable o;
    public final RippleDrawable w0;

    public v7a(Context context) {
        super(context, null);
        this.a = new u7a(this, 0);
        this.b = new u7a(this, 1);
        aba abaVar = new aba(context, null);
        abaVar.setId(qhc.i);
        this.c = abaVar;
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        this.o = shapeDrawable;
        int i = km4.y0.r(this).c().a.c;
        this.w0 = new RippleDrawable(ColorStateList.valueOf(i), shapeDrawable, new ColorDrawable(-65536));
        addView(abaVar);
        b();
        c();
    }

    public final void a(float f, int i, String str) {
        Drawable drawableN = am7.n(getContext(), i);
        if (drawableN == null) {
            return;
        }
        aba abaVar = this.c;
        abaVar.setImageDrawable(drawableN);
        abaVar.w0 = h2g.f(str);
        abaVar.o = f;
        abaVar.invalidate();
    }

    public final void b() {
        int i;
        s59 s59Var = km4.y0;
        s59Var.r(this);
        this.c.setImageTintList(ColorStateList.valueOf(-1));
        int iOrdinal = getMode().ordinal();
        if (iOrdinal == 0) {
            i = s59Var.r(this).b().e;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i = 0;
        }
        this.o.getPaint().setColor(i);
        s59Var.r(this);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(-1728053248);
        RippleDrawable rippleDrawable = this.w0;
        rippleDrawable.setColor(colorStateListValueOf);
        setBackground(rippleDrawable);
        invalidate();
    }

    public final void c() {
        int i;
        int i2;
        int iOrdinal = getSize().ordinal();
        if (iOrdinal == 0) {
            i = 24;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i = 32;
        }
        int iX = a24.X(i * dh4.c().getDisplayMetrics().density);
        this.c.setLayoutParams(new FrameLayout.LayoutParams(iX, iX));
        int iOrdinal2 = getSize().ordinal();
        if (iOrdinal2 == 0) {
            i2 = 8;
        } else {
            if (iOrdinal2 != 1) {
                throw new NoWhenBranchMatchedException();
            }
            i2 = 10;
        }
        int iX2 = a24.X(i2 * dh4.c().getDisplayMetrics().density);
        setPadding(iX2, iX2, iX2, iX2);
        setOutlineProvider(new eu3(iX));
        requestLayout();
        invalidate();
    }

    public final s7a getMode() {
        k77 k77Var = x0[1];
        return (s7a) this.b.b;
    }

    public final t7a getSize() {
        k77 k77Var = x0[0];
        return (t7a) this.a.b;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        b();
    }

    public final void setMode(s7a s7aVar) {
        this.b.o1(this, x0[1], s7aVar);
    }

    public final void setSize(t7a t7aVar) {
        this.a.o1(this, x0[0], t7aVar);
    }
}
