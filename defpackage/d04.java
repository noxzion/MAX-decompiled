package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* loaded from: classes2.dex */
public final class d04 implements syd {
    public final u16 a;
    public yq4 b = yq4.b;

    public d04(b09 b09Var) {
        this.a = b09Var;
    }

    @Override // defpackage.syd
    public final Object a(int i) {
        if (i < 0) {
            return null;
        }
        return (CharSequence) this.a.invoke(Integer.valueOf(i));
    }

    @Override // defpackage.syd
    public final myd b(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.addView(new TextView(viewGroup.getContext()));
        return new j04(frameLayout, this.b);
    }

    @Override // defpackage.syd
    public final void c(myd mydVar, int i) {
        ((j04) mydVar).o.setText((CharSequence) a(i));
    }
}
