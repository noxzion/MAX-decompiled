package defpackage;

import android.content.Context;
import android.util.TypedValue;

/* loaded from: classes2.dex */
public final class p0a implements jr0 {
    public final Context a;
    public final t97 b;
    public final r7e c;
    public final dbc d;

    public p0a(ua3 ua3Var, Context context, t97 t97Var) {
        this.a = context;
        this.b = t97Var;
        final int i = 0;
        this.c = new r7e(new s16(this) { // from class: o0a
            public final /* synthetic */ p0a b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return e07.a(this.b.a);
                    default:
                        Context context2 = this.b.a;
                        float f = r0.widthPixels / context2.getResources().getDisplayMetrics().density;
                        return Integer.valueOf(f > 800.0f ? me4.p(100, dh4.c().getDisplayMetrics().density, gwf.w(context2).getWidth()) : f > 360.0f ? a24.X(291 * dh4.c().getDisplayMetrics().density) : a24.X(248 * dh4.c().getDisplayMetrics().density));
                }
            }
        });
        final int i2 = 1;
        this.d = new dbc(new s16(this) { // from class: o0a
            public final /* synthetic */ p0a b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return e07.a(this.b.a);
                    default:
                        Context context2 = this.b.a;
                        float f = r0.widthPixels / context2.getResources().getDisplayMetrics().density;
                        return Integer.valueOf(f > 800.0f ? me4.p(100, dh4.c().getDisplayMetrics().density, gwf.w(context2).getWidth()) : f > 360.0f ? a24.X(291 * dh4.c().getDisplayMetrics().density) : a24.X(248 * dh4.c().getDisplayMetrics().density));
                }
            }
        });
        ua3Var.a(ua3.c | ua3.d, new kw8(1, this));
    }

    public final int a() {
        return this.a.getResources().getConfiguration().orientation == 1 ? b() : b();
    }

    public final int b() {
        return rf0.l(10, dh4.c().getDisplayMetrics().density, 2, ((Number) this.d.getValue()).intValue());
    }

    public final float c() {
        return TypedValue.applyDimension(2, ((Number) ((yte) this.c.getValue()).a.getValue()).floatValue(), dh4.c().getDisplayMetrics()) + ah4.c(jp2.e.g((yq4) ((o4a) this.b.getValue()).a.getValue()), this.a);
    }
}
