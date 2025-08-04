package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class zpf extends FrameLayout implements x1e {
    public final jw1 a;
    public final xpf b;
    public List c;
    public mw1 o;
    public float w0;
    public int x0;
    public float y0;

    public zpf(Context context) {
        super(context, null);
        this.c = Collections.emptyList();
        this.o = mw1.g;
        this.w0 = 0.0533f;
        this.x0 = 0;
        this.y0 = 0.08f;
        jw1 jw1Var = new jw1(context);
        this.a = jw1Var;
        xpf xpfVar = new xpf(context, null);
        this.b = xpfVar;
        xpfVar.setBackgroundColor(0);
        addView(jw1Var);
        addView(xpfVar);
    }

    @Override // defpackage.x1e
    public final void a(List list, mw1 mw1Var, float f, int i, float f2) {
        this.o = mw1Var;
        this.w0 = f;
        this.x0 = i;
        this.y0 = f2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            tw3 tw3Var = (tw3) list.get(i2);
            if (tw3Var.o != null) {
                arrayList.add(tw3Var);
            } else {
                arrayList2.add(tw3Var);
            }
        }
        if (!this.c.isEmpty() || !arrayList2.isEmpty()) {
            this.c = arrayList2;
            c();
        }
        this.a.a(arrayList, mw1Var, f, i, f2);
        invalidate();
    }

    public final String b(int i, float f) {
        float fK = e07.K(f, i, getHeight(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        if (fK == -3.4028235E38f) {
            return "unset";
        }
        Object[] objArr = {Float.valueOf(fK / getContext().getResources().getDisplayMetrics().density)};
        int i2 = mze.a;
        return String.format(Locale.US, "%.2fpx", objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:205:0x049f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x062b  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0547 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0250  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            Method dump skipped, instructions count: 1820
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zpf.c():void");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.c.isEmpty()) {
            return;
        }
        c();
    }
}
