package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.io.IOException;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import one.me.sdk.uikit.common.views.OneMeDraweeView;

/* loaded from: classes2.dex */
public final class gr7 extends FrameLayout {
    public final lv1 a;
    public final br7 b;
    public boolean c;
    public boolean o;
    public qud w0;

    public gr7(Context context) {
        super(context, null);
        lv1 lv1Var = new lv1(context);
        this.a = lv1Var;
        br7 br7Var = new br7(context, null);
        br7Var.setId(gaa.b);
        br7Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.b = br7Var;
        addView((OneMeDraweeView) lv1Var.b);
        addView(br7Var);
    }

    public final void a(ktd ktdVar, int i) throws InterruptedException, IOException {
        qud qudVar = this.w0;
        if (qudVar != null) {
            qudVar.b(ktdVar);
        }
        String str = ktdVar.X;
        lv1 lv1Var = this.a;
        br7 br7Var = this.b;
        if (str == null || str.length() == 0) {
            br7Var.c();
            br7Var.setVisibility(8);
            ((OneMeDraweeView) lv1Var.b).setVisibility(0);
        } else {
            br7Var.setAutoRepeat(true);
            br7Var.setOnFirstFrameListener(new hy5(13, this));
            br7Var.setFailureListener(new j67(5));
            br7Var.setVisibility(0);
            this.c = true;
            boolean zF = br7Var.f(i, i, str);
            this.c = false;
            z = zF && !this.o;
            this.o = false;
        }
        if (z) {
            OneMeDraweeView oneMeDraweeView = (OneMeDraweeView) lv1Var.b;
            tr6 tr6VarB = tr6.b(ktdVar.o);
            int i2 = OneMeDraweeView.F0;
            oneMeDraweeView.o(tr6VarB, null);
            oneMeDraweeView.setVisibility(0);
        }
    }

    public final void b(er7 er7Var) {
        if (er7Var.a == null) {
            er7Var.a = Collections.newSetFromMap(new WeakHashMap());
        }
        Set set = er7Var.a;
        if (set != null) {
            set.add(this.b);
        }
    }

    public final qud getSizeConfigurator() {
        return this.w0;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qud qudVar = this.w0;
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
        this.w0 = qudVar;
    }
}
