package defpackage;

import android.content.Context;
import android.view.View;

/* loaded from: classes2.dex */
public abstract class vf8 extends vfe implements f78 {
    public static final /* synthetic */ k77[] F0;
    public final yj E0;

    static {
        hc9 hc9Var = new hc9(vf8.class, "model", "getModel()Lone/me/messages/list/loader/model/MediaAttachInfo;");
        m7c.a.getClass();
        F0 = new k77[]{hc9Var};
    }

    public vf8(Context context) {
        super(context);
        this.E0 = new yj(12, this);
    }

    public void a(w13 w13Var) {
        setModel(w13Var);
    }

    public sy7 getModel() {
        k77 k77Var = F0[0];
        return (sy7) this.E0.b;
    }

    public void i(wid widVar) {
        setModel(widVar);
    }

    @Override // defpackage.vfe, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iK;
        int iB;
        float f = 10;
        int iX = a24.X(dh4.c().getDisplayMetrics().density * f);
        if (ek8.L(getSenderNameViewStub$message_list_release().b)) {
            int iX2 = a24.X(8 * dh4.c().getDisplayMetrics().density);
            getSenderNameViewStub$message_list_release().c(iX, iX2);
            iK = getSenderNameViewStub$message_list_release().a() + iX2;
        } else {
            iK = 0;
        }
        if (ek8.L((t97) getSenderAliasDelegate().c) && ek8.L(getSenderNameViewStub$message_list_release().b)) {
            getSenderAliasDelegate().T((getMeasuredWidth() - iX) - getSenderAliasDelegate().L(), me4.c(8, dh4.c().getDisplayMetrics().density, (getSenderNameViewStub$message_list_release().a() / 2) - (getSenderAliasDelegate().K() / 2)));
        }
        if (ek8.L((t97) getMessageLinkDelegate().c)) {
            int iX3 = iK + a24.X((iK == 0 ? 8 : 4) * dh4.c().getDisplayMetrics().density);
            getMessageLinkDelegate().T(iX, iX3);
            iK = iX3 + getMessageLinkDelegate().K();
        }
        if (v()) {
            float f2 = 1;
            int iX4 = a24.X(dh4.c().getDisplayMetrics().density * f2) + (iK == 0 ? 0 : me4.c(8, dh4.c().getDisplayMetrics().density, iK));
            int iC = me4.c(6, dh4.c().getDisplayMetrics().density, b(a24.X(f2 * dh4.c().getDisplayMetrics().density), iX4) + iX4);
            n1g.D(getMessageTextView$message_list_release(), iX, iC, 0, 12);
            iB = me4.c(8, dh4.c().getDisplayMetrics().density, getMessageTextView$message_list_release().getMeasuredHeight() + iC);
        } else {
            int iC2 = me4.c(8, dh4.c().getDisplayMetrics().density, iK);
            n1g.D(getMessageTextView$message_list_release(), iX, iC2, 0, 12);
            float f3 = 1;
            int iB2 = rf0.b(f3, dh4.c().getDisplayMetrics().density, a24.X(6 * dh4.c().getDisplayMetrics().density), getMessageTextView$message_list_release().getMeasuredHeight() + iC2);
            iB = iB2 + b(a24.X(f3 * dh4.c().getDisplayMetrics().density), iB2);
        }
        int measuredWidth = getMeasuredWidth() - getDate$message_list_release().getMeasuredWidth();
        if (!v()) {
            f = 4;
        }
        n1g.D(getDate$message_list_release(), measuredWidth - a24.X(f * dh4.c().getDisplayMetrics().density), ((v() ? getMeasuredHeight() : iB) - getDate$message_list_release().getMeasuredHeight()) - getStatusBottomMargin$message_list_release(), 0, 12);
        if (ek8.L((t97) getReactionsDelegate().c) && v()) {
            getReactionsDelegate().T(iX, iB);
        } else if (ek8.L((t97) getReactionsDelegate().c)) {
            getReactionsDelegate().T(getReactionsDelegate().Z ? getMeasuredWidth() - getReactionsDelegate().L() : 0, me4.c(4, dh4.c().getDisplayMetrics().density, iB));
        }
    }

    @Override // defpackage.vfe, android.view.View
    public final void onMeasure(int i, int i2) {
        int iK;
        float f = 10;
        int iL = rf0.l(f, dh4.c().getDisplayMetrics().density, 2, View.MeasureSpec.getSize(i));
        getMessageTextView$message_list_release().h();
        int size = getDependOnOutsideView() ? View.MeasureSpec.getSize(i) : Math.max(me4.c(f, dh4.c().getDisplayMetrics().density, getSuggestedMinimumWidth()), (a24.X(dh4.c().getDisplayMetrics().density * f) * 2) + getMessageTextView$message_list_release().getMeasuredWidth());
        if (ek8.L((t97) getSenderAliasDelegate().c) && ek8.L(getSenderNameViewStub$message_list_release().b)) {
            getSenderAliasDelegate().U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            size = Math.max(size, getSenderAliasDelegate().L());
        }
        int iX = 0;
        if (ek8.L(getSenderNameViewStub$message_list_release().b)) {
            getSenderNameViewStub$message_list_release().d(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            size = Math.max(size, (a24.X(dh4.c().getDisplayMetrics().density * f) * 2) + getSenderNameViewStub$message_list_release().b() + getSenderAliasDelegate().h0());
            iK = getSenderNameViewStub$message_list_release().a() + a24.X(8 * dh4.c().getDisplayMetrics().density);
        } else {
            iK = 0;
        }
        if (ek8.L((t97) getMessageLinkDelegate().c)) {
            getMessageLinkDelegate().U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            size = Math.max(size, (a24.X(dh4.c().getDisplayMetrics().density * f) * 2) + getMessageLinkDelegate().L());
            iK += getMessageLinkDelegate().K() + a24.X((iK == 0 ? 8 : 4) * dh4.c().getDisplayMetrics().density);
        }
        if (iK != 0 && v()) {
            iX = a24.X(8 * dh4.c().getDisplayMetrics().density);
        }
        int iB = iK + iX;
        getDate$message_list_release().measure(i, i2);
        if (ek8.L((t97) getReactionsDelegate().c) && v()) {
            getReactionsDelegate().U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            size = Math.max(size, (a24.X(dh4.c().getDisplayMetrics().density * f) * 2) + getReactionsDelegate().L());
            iB = rf0.b(f, dh4.c().getDisplayMetrics().density, getReactionsDelegate().K(), iB);
        } else if (ek8.L((t97) getReactionsDelegate().c)) {
            getReactionsDelegate().U(View.MeasureSpec.makeMeasureSpec(iL, Integer.MIN_VALUE), i2);
            size = Math.max(size, getReactionsDelegate().L());
            int iC = me4.c(8, dh4.c().getDisplayMetrics().density, getReactionsDelegate().K() + a24.X(4 * dh4.c().getDisplayMetrics().density));
            iB += iC;
            ((on8) getBackground()).w = iC;
        } else {
            ((on8) getBackground()).w = 0.0f;
        }
        int iMax = Math.max(size, (a24.X(dh4.c().getDisplayMetrics().density * f) * 2) + getMessageTextView$message_list_release().getMeasuredWidth());
        float f2 = 6;
        int iB2 = rf0.b(8, dh4.c().getDisplayMetrics().density, getMessageTextView$message_list_release().getMeasuredHeight() + a24.X(dh4.c().getDisplayMetrics().density * f2), iB);
        if (v()) {
            int iL2 = ek8.L((t97) getReactionsDelegate().c) ? getReactionsDelegate().L() : getMessageTextView$message_list_release().e(iL);
            int measuredWidth = getDate$message_list_release().getMeasuredWidth() + a24.X(f2 * dh4.c().getDisplayMetrics().density);
            if (iL - iL2 < measuredWidth) {
                iB2 = me4.c(12, dh4.c().getDisplayMetrics().density, iB2);
            } else if ((iMax - (a24.X(dh4.c().getDisplayMetrics().density * f) * 2)) - iL2 < measuredWidth) {
                iMax += measuredWidth - ((iMax - (a24.X(f * dh4.c().getDisplayMetrics().density) * 2)) - iL2);
            }
        }
        float f3 = 1;
        long jS = s(iMax, rf0.l(f3, dh4.c().getDisplayMetrics().density, 2, View.MeasureSpec.getSize(i)), i, i2);
        setMeasuredDimension(Math.max(iMax, (a24.X(dh4.c().getDisplayMetrics().density * f3) * 2) + ((int) (jS >> 32))), (a24.X(f3 * dh4.c().getDisplayMetrics().density) * 2) + ((int) (jS & 4294967295L)) + iB2);
    }

    public void p(qhd qhdVar) {
        setModel(qhdVar);
    }

    public void setModel(sy7 sy7Var) {
        this.E0.o1(this, F0[0], sy7Var);
    }

    public final boolean v() {
        sy7 model = getModel();
        return model != null && model.c();
    }

    public final void w(dr0 dr0Var) {
        if (v()) {
            getDate$message_list_release().setTextColor$message_list_release(dr0Var.b.f);
        }
    }
}
