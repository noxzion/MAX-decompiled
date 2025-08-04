package defpackage;

import android.content.Context;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class po3 extends b7c {
    public static final int[] L0 = {-16239405, -16737808};
    public static final int[] M0 = {-11664148, -7436801};
    public final sn3 J0;
    public final gg0 K0;

    public po3(Context context, sn3 sn3Var) {
        gg0 gg0Var = (gg0) zf0.a.getAccessor().c(gg0.class);
        m7a m7aVar = new m7a(context, null);
        super(m7aVar);
        this.J0 = sn3Var;
        this.K0 = gg0Var;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        float f = 12;
        marginLayoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        m7aVar.setLayoutParams(marginLayoutParams);
        m7aVar.setOnTouchListener(new jg1(1, this));
    }
}
