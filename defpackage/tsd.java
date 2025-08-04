package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class tsd extends FrameLayout {
    public final lv1 a;
    public qud b;
    public ktd c;

    public tsd(Context context) {
        super(context, null);
        lv1 lv1Var = new lv1(context);
        this.a = lv1Var;
        setClipToPadding(false);
        addView((OneMeDraweeView) lv1Var.b, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void a(ktd ktdVar) {
        ktd ktdVar2 = this.c;
        boolean z = true;
        if (ktdVar2 != null) {
            if (ktdVar2.w0 == ktdVar.w0 && ktdVar2.x0 == ktdVar.x0) {
                z = false;
            }
        }
        this.c = ktdVar;
        qud qudVar = this.b;
        if (qudVar != null) {
            qudVar.b(ktdVar);
        }
        String str = ktdVar.o;
        OneMeDraweeView oneMeDraweeView = (OneMeDraweeView) this.a.b;
        tr6 tr6VarB = tr6.b(str);
        int i = OneMeDraweeView.F0;
        oneMeDraweeView.o(tr6VarB, null);
        oneMeDraweeView.setVisibility(0);
        if (z) {
            requestLayout();
        }
    }

    public final qud getSizeConfigurator() {
        return this.b;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qud qudVar = this.b;
        ms msVarA = qudVar != null ? qudVar.a(i, i2) : null;
        if (msVarA != null) {
            i = msVarA.b;
        }
        if (msVarA != null) {
            i2 = msVarA.c;
        }
        super.onMeasure(i, i2);
    }

    public final void setSizeConfigurator(qud qudVar) {
        this.b = qudVar;
    }
}
