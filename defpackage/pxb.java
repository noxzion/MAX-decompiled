package defpackage;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class pxb extends FrameLayout implements mhe {
    public static final /* synthetic */ k77[] o;
    public final t97 a;
    public final eu3 b;
    public final yj c;

    static {
        hc9 hc9Var = new hc9(pxb.class, "size", "getSize()Lone/me/calls/ui/bottomsheet/ratecall/view/RateCallButton$Size;");
        m7c.a.getClass();
        o = new k77[]{hc9Var};
    }

    public pxb(Context context) {
        super(context, null);
        this.a = ez3.O(3, new t2a(context, 19));
        eu3 eu3Var = new eu3(a24.X(32 * dh4.c().getDisplayMetrics().density));
        this.b = eu3Var;
        this.c = new yj(this);
        setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        setClipToOutline(true);
        setOutlineProvider(eu3Var);
        setBackgroundColor(km4.y0.r(this).b().a.g);
        setClickable(true);
        addView(getTextView());
    }

    public static final void a(pxb pxbVar, oxb oxbVar) {
        float f;
        float f2;
        int iX;
        TextView textView = pxbVar.getTextView();
        int iOrdinal = oxbVar.ordinal();
        if (iOrdinal == 0) {
            f = 32.0f;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            f = 44.0f;
        }
        textView.setTextSize(f);
        int iOrdinal2 = oxbVar.ordinal();
        if (iOrdinal2 == 0) {
            f2 = dh4.c().getDisplayMetrics().density * 32.0f;
        } else {
            if (iOrdinal2 != 1) {
                throw new NoWhenBranchMatchedException();
            }
            f2 = dh4.c().getDisplayMetrics().density * 50.0f;
        }
        pxbVar.b.a = f2;
        ViewGroup.LayoutParams layoutParams = pxbVar.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        int iOrdinal3 = oxbVar.ordinal();
        if (iOrdinal3 == 0) {
            iX = a24.X(64 * dh4.c().getDisplayMetrics().density);
        } else {
            if (iOrdinal3 != 1) {
                throw new NoWhenBranchMatchedException();
            }
            iX = a24.X(80 * dh4.c().getDisplayMetrics().density);
        }
        layoutParams.height = iX;
        layoutParams.width = iX;
        pxbVar.setLayoutParams(layoutParams);
    }

    private final TextView getTextView() {
        return (TextView) this.a.getValue();
    }

    public final void b() {
        invalidate();
        requestLayout();
    }

    public final oxb getSize() {
        k77 k77Var = o[0];
        return (oxb) this.c.b;
    }

    @Override // defpackage.mhe
    public final void onThemeChanged(pda pdaVar) {
        getTextView().setTextColor(pdaVar.getText().e);
        setBackgroundColor(pdaVar.b().a.g);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        setAlpha(z ? 1.0f : 0.48f);
    }

    public final void setSize(oxb oxbVar) {
        this.c.o1(this, o[0], oxbVar);
    }

    public final void setText(CharSequence charSequence) {
        getTextView().setText(charSequence);
        b();
    }
}
